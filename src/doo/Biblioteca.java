package doo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Biblioteca {
    private final String nome;
    private final List<Pessoa> pessoas = new ArrayList<>();
    private final List<Material> materiais = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoEmprestimo = 1;

    public Biblioteca(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatorio");
        }
        this.nome = nome.trim();
    }

    public String getNome() { return nome; }

    public void cadastrar(Pessoa pessoa) throws BibliotecaException {
        if (pessoa == null) throw new BibliotecaException("Pessoa nula");
        for (Pessoa p : pessoas) {
            if (p.getId() == pessoa.getId()) throw new BibliotecaException("ID duplicado");
        }
        pessoas.add(pessoa);
    }

    public void cadastrar(Material material) throws BibliotecaException {
        if (material == null) throw new BibliotecaException("Material nulo");
        if (materiais.contains(material)) throw new BibliotecaException("Material ja cadastrado");
        materiais.add(material);
    }

    public List<Pessoa> getPessoas() { return Collections.unmodifiableList(pessoas); }
    public List<Material> getMateriais() { return Collections.unmodifiableList(materiais); }
    public List<Emprestimo> getEmprestimos() { return Collections.unmodifiableList(emprestimos); }

    public int contarItensAtivos(Pessoa pessoa) {
        int total = 0;
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getPessoa() == pessoa) total += e.getMateriais().size();
        }
        return total;
    }

    public Emprestimo emprestar(Pessoa pessoa, Material material) throws BibliotecaException {
        return emprestar(pessoa, Arrays.asList(material));
    }

    public Emprestimo emprestar(Pessoa pessoa, List<Material> itens) throws BibliotecaException {
        if (!pessoas.contains(pessoa)) throw new BibliotecaException("Pessoa nao cadastrada");
        if (itens == null || itens.isEmpty()) throw new BibliotecaException("Selecione materiais");
        List<Material> selecionados = new ArrayList<>(itens);
        if (contarItensAtivos(pessoa) + selecionados.size() > pessoa.getLimiteEmprestimos()) {
            throw new BibliotecaException("Limite de emprestimos excedido.");
        }
        List<Material> validados = new ArrayList<>();
        for (Material m : selecionados) {
            if (!materiais.contains(m)) throw new BibliotecaException("Material nao cadastrado");
            if (validados.contains(m)) throw new BibliotecaException("Material repetido no pedido");
            if (!m.estaDisponivel()) throw new BibliotecaException("Material indisponivel: " + m.getTitulo());
            validados.add(m);
        }

        for (Material m : validados) {
            Emprestavel item = m;
            item.emprestar();
        }
        Emprestimo novo = new Emprestimo(proximoEmprestimo++, pessoa, validados);
        emprestimos.add(novo);
        return novo;
    }

    public void devolver(Emprestimo emprestimo) throws BibliotecaException {
        if (!emprestimos.contains(emprestimo) || !emprestimo.isAtivo()) {
            throw new BibliotecaException("Emprestimo inexistente ou ja devolvido");
        }
        for (Material m : emprestimo.getMateriais()) {
            if (m.estaDisponivel()) throw new BibliotecaException("Estado de material inconsistente");
        }
        for (Material m : emprestimo.getMateriais()) m.devolver();
        emprestimo.finalizar();
    }
}
