package doo;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        try {
            Biblioteca biblioteca = new Biblioteca("Biblioteca Academica");

            Pessoa aluno = new Aluno(1, "Gustavo", "Sistemas de Informacao");
            Pessoa professor = new Professor(2, "Filipe", "Informatica");
            Material livro = new Livro("Introducao a Java", "Autor Exemplo");
            Material revista = new Revista("Tecnologia Hoje", 12);
            Material outroLivro = new Livro("Banco de Dados");

            biblioteca.cadastrar(aluno);
            biblioteca.cadastrar(professor);
            biblioteca.cadastrar(livro);
            biblioteca.cadastrar(revista);
            biblioteca.cadastrar(outroLivro);

            System.out.println("=== " + biblioteca.getNome() + " ===");
            System.out.println("\nPESSOAS");
            for (Pessoa pessoa : biblioteca.getPessoas()) System.out.println(pessoa);

            System.out.println("\nACERVO");
            for (Material material : biblioteca.getMateriais()) System.out.println(material);

            Emprestimo primeiro = biblioteca.emprestar(aluno, Arrays.asList(livro, revista));
            System.out.println("\n" + primeiro);

            try {
                biblioteca.emprestar(aluno, outroLivro);
            } catch (BibliotecaException e) {
                System.out.println("Operacao recusada: " + e.getMessage());
            }

            try {
                biblioteca.emprestar(professor, livro);
            } catch (BibliotecaException e) {
                System.out.println("Operacao recusada: " + e.getMessage());
            }

            Emprestimo segundo = biblioteca.emprestar(professor, outroLivro);
            System.out.println(segundo);
            biblioteca.devolver(primeiro);

            System.out.println("\nHISTORICO");
            for (Emprestimo emprestimo : biblioteca.getEmprestimos()) System.out.println(emprestimo);

            System.out.println("\nACERVO FINAL");
            for (Material material : biblioteca.getMateriais()) System.out.println(material);
        } catch (BibliotecaException | IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("\nFim do teste");
        }
    }
}
