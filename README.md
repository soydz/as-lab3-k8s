# API de Gestión de Vuelos

Esta es una API RESTful simple desarrollada con **Spring Boot** para la gestión de vuelos. Permite realizar operaciones CRUD sobre vuelos, incluyendo la creación, obtención, actualización y eliminación de vuelos. También cuenta con un endpoint especial para obtener el vuelo con la mejor calificación de pasajeros.

## Endpoints

### 1. **Crear un vuelo**

**Método**: `POST`
**Ruta**: `/save`
**Descripción**: Crea un nuevo vuelo.
**Cuerpo de la solicitud** (JSON):


### 2. **Obtener todos los vuelos**

**Método**: `GET`
**Ruta**: `/`
**Descripción**: Obtiene todos los vuelos almacenados.
**Respuesta**:

### 3. **Obtener vuelo por ID**

**Método**: `GET`
**Ruta**: `/{id}`
**Descripción**: Obtiene un vuelo por su ID.
**Respuesta**:

### 4. **Actualizar un vuelo**

**Método**: `PUT`
**Ruta**: `/`
**Descripción**: Actualiza la información de un vuelo existente.
**Cuerpo de la solicitud** (JSON):

### 5. **Eliminar vuelo por ID**

**Método**: `DELETE`
**Ruta**: `/{id}`
**Descripción**: Elimina un vuelo por su ID.
**Respuesta**:

* **Código 204**: No Content, si la eliminación es exitosa.
* **Código 404**: Not Found, si el vuelo no existe.

### 6. **Obtener el vuelo con la mejor calificación de pasajeros**

**Método**: `GET`
**Ruta**: `/bestFlight`
**Descripción**: Obtiene el vuelo con la mejor calificación de pasajeros.
**Respuesta**:

## Excepciones

### **InvalidPassengerRatingException**

Si el rating del pasajero es menor a 1 o mayor a 5, se lanzará esta excepción con el siguiente mensaje:

```json
{
  "message": "Rating invalido"
}
```

### **DataNotFoundException**

Si no se encuentra un vuelo con el ID solicitado, se lanzará esta excepción con el siguiente mensaje:

```json
{
  "message": "Vuelo no encontrado"
}
```

## Swagger UI

**Swagger** proporciona una interfaz interactiva para explorar y probar la API. Una vez que la aplicación esté en funcionamiento, puedes acceder a la documentación interactiva de Swagger en:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

En esta página podrás ver todos los endpoints disponibles, enviar solicitudes y ver las respuestas de la API de forma sencilla.

### Imágenes de la interfaz de Swagger

![Swagger UI](docs/images/swagger_1.png)
![Swagger UI](docs/images/swagger_2.png)
![Swagger UI](docs/images/swagger_3.png)

---

## Integración con ArgoCD - Despliegue GitOps

En este proyecto, se ha integrado **ArgoCD** como herramienta de despliegue continuo (CD) utilizando la estrategia **GitOps**. Esta estrategia permite gestionar los despliegues de aplicaciones en Kubernetes directamente desde un repositorio Git, lo que facilita el control de versiones y la automatización de las implementaciones.

### **¿Qué es ArgoCD?**

[ArgoCD](https://argoproj.github.io/argo-cd/) es una herramienta de entrega continua declarativa y GitOps para Kubernetes. ArgoCD permite gestionar los despliegues de aplicaciones directamente desde un repositorio Git, facilitando la automatización del ciclo de vida de las aplicaciones en Kubernetes.

Una vez que ArgoCD está configurado, cualquier cambio realizado en los manifiestos de Kubernetes dentro del repositorio Git se reflejará en el clúster de Kubernetes de forma automática, lo que permite aplicar el modelo GitOps.

### Imágenes de la Configuración y Despliegue
![ArgoCD](docs/images/argocd_1.png)
![ArgoCD](docs/images/argocd_2.png)
![ArgoCD](docs/images/argocd_3.png)

---

## Monitoreo y Visualización de Métricas
Prometheus y Grafana son dos de las herramientas más populares y poderosas para monitoreo y visualización de métricas en sistemas distribuidos

### ¿Qué es Prometheus?

**Prometheus** es una herramienta de monitoreo y alertas de código abierto que recolecta métricas en tiempo real. Utiliza un modelo de datos basado en series de tiempo y un lenguaje de consulta (PromQL) para analizar y visualizar las métricas de aplicaciones e infraestructura, siendo especialmente útil en entornos de Kubernetes.


### Imágenes de la interfaz de Prometheus
![Prometheus UI](docs/images/prometheus_1.png)
![Prometheus UI](docs/images/prometheus_2.png)
![Prometheus UI](docs/images/prometheus_3.png)

### ¿Qué es Grafana?
**Grafana** es una herramienta de código abierto para la visualización y análisis de métricas en tiempo real. Se utiliza principalmente para crear dashboards interactivos y visualizaciones de datos provenientes de diferentes fuentes, como bases de datos, aplicaciones o sistemas de monitoreo como **Prometheus**. Grafana permite a los usuarios crear gráficos, paneles y alertas personalizadas para monitorear el rendimiento de aplicaciones, infraestructuras y servicios, facilitando la toma de decisiones informadas a partir de los datos.


### Imágenes de la Configuración y Uso
![Grafana UI](docs/images/grafana_1.png)
![Grafana UI](docs/images/grafana_2.png)
![Grafana UI](docs/images/grafana_3.png)


### ¿Qué es K6?
**k6** es una herramienta de código abierto diseñada para realizar pruebas de carga y rendimiento de aplicaciones web. Permite simular miles de usuarios virtuales (VUs) para probar el comportamiento de tu aplicación bajo diferentes condiciones de tráfico. k6 es fácil de usar, con una API basada en JavaScript, y proporciona métricas detalladas sobre el rendimiento de la aplicación, como tiempos de respuesta, tasas de error y mucho más. Ideal para integrar en procesos de integración continua (CI) y para realizar pruebas de estrés y carga en entornos de desarrollo y producción.

### Imágenes de k6
Script que define el test
![K6 Script](docs/images/k6_1.png)

### 
![Grafana UI](docs/images/k6_2.png)
![Grafana UI](docs/images/k6_3.png)

### Salida del script
![Salida Script](docs/images/k6_4.png)

### Pruebas de alta carga
Script
![k6 Script](docs/images/k6_stress_test.png)

---
#### 2 replicas
![Grafana UI](docs/images/k6_2pods_1.png)
![Grafana UI](docs/images/k6_2pods_2.png)
![Salida Script](docs/images/k6_2pods_3.png)

---
#### 3 replicas
![Grafana UI](docs/images/k6_3pods_1.png)
![Grafana UI](docs/images/k6_3pods_2.png)
![Salida Script](docs/images/k6_3pods_3.png)

---
#### 5 replicas
![Grafana UI](docs/images/k6_5pods_1.png)
![Grafana UI](docs/images/k6_5pods_2.png)
![Salida Script](docs/images/k6_5pods_3.png)