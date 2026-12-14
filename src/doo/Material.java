package doo;

public abstract class Material implements Emprestavel {
    private static int proximoCodigo = 1;
    private final int codigo;
    private String titulo;
    private boolean disponivel = true;

    protected Material(String titulo) {
        setTitulo(titulo);
        codigo = proximoCodigo++;
    }

    public final int getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Titulo obrigatorio");
        }
        this.titulo = titulo.trim();
    }

    @Override
    public boolean estaDisponivel() { 
        return disponivel; 
    }

    @Override
    public void emprestar() throws BibliotecaException {
        if (!disponivel) throw new BibliotecaException("Material indisponivel: " + titulo);
        disponivel = false;
    }

    @Override
    public void devolver() throws BibliotecaException {
        if (disponivel) throw new BibliotecaException("Material ja esta disponivel: " + titulo);
        disponivel = true;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return codigo + " - " + getTipo() + ": " + titulo + (disponivel ? " [disponivel]" : " [emprestado]");
    }
}
