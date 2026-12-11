# Documentación de Programación

## Clases principales

| Clase | Paquete | Responsabilidad |
| --- | --- | --- |
| `EscuelaDeIdiomasAEK` | `(default)` | Clase principal que inicia la aplicación y controla el menú interactivo por consola. |
| `EscuelaDeIdiomasAEK.GestionUsuarios` | `(default)` | Gestión del registro de nuevos alumnos, inicio de sesión y cierre de sesión. |
| `EscuelaDeIdiomasAEK.GestionMatriculas` | `(default)` | Gestión de preinscripciones, formalización de matrículas oficiales y consulta de la ficha del alumno. |
| `EscuelaDeIdiomasAEK.OfertaAcademica` | `(default)` | Consulta libre de los idiomas disponibles (Euskera, Inglés, Francés y Alemán), sus niveles y horarios. |

## Cómo generar el Javadoc

1. En Eclipse: *Project → Generate Javadoc…*
2. Javadoc command: ruta al ejecutable `javadoc` de vuestro JDK instalado (por ejemplo, `C:\Program Files\Java\jdk-21\bin\javadoc.exe`).
3. Visibilidad: *Protected*.
4. Destination: `docs/programacion/javadoc`
5. *Extra Javadoc options*: `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8`
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

Alternativa desde terminal, en la raíz del repositorio:

```bash
javadoc -d docs/programacion/javadoc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 programacion/src/EscuelaDeIdiomasAEK.java