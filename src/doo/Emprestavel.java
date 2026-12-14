package doo;

public interface Emprestavel {
    boolean estaDisponivel();
    
    void emprestar() throws BibliotecaException;
    void devolver() throws BibliotecaException;
}
