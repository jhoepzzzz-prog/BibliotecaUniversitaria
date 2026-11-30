package biblioteca.model;
public abstract class Usuario {
 private final int id; private final String correo;
 protected Usuario(int id,String correo){this.id=id;this.correo=correo;}
 public int getId(){return id;} public String getCorreo(){return correo;}
 public abstract int getLimitePrestamos();
 public static Usuario crear(int id,String correo,String tipo){return switch(tipo){case "Estudiante" -> new Estudiante(id,correo);case "Docente" -> new Docente(id,correo);case "Bibliotecario" -> new Bibliotecario(id,correo);default -> throw new IllegalArgumentException("Rol inválido");};}
}
