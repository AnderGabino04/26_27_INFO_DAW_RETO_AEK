# Documentación de la base de datos

- [Diagrama E-R](modelo-er.png)
- [Modelo relacional](modelo-relacional.md)
- [Diccionario de datos](diccionario-datos.md)
- [Scripts SQL](../../bbdd/sql/)

## Cómo reconstruir la base de datos

Requisitos: MySQL 8 o MariaDB 10, usuario con permiso para crear bases de datos.

Desde la raíz del repositorio:

1. Crear la base de datos vacía:

   ```bash
   mysql -u root -p -e "CREATE DATABASE AEK;"
   ```

2. Crear las tablas:

   ```bash
   mysql -u root -p AEK < bbdd/sql/01-esquema.sql
   ```

3. Cargar los datos de prueba:

   ```bash
   mysql -u root -p AEK < bbdd/sql/02-datos-prueba.sql
   ```

4. Comprobar:

   ```bash
   mysql -u root -p AEK -e "SHOW TABLES;"
   ```

   Deben aparecer las tablas: `Centros`, `Profesor`, `Curso`, `Horario`, `Alumno`, `Seguimiento`, `Curso_Centro`, `Matricula`[cite: 7, 8, 9]

## Probado por

| Fecha | Quién | Resultado |
| --- | --- | --- |
| 2026-12-04 | Aimar Gil | Reconstruida sin errores |