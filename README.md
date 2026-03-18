# Netflix Project

Aplicación Java para gestión de películas tipo Netflix con operaciones CRUD (listar, buscar, agregar, eliminar). Usa SQL Server como base de datos, Maven como build tool y arquitectura MVC. Con conexión a base de datos mediante pool de conexiones Apache DBCP2.

## Tecnologías
- Java 17
- Maven
- SQL Server
- Apache DBCP2

## Estructura
- `main/` - Punto de entrada
- `model/` - Entidades (Pelicula, Categoria, Directores)
- `repository/` - Acceso a datos
- `util/` - Conexión a base de datos

## Requisitos
- Java 17
- SQL Server en localhost:1433
- Base de datos: netflixproject

## Ejecutar
```bash
mvn compile
mvn exec:java -Dexec.mainClass="org.example.main.Main"
```