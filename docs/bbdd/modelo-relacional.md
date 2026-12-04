# Diccionario de datos

## Tabla `Centros`

Almacena los datos de las sedes físicas o euskaltegis de la escuela de idiomas AEK.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| CIF | CHAR(9) | No | PK | | Código de Identificación Fiscal único de la sede |
| Aulas | INT UNSIGNED | No | | CHECK (Aulas > 0) | Número total de aulas disponibles en el centro |
| Capacidad | INT UNSIGNED | No | | CHECK (Capacidad > 0) | Capacidad máxima total de alumnos del centro |
| Direccion | VARCHAR(100) | No | | | Dirección física completa de la sede |
| Telf | VARCHAR(15) | No | | UNIQUE | Teléfono de contacto del centro; no puede repetirse |

## Tabla `Profesor`

Registra al personal docente de la plantilla y su jerarquía de supervisión pedagógica.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdProfe | INT UNSIGNED | No | PK | AUTO_INCREMENT | Identificador único del profesor |
| DNIprofe | CHAR(9) | No | | UNIQUE | Documento Nacional de Identidad; no puede repetirse |
| NomProfe | VARCHAR(50) | No | | | Nombre de pila del profesor |
| ApeProfe | VARCHAR(50) | No | | | Apellidos del profesor |
| EspecialidadProfe | VARCHAR(50) | No | | | Idioma o área de especialidad docente |
| CorreoProfe | VARCHAR(80) | No | | UNIQUE | Correo electrónico institucional; no puede repetirse |
| SupervisaProfe | INT UNSIGNED | Sí | FK → Profesor.IdProfe | ON DELETE SET NULL, ON UPDATE CASCADE | Identificador del profesor supervisor (nulo si es coordinador máximo) |

## Tabla `Curso`

Define la oferta académica de idiomas publicada en la plataforma, junto con su nivel y docente responsable.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdCurso | INT UNSIGNED | No | PK | AUTO_INCREMENT | Identificador único del curso |
| NomCurso | VARCHAR(50) | No | | UNIQUE (NomCurso, Nivel) | Nombre del idioma impartido (ej. euskera, inglés, francés, italiano) |
| Nivel | ENUM('A1', 'A2', 'B1', 'B2', 'C1', 'C2') | No | | UNIQUE (NomCurso, Nivel) | Nivel oficial según el Marco Común Europeo de Referencia (MCER) |
| NumHoras | INT UNSIGNED | No | | CHECK (NumHoras > 0) | Carga lectiva en horas totales del curso |
| IdProfe | INT UNSIGNED | No | FK → Profesor.IdProfe | ON DELETE RESTRICT, ON UPDATE CASCADE | Identificador del profesor titular que imparte el curso |

## Tabla `Horario`

Especifica la planificación temporal, turnos y fechas lectivas asignadas a cada curso.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdHorario | INT UNSIGNED | No | PK | AUTO_INCREMENT | Identificador único del tramo horario |
| TurnoHorario | ENUM('Matutino', 'Tardes', 'Noche') | No | | | Franja horaria del día en la que se imparte la clase |
| DiaSemana | VARCHAR(20) | No | | | Día o días de la semana correspondientes a la sesión |
| Inicio | DATE | No | | | Fecha de inicio del periodo lectivo |
| Fin | DATE | No | | CHECK (Fin >= Inicio) | Fecha de finalización del periodo lectivo |
| IdCurso | INT UNSIGNED | No | FK → Curso.IdCurso | ON DELETE CASCADE, ON UPDATE CASCADE | Curso al que pertenece esta planificación horaria |

## Tabla `Alumno`

Contiene el perfil y los datos de contacto de los estudiantes registrados en el portal web.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdAlumno | INT UNSIGNED | No | PK | AUTO_INCREMENT | Identificador único del estudiante |
| DNIAlumno | CHAR(9) | No | | UNIQUE | Documento Nacional de Identidad del alumno; no puede repetirse |
| NomAlumno | VARCHAR(50) | No | | | Nombre de pila del estudiante |
| ApeAlumno | VARCHAR(50) | No | | | Apellidos del estudiante |
| EmailAlumno | VARCHAR(80) | No | | UNIQUE | Correo electrónico del alumno; no puede repetirse |
| TelfAlumno | VARCHAR(15) | No | | | Teléfono de contacto del estudiante |

## Tabla `Seguimiento`

Representa el boletín y expediente de evolución académica, asistencia y participación de cada alumno por horario.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdSeguimiento | INT UNSIGNED | No | PK | AUTO_INCREMENT | Identificador único del registro de seguimiento |
| Rendimiento | DECIMAL(4,2) | No | | CHECK (Rendimiento BETWEEN 0 AND 10) | Calificación numérica del rendimiento académico (0.00 a 10.00) |
| Participacion | VARCHAR(50) | No | | | Valoración cualitativa de la participación en clase |
| Asistencia | DECIMAL(5,2) | No | | CHECK (Asistencia BETWEEN 0 AND 100) | Porcentaje de asistencia registrado (0.00 a 100.00) |
| IdAlumnoSeg | INT UNSIGNED | No | FK → Alumno.IdAlumno | ON DELETE CASCADE, ON UPDATE CASCADE | Alumno al que pertenece el registro de evaluación |
| IdHorarioSeg | INT UNSIGNED | No | FK → Horario.IdHorario | ON DELETE CASCADE, ON UPDATE CASCADE | Tramo horario en el que se evalúa al alumno |

## Tabla `Curso_Centro`

Tabla intermedia que resuelve la relación N:M vinculando los cursos con las sedes físicas donde se imparten.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdCurso | INT UNSIGNED | No | PK, FK → Curso.IdCurso | ON DELETE CASCADE, ON UPDATE CASCADE | Identificador del curso ofertado |
| CIFCentro | CHAR(9) | No | PK, FK → Centros.CIF | ON DELETE CASCADE, ON UPDATE CASCADE | CIF del centro donde se imparte dicho curso |

## Tabla `Matricula`

Tabla intermedia que gestiona las inscripciones de los alumnos en los cursos, su estado y calificación final.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdAlumno | INT UNSIGNED | No | PK, FK → Alumno.IdAlumno | ON DELETE RESTRICT, ON UPDATE CASCADE | Identificador del alumno matriculado |
| IdCurso | INT UNSIGNED | No | PK, FK → Curso.IdCurso | ON DELETE RESTRICT, ON UPDATE CASCADE | Identificador del curso en el que se inscribe |
| FechaMatricula | DATE | No | | DEFAULT (CURRENT_DATE) | Fecha en la que se formaliza la matrícula |
| Estado | ENUM('Activo', 'Finalizado', 'Cancelado') | No | | DEFAULT 'Activo' | Situación administrativa actual de la matrícula |
| PromedioNota | DECIMAL(4,2) | Sí | | CHECK (PromedioNota BETWEEN 0 AND 10) | Nota media final obtenida en el curso (nula mientras está en curso) |

---

# Modelo relacional

```text
CENTROS (CIF PK, Aulas, Capacidad, Direccion, Telf UNIQUE)
PROFESOR (IdProfe PK, DNIprofe UNIQUE, NomProfe, ApeProfe, EspecialidadProfe, CorreoProfe UNIQUE, SupervisaProfe FK → PROFESOR.IdProfe)
CURSO (IdCurso PK, NomCurso UNIQUE(NomCurso, Nivel), Nivel UNIQUE(NomCurso, Nivel), NumHoras, IdProfe FK → PROFESOR.IdProfe)
HORARIO (IdHorario PK, TurnoHorario, DiaSemana, Inicio, Fin, IdCurso FK → CURSO.IdCurso)
ALUMNO (IdAlumno PK, DNIAlumno UNIQUE, NomAlumno, ApeAlumno, EmailAlumno UNIQUE, TelfAlumno)
SEGUIMIENTO (IdSeguimiento PK, Rendimiento, Participacion, Asistencia, IdAlumnoSeg FK → ALUMNO.IdAlumno, IdHorarioSeg FK → HORARIO.IdHorario)
CURSO_CENTRO (IdCurso PK, FK → CURSO.IdCurso, CIFCentro PK, FK → CENTROS.CIF)
MATRICULA (IdAlumno PK, FK → ALUMNO.IdAlumno, IdCurso PK, FK → CURSO.IdCurso, FechaMatricula, Estado, PromedioNota)
```

## Relaciones

| Relación | Cardinalidad | Lectura en los dos sentidos | Al borrar |
| --- | --- | --- | --- |
| PROFESOR – PROFESOR (Supervisión) | 1:N (reflexiva) | Un profesor puede supervisar de 0 a muchos profesores; cada profesor es supervisado como máximo por 1 profesor | `ON DELETE SET NULL`: si se borra el supervisor, los profesores supervisados quedan sin supervisor asignado (`NULL`) |
| PROFESOR – CURSO (Imparte) | 1:N | Un profesor imparte 1 o muchos cursos; cada curso es impartido por un único profesor titular | `ON DELETE RESTRICT`: no se puede borrar un profesor mientras tenga cursos asignados |
| CURSO – HORARIO (Tiene) | 1:N | Un curso tiene 1 o muchos tramos horarios; cada horario pertenece a un único curso | `ON DELETE CASCADE`: al borrar un curso se eliminan automáticamente todos sus horarios asociados |
| ALUMNO – SEGUIMIENTO (Posee) | 1:N | Un alumno posee 1 o muchos registros de seguimiento; cada seguimiento corresponde a un solo alumno | `ON DELETE CASCADE`: al borrar un alumno se eliminan en cascada todos sus registros de seguimiento |
| HORARIO – SEGUIMIENTO (Registra) | 1:N | Un horario registra 1 o muchos seguimientos; cada seguimiento se asocia a un único horario | `ON DELETE CASCADE`: al borrar un horario se eliminan sus registros de seguimiento vinculados |
| CENTROS – CURSO (Hay_en) | N:M | En un centro se imparten 1 o muchos cursos; un mismo curso puede impartirse en 1 o muchos centros (resuelta mediante `CURSO_CENTRO`) | `ON DELETE CASCADE` (en ambos sentidos): al borrar un curso o un centro se elimina su vinculación en `CURSO_CENTRO` |
| ALUMNO – CURSO (Matrícula) | N:M | Un alumno se matricula en 1 o muchos cursos; un curso admite 1 o muchos alumnos (resuelta mediante `MATRICULA`) | `ON DELETE RESTRICT` (en ambos sentidos): no se puede borrar un alumno ni un curso si existen matrículas registradas |

## Transformación desde el modelo E-R

Al transformar el modelo conceptual (E-R) al modelo relacional se aplicaron los siguientes cambios estructurales:

* **Conversión de relaciones N:M en tablas intermedias:** La relación `HAY_EN` entre `CENTROS` y `CURSO` generó la tabla `CURSO_CENTRO` con clave primaria compuesta `(IdCurso, CIFCentro)`. De igual modo, la relación `MATRÍCULA` entre `ALUMNO` y `CURSO` originó la tabla `MATRICULA` con clave primaria compuesta `(IdAlumno, IdCurso)`, incorporando además los atributos propios de la relación (`FechaMatricula`, `Estado` y `PromedioNota`).
* **Resolución de la relación reflexiva sin generalización:** La jerarquía docente (`Profesor supervisa a Profesor`, cardinalidad `(0,N):(0,1)`) se resolvió sin crear una subentidad `Supervisor`, propagando la clave primaria `IdProfe` dentro de la propia tabla `PROFESOR` como clave foránea nullable (`SupervisaProfe`).
* **Propagación de claves en relaciones 1:N:** Las claves primarias del lado `1` se migraron como claves foráneas hacia el lado `N`: `IdProfe` en `CURSO`, `IdCurso` en `HORARIO`, e `IdAlumnoSeg` e `IdHorarioSeg` en `SEGUIMIENTO`.
* **Depuración de entidades y atributos redundantes:** Se descartó la entidad `Preinscripción` (integrando todo el ciclo de vida en `MATRICULA` mediante el atributo `Estado`) y se eliminó cualquier referencia multivaluada de seguimientos dentro de `ALUMNO` para garantizar el cumplimiento de la Primera Forma Normal (1FN).

## Diagrama (opcional, Mermaid)

```mermaid
erDiagram
    PROFESOR ||--o{ PROFESOR : supervisa
    PROFESOR ||--|{ CURSO : imparte
    CURSO ||--|{ HORARIO : tiene
    CURSO ||--|{ CURSO_CENTRO : oferta_en
    CENTROS ||--|{ CURSO_CENTRO : alberga
    ALUMNO ||--|{ MATRICULA : realiza
    CURSO ||--|{ MATRICULA : recibe
    ALUMNO ||--|{ SEGUIMIENTO : posee
    HORARIO ||--|{ SEGUIMIENTO : registra

    CENTROS {
        char CIF PK
        int Aulas
        int Capacidad
        varchar Direccion
        varchar Telf UK
    }
    PROFESOR {
        int IdProfe PK
        char DNIprofe UK
        varchar NomProfe
        varchar ApeProfe
        varchar EspecialidadProfe
        varchar CorreoProfe UK
        int SupervisaProfe FK
    }
    CURSO {
        int IdCurso PK
        varchar NomCurso UK
        enum Nivel UK
        int NumHoras
        int IdProfe FK
    }
    HORARIO {
        int IdHorario PK
        enum TurnoHorario
        varchar DiaSemana
        date Inicio
        date Fin
        int IdCurso FK
    }
    ALUMNO {
        int IdAlumno PK
        char DNIAlumno UK
        varchar NomAlumno
        varchar ApeAlumno
        varchar EmailAlumno UK
        varchar TelfAlumno
    }
    SEGUIMIENTO {
        int IdSeguimiento PK
        decimal Rendimiento
        varchar Participacion
        decimal Asistencia
        int IdAlumnoSeg FK
        int IdHorarioSeg FK
    }
    CURSO_CENTRO {
        int IdCurso PK,FK
        char CIFCentro PK,FK
    }
    MATRICULA {
        int IdAlumno PK,FK
        int IdCurso PK,FK
        date FechaMatricula
        enum Estado
        decimal PromedioNota
    }
