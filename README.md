# BibliotecaUniversitaria — integración Sprint 3
Java 17+, Swing, MySQL 8 y Maven. Conserva los paneles originales.

## Ejecutar en Windows (PowerShell)
1. Instalar JDK 17 o 21, Maven y MySQL 8. Verificar `java -version` y `mvn -version`.
2. Abrir `database/biblioteca.sql` en MySQL Workbench y ejecutar todo.
3. En la raíz del proyecto:
```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/biblioteca_universitaria'
$env:DB_USER='root'
$env:DB_PASSWORD='TU_CLAVE_MYSQL'
mvn compile exec:java
```
Cuentas de prueba: estudiante@unsa.edu.pe, docente@unsa.edu.pe, bibliotecario@unsa.edu.pe; clave 1234. Solo para uso académico local. Cambiar las credenciales de prueba antes de publicar. La administración está disponible en modo MySQL para bibliotecarios. No se pueden eliminar libros con historial por integridad referencial. Stock significa ejemplares disponibles.

Modo sin MySQL: `mvn compile exec:java '-Dexec.args=--demo'` (sin persistencia ni administración).

## Integración Git
Crear rama desde main actualizado, copiar los archivos del ZIP sobre la raíz (sin reemplazar .git), revisar git diff, compilar, commit y push. Abrir Pull Request hacia main. Si main cambió desde el ZIP original, revisar conflictos antes de copiar.

## Verificación
Compilación y pruebas locales de demo, roles y hash con JDK. MySQL real, Maven y GUI requieren verificación en el equipo destino. No se incluyen credenciales reales ni archivos compilados.
