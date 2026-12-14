package doo;

public class Professor extends Pessoa {
    private final String departamento;

    public Professor(int id, String nome, String departamento) {
        super(id, nome);
        if (departamento == null || departamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Departamento obrigatorio");
        }
        this.departamento = departamento;
    }

    public String getDepartamento() { 
        return departamento; 
    }

    @Override
    public int getLimiteEmprestimos() { 
        return 5; 
    }

    @Override
    public String descrever() {
        return "Professor: " + super.descrever() + " | departamento: " + departamento;
    }
}
