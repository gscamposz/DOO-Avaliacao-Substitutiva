package doo;

// Classe abstrata: nao pode ser instanciada diretamente.
public abstract class Pessoa {
    private final int id;
    private String nome;

    protected Pessoa(int id, String nome) {
        if (id <= 0) throw new IllegalArgumentException("ID invalido");
        this.id = id;
        setNome(nome);
    }

    public final int getId() { 
        return id; 
    }
    
    public String getNome() { 
        return nome; 
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatorio");
        }
        this.nome = nome.trim();
    }

    public abstract int getLimiteEmprestimos();

    public String descrever() {
        return id + " - " + nome + " | limite: " + getLimiteEmprestimos();
    }

    @Override
    public String toString() { 
        return descrever();
    }
}
