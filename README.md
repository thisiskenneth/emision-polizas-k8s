# Sistema Distribuido – Emisión de Pólizas (Cliente – PlanSeguro – Póliza)
# Kenneth Cortez
Arquitectura basada en microservicios para emitir y administrar pólizas de seguros.

**Stack:** Backend (Java 17 + Spring Boot 3), Frontend (React + Vite), Docker, Kubernetes (K8s), PostgreSQL + MySQL.  
**Despliegue:** Kubernetes (Docker Desktop con K8s o Minikube) usando `NodePort`.

---

## Tabla de contenido
- [Arquitectura](#arquitectura)
- [Requisitos](#requisitos)
- [Puertos y URLs (NodePort)](#puertos-y-urls-nodeport)
- [Imágenes Docker Hub (replicación)](#imágenes-docker-hub-replicación)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Variables de entorno](#variables-de-entorno)
- [Despliegue en Kubernetes](#despliegue-en-kubernetes)
- [Pruebas con Postman (CRUD)](#pruebas-con-postman-crud)
- [Imágenes privadas (opcional)](#imágenes-privadas-opcional)
- [Actualizar despliegue cuando cambias código](#actualizar-despliegue-cuando-cambias-código)
- [Evidencias para el reporte](#evidencias-para-el-reporte)
- [Notas](#notas)

---

## Arquitectura

### Microservicios
- **cliente-service** (**PostgreSQL**)  
  Entidad: `Cliente (id, nombres, identificacion, email, telefono)`

- **plan-service** (**PostgreSQL**)  
  Entidad: `PlanSeguro (id, nombre, tipo [VIDA/AUTO/SALUD], primaBase, coberturaMax)`

- **poliza-service** (**MySQL**)  
  Entidad dependiente:  
  `Poliza (id, numeroPoliza único, fechaInicio, fechaFin, primaMensual, estado [ACTIVA/CANCELADA])`  
  Relación lógica por IDs:
  - `clienteId` (referencia a **cliente-service**)
  - `planSeguroId` (referencia a **plan-service**)

  **Validación:** al crear/actualizar póliza, **poliza-service consulta** a `cliente-service` y `plan-service` para confirmar existencia.

- **frontend** (React + Vite)  
  Consume APIs y permite CRUD desde la UI.

### Bases de datos en K8s
- PostgreSQL: `clientesdb` y `planesdb`
- MySQL: `polizadb`

---

## Requisitos
- Docker Desktop con Kubernetes habilitado **(o Minikube)**
- `kubectl`
- Acceso a Docker Hub (si vas a replicar con imágenes remotas)

---

## Puertos y URLs (NodePort)
- Frontend: `http://localhost:30090`
- Cliente API: `http://localhost:30081/api/clientes`
- Plan API: `http://localhost:30082/api/planes`
- Póliza API: `http://localhost:30083/api/polizas`

---

## Imágenes Docker Hub (replicación)

Usuario Docker Hub: **`kacortez`**

Imágenes:
- `kacortez/cliente-service:1.0`
- `kacortez/plan-service:1.0`
- `kacortez/poliza-service:1.0`
- `kacortez/frontend:1.0`

> Si las imágenes son públicas, no se requiere secret.  
> Si son privadas, ver [Imágenes privadas (opcional)](#imágenes-privadas-opcional).

---

## Estructura del repositorio

Referencia:

```
EXAMEN/
  cliente-service/
  plan-service/
  poliza-service/
  frontend/
  k8s/
    postgres-init-configmap.yaml
    postgres-deployment.yaml
    postgres-service.yaml
    mysql-deployment.yaml
    mysql-service.yaml
    cliente-deployment.yaml
    cliente-service.yaml
    plan-deployment.yaml
    plan-service.yaml
    poliza-deployment.yaml
    poliza-service.yaml
    frontend-deployment.yaml
    frontend-service.yaml
```

---

## Variables de entorno

> En Kubernetes ya están definidas en los **Deployments**, aquí va el resumen.

### cliente-service (PostgreSQL)
- `SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/clientesdb`
- `SPRING_DATASOURCE_USERNAME=postgres`
- `SPRING_DATASOURCE_PASSWORD=postgres`

### plan-service (PostgreSQL)
- `SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/planesdb`
- `SPRING_DATASOURCE_USERNAME=postgres`
- `SPRING_DATASOURCE_PASSWORD=postgres`

### poliza-service (MySQL)
- `SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/polizadb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
- `SPRING_DATASOURCE_USERNAME=root`
- `SPRING_DATASOURCE_PASSWORD=root`
- `CLIENTE_SERVICE_URL=http://cliente-service:8081`
- `PLAN_SERVICE_URL=http://plan-service:8082`

---

## Despliegue en Kubernetes

> Se usa el namespace **`polizas`**.

### 1) Crear namespace
```bash
kubectl create namespace polizas
```

### 2) Desplegar PostgreSQL + MySQL
```bash
kubectl apply -f k8s/postgres-init-configmap.yaml
kubectl apply -f k8s/postgres-deployment.yaml
kubectl apply -f k8s/postgres-service.yaml

kubectl apply -f k8s/mysql-deployment.yaml
kubectl apply -f k8s/mysql-service.yaml
```

Esperar a que las DBs estén `Ready`:
```bash
kubectl wait --for=condition=ready pod -l app=postgres -n polizas --timeout=180s
kubectl wait --for=condition=ready pod -l app=mysql -n polizas --timeout=180s
```

### 3) Desplegar microservicios + frontend
```bash
kubectl apply -f k8s/cliente-deployment.yaml
kubectl apply -f k8s/cliente-service.yaml

kubectl apply -f k8s/plan-deployment.yaml
kubectl apply -f k8s/plan-service.yaml

kubectl apply -f k8s/poliza-deployment.yaml
kubectl apply -f k8s/poliza-service.yaml

kubectl apply -f k8s/frontend-deployment.yaml
kubectl apply -f k8s/frontend-service.yaml
```

### 4) Verificación (para evidencias)

Pods:
```bash
kubectl get pods -n polizas
```

Services:
```bash
kubectl get services -n polizas
```

---

## Pruebas con Postman (CRUD)

### 1) Cliente
**GET**
```
http://localhost:30081/api/clientes
```

**POST**
```
http://localhost:30081/api/clientes
```

Body (JSON):
```json
{
  "nombres": "Juan Perez",
  "identificacion": "1712345678",
  "email": "juan@mail.com",
  "telefono": "0999999999"
}
```

**PUT**
```
http://localhost:30081/api/clientes/1
```

**DELETE**
```
http://localhost:30081/api/clientes/1
```

---

### 2) Plan
**GET**
```
http://localhost:30082/api/planes
```

**POST**
```
http://localhost:30082/api/planes
```

Body (JSON):
```json
{
  "nombre": "Plan Vida Basic",
  "tipo": "VIDA",
  "primaBase": 15.50,
  "coberturaMax": 5000
}
```

**PUT**
```
http://localhost:30082/api/planes/1
```

**DELETE**
```
http://localhost:30082/api/planes/1
```

---

### 3) Póliza (depende de Cliente + Plan)
**GET**
```
http://localhost:30083/api/polizas
```

**POST**
```
http://localhost:30083/api/polizas
```

Body (JSON):
```json
{
  "numeroPoliza": "POL-0001",
  "fechaInicio": "2026-02-01",
  "fechaFin": "2026-12-31",
  "primaMensual": 25.50,
  "estado": "ACTIVA",
  "clienteId": 1,
  "planSeguroId": 1
}
```

**PUT**
```
http://localhost:30083/api/polizas/1
```

**PATCH (cancelar)**
```
http://localhost:30083/api/polizas/1/cancelar
```

**DELETE**
```
http://localhost:30083/api/polizas/1
```

---

## Imágenes privadas (opcional)

Solo si tus imágenes en Docker Hub son privadas:

Crear secret:
```bash
kubectl -n polizas create secret docker-registry regcred   --docker-server=https://index.docker.io/v1/   --docker-username=kacortez   --docker-password=TU_PASSWORD   --docker-email=TU_EMAIL
```

Y en cada deployment agregar dentro de `spec.template.spec`:
```yaml
imagePullSecrets:
  - name: regcred
```

---

## Actualizar despliegue cuando cambias código

### Rebuild + push (si usas Docker Hub)
Ejemplo con frontend:
```bash
docker build -t kacortez/frontend:1.0 ./frontend
docker push kacortez/frontend:1.0
```

Reiniciar deployment:
```bash
kubectl rollout restart deploy/frontend -n polizas
kubectl rollout status deploy/frontend -n polizas
```

> Aplica igual para `cliente-service`, `plan-service` y `poliza-service`.

---

## Evidencias para el reporte
- Captura de Pods en ejecución: `kubectl get pods -n polizas`
- Captura de Services: `kubectl get services -n polizas`
- Captura del Frontend funcionando: `http://localhost:30090`
- Capturas de CRUD ejecutándose (Postman o UI)

---

## Notas
- `poliza-service` **no usa FK física** entre DBs distintas; se maneja relación por IDs + validación REST.
- Persistencia: en estos YAML se usa `emptyDir` (entorno académico).  
  Si necesitas persistencia real, cambia a **PVC**.
