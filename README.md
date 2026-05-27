# Productos Service — Análisis SonarQube

Repositorio base para el taller de análisis inicial con SonarQube sobre un proyecto Spring Boot con problemas de calidad intencionales.

## Estructura del proyecto

- `src/main/java`: código fuente principal.
- `src/test/java`: pruebas unitarias mínimas para JaCoCo.
- `docs/`: capturas PNG del dashboard de SonarQube.
- `sonar-project.properties`: configuración del análisis.

## Paso a paso del taller

### 1. Levantar SonarQube con Docker

```bash
docker run -d \
  --name sonarqube \
  -p 9000:9000 \
  -e SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true \
  sonarqube:community

docker ps
docker logs -f sonarqube
```

Accede a http://localhost:9000 con `admin / admin`, cambia la contraseña y crea el proyecto manualmente con:

- Project name: `productos-service`
- Project key: `com.universidad:productos-service`

Luego genera un token y guárdalo para el análisis.

### 2. Crear el proyecto Spring Boot

Dependencias incluidas:

- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Spring Boot Starter Test

El código del laboratorio está intencionalmente dejado con defectos de calidad para analizar hallazgos, no para corregirlos en esta etapa.

### 3. Configurar JaCoCo y SonarQube

El proyecto ya incluye:

- `jacoco-maven-plugin` con `prepare-agent` y `report`.
- `sonar-project.properties` en la raíz.

Validación local:

```bash
mvn clean verify
```

### 4. Ejecutar el análisis

```bash
mvn sonar:sonar -Dsonar.token=TU_TOKEN
```

O en un solo paso:

```bash
mvn clean verify sonar:sonar -Dsonar.token=TU_TOKEN
```

Después abre:

http://localhost:9000/dashboard?id=com.universidad%3Aproductos-service

## Estado inicial del análisis

Completa esta tabla con los valores que observe SonarQube después de ejecutar el análisis.

| Categoría | Cantidad | Rating |
|-----------|----------|--------|
| Bugs | 1 | TBD |
| Vulnerabilidades | 0 | TBD |
| Code Smells | 3+ | TBD |
| Cobertura | TBD | — |

## Hallazgos principales identificados

### Bug 1: Retorno nulo al buscar un producto inexistente
- Archivo: [ProductoService.java](src/main/java/com/universidad/productosservice/service/ProductoService.java)
- Descripción: `buscar(Long id)` devuelve `null` cuando el producto no existe, lo que obliga a los consumidores a manejar null y puede ocultar un error funcional.
- Severidad: Major

### Code Smell 1: Lógica de negocio en la entidad JPA
- Archivo: [Producto.java](src/main/java/com/universidad/productosservice/domain/Producto.java)
- Descripción: `getEstado()` contiene reglas de negocio y clasificación de inventario dentro de la entidad.
- Severidad: Minor

### Code Smell 2: Método con demasiadas responsabilidades
- Archivo: [ProductoService.java](src/main/java/com/universidad/productosservice/service/ProductoService.java)
- Descripción: `procesarProducto(...)` valida, construye el objeto y persiste en un solo método.
- Severidad: Major

### Code Smell 3: Comparación de cadena mejorable
- Archivo: [ProductoService.java](src/main/java/com/universidad/productosservice/service/ProductoService.java)
- Descripción: La validación de nombre usa `equals("")` en lugar de una validación más robusta para texto vacío o en blanco.
- Severidad: Minor

## Capturas del dashboard

Cuando tengas las capturas PNG, colócalas en la carpeta `docs/` y mantén estos nombres para que el README las muestre correctamente:

- `docs/sonar-dashboard.png`
- `docs/sonar-bugs.png`
- `docs/sonar-code-smell.png`

```markdown
![Dashboard SonarQube](docs/sonar-dashboard.png)
![Detalle Bugs](docs/sonar-bugs.png)
![Detalle Code Smell](docs/sonar-code-smell.png)
```

## Confirmación de evidencias

- El proyecto compila con `mvn test` y genera cobertura JaCoCo.
- El laboratorio mantiene los problemas de calidad intencionales.
- Faltan las capturas PNG finales de SonarQube para cerrar la evidencia visual.

## Subida al repositorio

Una vez termines el análisis y agregues las capturas, usa estos pasos:

```bash
git status
git add .
git commit -m "docs: agregar evidencias y resumen inicial de SonarQube"
git push origin main
```
