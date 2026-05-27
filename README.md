# Productos Service — Análisis SonarQube

Proyecto Spring Boot preparado para documentar un análisis inicial en SonarQube. La entrega resume el estado del código, la cobertura generada y la evidencia visual del dashboard.

## Estructura

- `src/main/java`: código fuente principal.
- `src/test/java`: pruebas unitarias mínimas para JaCoCo.
- `docs/`: capturas PNG del dashboard de SonarQube.
- `sonar-project.properties`: configuración del análisis.

## Ejecución

### 1. Levantar SonarQube

```bash
docker run -d \
  --name sonarqube \
  -p 9000:9000 \
  -e SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true \
  sonarqube:community

docker ps
docker logs -f sonarqube
```

Abrir http://localhost:9000 con las credenciales iniciales `admin / admin` y crear el proyecto con estos datos:

- Project name: `productos-service`
- Project key: `com.universidad:productos-service`

Generar un token de análisis desde la cuenta de usuario y conservarlo para el paso siguiente.

### 2. Validar compilación y cobertura

```bash
mvn clean verify
```

Este comando compila el proyecto, ejecuta las pruebas y genera el reporte de JaCoCo en `target/site/jacoco/jacoco.xml`.

### 3. Ejecutar el análisis

```bash
mvn clean verify sonar:sonar -Dsonar.login=TU_TOKEN
```

Al finalizar, abrir el dashboard en:

http://localhost:9000/dashboard?id=com.universidad%3Aproductos-service

## Estado inicial del análisis

| Categoría | Cantidad | Rating |
|-----------|----------|--------|
| Bugs | 1 | Major |
| Vulnerabilidades | 0 | - |
| Code Smells | 2 | Minor / Major |
| Cobertura | Según el reporte generado | - |

## Hallazgos principales

### Bug: Retorno nulo al buscar un producto inexistente
- Archivo: [ProductoService.java](src/main/java/com/universidad/productosservice/service/ProductoService.java)
- Descripción: `buscar(Long id)` devuelve `null` cuando no existe coincidencia, lo que deja el manejo del error fuera del servicio y puede ocultar una falla funcional.
- Severidad: Major

### Code Smell 1: Lógica de negocio en la entidad JPA
- Archivo: [Producto.java](src/main/java/com/universidad/productosservice/domain/Producto.java)
- Descripción: `getEstado()` contiene reglas de clasificación de inventario dentro de la entidad, mezclando persistencia con lógica de negocio.
- Severidad: Minor

### Code Smell 2: Método con demasiadas responsabilidades
- Archivo: [ProductoService.java](src/main/java/com/universidad/productosservice/service/ProductoService.java)
- Descripción: `procesarProducto(...)` valida datos, construye el objeto y persiste en un solo método.
- Severidad: Major

## Evidencia visual

La captura principal del dashboard resume el resultado general del análisis y los dos code smells observados.

![Dashboard SonarQube](docs/sonar-dashboard.png)

## Entrega

La carpeta `docs/` contiene la evidencia en PNG y este README resume la configuración usada, el estado inicial del análisis y los hallazgos identificados.
