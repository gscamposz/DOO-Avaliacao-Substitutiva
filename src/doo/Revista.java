package doo;

public class Revista extends Material {
    private final int edicao;

    public Revista(String titulo, int edicao) {
        super(titulo);
        if (edicao <= 0) throw new IllegalArgumentException("Edicao invalida, não pode ser negativa");
        this.edicao = edicao;
    }

    public int getEdicao() { 
        return edicao; 
    }

    @Override
    public String getTipo() { 
        return "Revista"; 
    }

    @Override
    public String toString() { 
        return super.toString() + " | edicao: " + edicao; 
    }
}
