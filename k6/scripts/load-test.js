// load-test.js
import http from 'k6/http';
import { check, sleep, fail } from 'k6';

// 🔹 Configurable vía variables de entorno
const DURATION = __ENV.DURATION || '2m';
const VUS = __ENV.VUS ? parseInt(__ENV.VUS) : 20;
const TARGET_URL = __ENV.TARGET_URL || 'http://lab3-service.default.svc.cluster.local:8089';

export const options = {
  vus: VUS,
  duration: DURATION,
  thresholds: {
    'http_req_duration': ['p(95) < 1000', 'p(99) < 2000'],
    'http_req_failed': ['rate < 0.01'],
    'checks': ['rate > 0.99'],
  },
};

export default function () {
  // 🔹 85% tráfico OK
  if (__ITER % 20 > 2) {
    const res = http.get(`${TARGET_URL}/actuator/prometheus`);
    const ok = check(res, {
      'status 200': (r) => r.status === 200,
      'latency < 1s': (r) => r.timings.duration < 1000,
    });
    if (!ok) fail('Request failed');
  } else {
    // 🔹 15% errores (404 realistas)
    const res = http.get(`${TARGET_URL}/invalid-path-${__ITER}`);
    check(res, { 'status 404': (r) => r.status === 404 });
  }

  // 🔹 Espera realista (0.5s ~ 1.5s)
  sleep(0.5 + Math.random() * 1.0);
}