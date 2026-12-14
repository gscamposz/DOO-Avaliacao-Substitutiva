package doo;

public class Livro extends Material {
    private final String autor;

    public Livro(String titulo) {
        this(titulo, "Autor desconhecido");
    }

    public Livro(String titulo, String autor) {
        super(titulo);
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor obrigatorio");
        }
        this.autor = autor;
    }

    public String getAutor() { 
        return autor; 
    }

    @Override
    public String getTipo() { 
        return "Livro"; 
    }

    @Override
    public String toString() { 
        return super.toString() + " | autor: " + autor; 
    }
}
