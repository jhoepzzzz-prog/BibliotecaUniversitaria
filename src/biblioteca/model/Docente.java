package biblioteca.model;
public final class Docente extends Usuario { public Docente(int id,String correo){super(id,correo);} public int getLimitePrestamos(){return 5;} }
