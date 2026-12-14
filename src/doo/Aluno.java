package doo;

public class Aluno extends Pessoa {
    private final String curso;

    public Aluno(int id, String nome, String curso) {
        super(id, nome);
        if (curso == null || curso.trim().isEmpty()) {
            throw new IllegalArgumentException("Curso obrigatorio");
        }
        this.curso = curso;
    }

    public String getCurso() { 
        return curso; 
    }

    @Override
    public int getLimiteEmprestimos() { 
        return 2; 
    }

    @Override
    public String descrever() {
        return "Aluno: " + super.descrever() + " | curso: " + curso;
    }
}
