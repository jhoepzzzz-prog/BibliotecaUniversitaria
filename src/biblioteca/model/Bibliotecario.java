package biblioteca.model;
public final class Bibliotecario extends Usuario { public Bibliotecario(int id,String correo){super(id,correo);} public int getLimitePrestamos(){return 10;} }
