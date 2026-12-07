# BibliotecaUniversitaria

Sistema de gestion de una biblioteca universitaria desarrollado en Java, aplicando Programacion Orientada a Objetos y la metodologia agil Scrum.

## Objetivo

Automatizar la gestion de libros, usuarios, prestamos y devoluciones de una biblioteca universitaria mediante una interfaz grafica y una base de datos relacional.

## Funcionalidades

- Inicio y cierre de sesion.
- Autenticacion de usuarios.
- Consulta y busqueda de libros.
- Gestion de prestamos y devoluciones.
- Control de stock disponible.
- Limites de prestamos segun el tipo de usuario.
- Consulta del historial de prestamos.
- Exportacion del historial a archivos CSV.
- Registro, edicion y eliminacion de libros.
- Registro de nuevos usuarios.
- Almacenamiento persistente mediante MySQL.
- Proteccion de contrasenas mediante PBKDF2.

## Tecnologias utilizadas

- Java 17 o superior.
- Java Swing.
- MySQL 8.
- Maven.
- JDBC.
- Maven Shade.
- PlantUML.
- Git y GitHub.
- Scrum.

## Roles de usuario

| Usuario | Limite de prestamos | Administracion |
|---|---:|---|
| Estudiante | 3 | No |
| Docente | 5 | No |
| Bibliotecario | 10 | Si, en modo MySQL |

## Estructura del proyecto

```text
BibliotecaUniversitaria/
|-- database/
|   |-- biblioteca.sql
|-- src/
|   |-- biblioteca/
|       |-- model/
|       |-- ui/
|           |-- servicio/
|-- tests/
|   |-- Prueba.java
|-- DiagramaClases.puml
|-- DiagramaCasosUso.puml
|-- pom.xml
|-- README.md
```

## Instalacion

### 1. Requisitos

Instalar Java 17 o superior, Maven y MySQL 8.

Verificar la instalacion:

```powershell
java -version
mvn -version
```

### 2. Clonar el repositorio

```powershell
git clone https://github.com/jhoepzzzz-prog/BibliotecaUniversitaria.git
cd BibliotecaUniversitaria
```

### 3. Configurar MySQL

Importar el archivo database/biblioteca.sql utilizando MySQL Workbench con codificacion UTF-8.

Configurar las variables de entorno en PowerShell:

```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/biblioteca_universitaria'
$env:DB_USER='root'
$env:DB_PASSWORD='TU_CLAVE_MYSQL'
```

### 4. Ejecutar la aplicacion

```powershell
mvn compile exec:java
```

## Modo demostracion

Permite utilizar el sistema sin instalar MySQL.

```powershell
mvn compile exec:java '-Dexec.args=--demo'
```

El modo demostracion no ofrece persistencia ni funciones administrativas.

## Generar el JAR ejecutable

```powershell
mvn clean package
```

El archivo ejecutable se genera en:

```text
target/biblioteca-1.0-ejecutable.jar
```

Ejecutar con MySQL:

```powershell
java -jar target/biblioteca-1.0-ejecutable.jar
```

Ejecutar en modo demostracion:

```powershell
java -jar target/biblioteca-1.0-ejecutable.jar --demo
```

## Credenciales de demostracion

| Rol | Correo | Contrasena |
|---|---|---|
| Estudiante | estudiante@unsa.edu.pe | 1234 |
| Docente | docente@unsa.edu.pe | 1234 |
| Bibliotecario | bibliotecario@unsa.edu.pe | 1234 |

Estas credenciales son exclusivamente para uso academico local.

## Exportacion CSV

1. Iniciar sesion.
2. Ingresar al historial de prestamos.
3. Seleccionar Exportar CSV.
4. Elegir la ubicacion del archivo.
5. Guardar el documento.

El archivo utiliza codificacion UTF-8 y separadores de punto y coma.

## Programacion Orientada a Objetos

El proyecto aplica los siguientes principios:

- Abstraccion mediante la clase Usuario.
- Herencia mediante Estudiante, Docente y Bibliotecario.
- Polimorfismo mediante getLimitePrestamos().
- Encapsulamiento de los datos.
- Interfaces mediante BibliotecaService.
- Separacion de responsabilidades entre modelo, interfaz y servicios.

## Diagramas UML

- [Diagrama de clases](DiagramaClases.puml)
- [Diagrama de casos de uso](DiagramaCasosUso.puml)

Los diagramas pueden visualizarse mediante PlantUML.

## Desarrollo mediante Scrum

### Sprint 1

- Definicion del modelo de usuarios.
- Aplicacion de herencia y polimorfismo.
- Diseno inicial del sistema.

### Sprint 2

- Gestion de prestamos y devoluciones.
- Validacion de stock.
- Control de limites de prestamos.

### Sprint 3

- Implementacion de la interfaz grafica.
- Integracion con MySQL.
- Autenticacion y persistencia.
- Funciones administrativas.

### Sprint 4

- Exportacion del historial a CSV.
- Mejoras de la interfaz grafica.
- Mejoras del panel administrativo.
- Generacion del JAR ejecutable.
- Actualizacion de diagramas UML.
- Pruebas y documentacion.

## Pruebas del sistema

```powershell
mvn compile
javac -encoding UTF-8 -cp target/classes -d target/test-classes tests/Prueba.java
java -ea -cp "target/classes;target/test-classes" Prueba
```

Resultado esperado:

```text
Pruebas de demo, roles y claves: OK
```

## Seguridad e integridad

- Contrasenas protegidas mediante PBKDF2.
- Consultas SQL parametrizadas.
- Validacion de roles.
- Control de stock mediante transacciones.
- Restricciones de integridad referencial.
- No se incluyen credenciales reales en el repositorio.

No se pueden eliminar libros con historial de prestamos debido a las restricciones de integridad referencial.

## Trabajos futuros

- Sistema de reservas de libros.
- Notificaciones de vencimiento.
- Gestion de multas.
- Reportes estadisticos.
- Aplicacion web y movil.

## Institucion

Universidad Nacional de San Agustin de Arequipa.
Escuela Profesional de Ingenieria de Sistemas.

Proyecto academico - 2026.
