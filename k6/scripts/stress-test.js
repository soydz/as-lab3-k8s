// stress-to-failure.js
import http from 'k6/http';
import { check, sleep, fail } from 'k6';

// 🔥 Configurable vía variables de entorno
const TARGET_URL = __ENV.TARGET_URL || 'http://lab3-service.default.svc.cluster.local:8089';
const MAX_VUS = __ENV.MAX_VUS ? parseInt(__ENV.MAX_VUS) : 200;
const PEAK_DURATION = __ENV.PEAK_DURATION || '2m';

export const options = {
  // 📈 Ramp-up explosivo: 0 → 200 VUs en 30s
  stages: [
    { duration: '30s', target: MAX_VUS },   // ¡Rápido!
    { duration: PEAK_DURATION, target: MAX_VUS }, // Sostenido
    { duration: '15s', target: 0 },         // Apagado rápido
  ],

  // 🎯 Thresholds estrictos (falla si no se cumplen)
  thresholds: {
    'http_req_duration': [
      'p(95) < 10000',    // p95 < 10s (permitimos latencia alta al saturar)
      'p(99) < 30000',    // p99 < 30s
    ],
    'http_req_failed': ['rate < 0.20'],  // <20% errores (si >20%, está colapsando)
    'checks': ['rate > 0.50'],           // >50% de requests OK (mínimo aceptable)
  },

  // 💥 Ejecución agresiva
  discardResponseBodies: true,  // Reduce overhead
  noConnectionReuse: false,     // Reusa conexiones (más realista)
};

// 🧪 Datos para requests realistas
const endpoints = [
  '/actuator/prometheus',
  '/actuator/health',
  '/actuator/info',
];

export default function () {
  // 🔁 Elige endpoint aleatorio
  const endpoint = endpoints[__ITER % endpoints.length];

  // 🔥 70% tráfico OK
  if (__ITER % 10 < 7) {
    const res = http.get(`${TARGET_URL}${endpoint}`, {
      timeout: '10s', // timeout agresivo
    });
    const ok = check(res, {
      'status 2xx/3xx': (r) => r.status >= 200 && r.status < 400,
    });
    if (!ok) {
      // No fallamos aquí (queremos seguir saturando)
      console.warn(`⚠️ Request failed: ${res.status} ${endpoint}`);
    }
  }
  // 🔴 20% errores 4xx (rutas inválidas)
  else if (__ITER % 10 < 9) {
    const invalid = `/invalid-${__ITER % 1000}`;
    http.get(`${TARGET_URL}${invalid}`, { timeout: '5s' });
  }
  // ⚫ 10% errores 5xx (fuerza timeout/sobrecarga)
  else {
    // Petición lenta que consume recursos
    http.get(`${TARGET_URL}/actuator/prometheus?delay=2000`, { timeout: '8s' });
  }

  // ⏱️ Espera mínima (simula usuarios impacientes)
  sleep(Math.random() * 0.3); // 0–300ms
}