# RETO · InfoServices S.L. - Escuela de Idiomas AEK

Aplicación integral desarrollada por InfoServices S.L. para modernizar la gestión académica y la presencia digital de la Escuela de Idiomas AEK. El sistema permite al personal del centro administrar alumnos, cursos y matrículas de forma centralizada, a la vez que ofrece un portal web informativo para los estudiantes. El proyecto está dividido en tres módulos principales: una aplicación de escritorio en Java, una base de datos relacional y una interfaz web en HTML y CSS.

## Equipo

| Integrante | Usuario Git | Responsabilidad principal |
| --- | --- | --- |
| Ander Gabino | @AnderGabino04 | BBDD / Coordinación / DIGI |
| Aimar Gil | @ikebk-cymk | Programación / Web / SOS |

## Índice de la documentación

- [Programación (Java)](docs/programacion/README.md)
- [Base de datos](docs/bbdd/README.md)
- [Web (HTML y CSS)](docs/web/README.md)
- [Decisiones técnicas](docs/decisiones-tecnicas.md)
- [Pendientes, errores conocidos y mejoras](docs/pendientes.md)
- [Trazabilidad entre módulos](docs/trazabilidad.md)
- [Evidencias de Git](evidencias/git/proceso.md)

## Estructura del repositorio

| Carpeta | Contenido |
| --- | --- |
| `programacion/src/` | Código fuente Java |
| `bbdd/sql/` | Scripts SQL, numerados por orden de ejecución |
| `web/css/` | Páginas HTML y hojas de estilo |
| `docs/` | Documentación técnica |
| `evidencias/` | Historiales Git, revisiones y auditoría |

## Cómo empezar

<!-- LAB 05: completad este apartado con las dependencias reales. -->

### Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | 21 | Compilar y ejecutar la aplicación |
| MySQL | 8.0 | Base de datos |
| Conector JDBC | Pendiente de confirmar | Conexión de Java con la base de datos |
| Navegador web | Actual | Ver la web |

### Orden de puesta en marcha

1. Crear la base de datos: ver [guía de reconstrucción](docs/bbdd/README.md).
2. Abrir el proyecto Java en Eclipse y configurar la conexión con la base de datos.
3. Abrir `web/index.html` en el navegador.

### Dependencias entre partes

La aplicación Java necesita la base de datos creada y configurada para poder gestionar la información académica. La interfaz web permite consultar la información de la escuela mediante el navegador.
