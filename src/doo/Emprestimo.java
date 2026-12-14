package doo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Emprestimo {
    public static final int PRAZO_DIAS = 7;
    private final int id;
    private final Pessoa pessoa;
    private final LocalDate data;
    private final List<Material> materiais;
    private final Prazo prazo;
    private boolean ativo = true;

    Emprestimo(int id, Pessoa pessoa, List<Material> materiais) {
        this.id = id;
        this.pessoa = pessoa;
        this.materiais = new ArrayList<>(materiais);
        this.data = LocalDate.now();
        this.prazo = new Prazo(data.plusDays(PRAZO_DIAS));
    }

    public int getId() { return id; }
    public Pessoa getPessoa() { return pessoa; }
    public LocalDate getData() { return data; }
    public LocalDate getVencimento() { return prazo.getVencimento(); }
    public boolean isAtivo() { return ativo; }

    public List<Material> getMateriais() {
        return Collections.unmodifiableList(materiais);
    }

    void finalizar() { ativo = false; }

    @Override
    public String toString() {
        return "Emprestimo " + id + " | " + pessoa.getNome() + " | itens: " + materiais.size() + " | vence: " + getVencimento() + " | " + (ativo ? "ativo" : "devolvido");
    }

    private static final class Prazo {
        private final LocalDate vencimento;
        private Prazo(LocalDate vencimento) { this.vencimento = vencimento; }
        private LocalDate getVencimento() { return vencimento; }
    }
}
