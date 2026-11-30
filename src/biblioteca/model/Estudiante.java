package biblioteca.model;
public final class Estudiante extends Usuario { public Estudiante(int id,String correo){super(id,correo);} public int getLimitePrestamos(){return 3;} }
