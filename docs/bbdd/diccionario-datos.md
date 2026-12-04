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