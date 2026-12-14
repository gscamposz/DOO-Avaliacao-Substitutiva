# Avaliação Substitutiva de DOO — Sistema de Biblioteca

**Disciplina:** Desenvolvimento Orientado a Objetos (DOO)  
**Curso:** Sistemas de Informação  
**Instituição:** IF Sudeste MG — Campus Manhuaçu  
**Aluno:** Gustavo Silva Campos  
**Professor:** Filipe  
**Linguagem:** Java

## 1. Sobre o projeto

Este projeto foi desenvolvido para a avaliação substitutiva da disciplina de Desenvolvimento Orientado a Objetos. Consiste em um sistema de biblioteca acadêmica executado pelo terminal, com cadastro de alunos, professores, livros e revistas, controle de empréstimos, devoluções e disponibilidade dos materiais.

A proposta é demonstrar os principais conceitos da orientação a objetos por meio de um problema prático. A organização do código permite reutilizar comportamentos comuns, especializar diferentes tipos de pessoas e materiais, proteger o estado dos objetos e tratar operações inválidas.

## 2. Funcionalidades e regras de negócio

- Cadastro de alunos e professores com identificadores únicos.
- Cadastro de livros e revistas com códigos gerados automaticamente.
- Empréstimo de um único material ou de vários materiais em uma mesma operação.
- Limite de **2 materiais simultaneamente emprestados para alunos**.
- Limite de **5 materiais simultaneamente emprestados para professores**.
- Prazo de devolução de **7 dias** para ambos os tipos de usuário.
- Verificação de cadastro, disponibilidade e duplicidade de materiais no pedido.
- Devolução de todos os materiais de um empréstimo.
- Consulta ao acervo, às pessoas cadastradas e ao histórico de empréstimos.
- Validação de atributos obrigatórios e tratamento de exceções.

Os limites são calculados pela quantidade de materiais em empréstimos ativos, e não pela quantidade de registros de empréstimo. Um empréstimo devolvido continua no histórico, mas seus itens deixam de contar para o limite.

O sistema mantém os registros em memória durante a execução. Não utiliza banco de dados, interface gráfica nem entrada interativa pelo teclado; os dados de demonstração são criados em `App.java`.

## 3. Estrutura do projeto

```text
substitutiva/
├── .vscode/
│   └── settings.json
├── bin/                       # Classes compiladas
├── lib/                       # Espaço para dependências externas (não utilizadas)
├── src/
│   └── doo/
│       ├── Aluno.java
│       ├── App.java
│       ├── Biblioteca.java
│       ├── BibliotecaException.java
│       ├── Emprestavel.java
│       ├── Emprestimo.java
│       ├── Livro.java
│       ├── Material.java
│       ├── Pessoa.java
│       ├── Professor.java
│       └── Revista.java
└── README.md
```

### Responsabilidade de cada classe

| Classe ou interface | Responsabilidade |
|---|---|
| `App` | Contém o método principal e demonstra as operações do sistema. |
| `Biblioteca` | Gerencia pessoas, materiais, empréstimos, devoluções e regras de negócio. |
| `Pessoa` | Classe abstrata com os atributos e comportamentos comuns de alunos e professores. |
| `Aluno` | Especializa `Pessoa` com o curso e o limite de 2 itens. |
| `Professor` | Especializa `Pessoa` com o departamento e o limite de 5 itens. |
| `Material` | Classe abstrata que representa os materiais, seus códigos, títulos e disponibilidade. |
| `Livro` | Especializa `Material` com o autor. |
| `Revista` | Especializa `Material` com o número da edição. |
| `Emprestavel` | Interface que define o contrato dos objetos emprestáveis. |
| `Emprestimo` | Registra a pessoa, os materiais, a data, o vencimento e a situação do empréstimo. |
| `Emprestimo.Prazo` | Classe aninhada que encapsula a data de vencimento. |
| `BibliotecaException` | Exceção personalizada para violações de regras da biblioteca. |

## 4. Conteúdos de Desenvolvimento Orientado a Objetos

### 4.1. Classes, objetos, atributos e métodos

Uma **classe** é a estrutura que define os atributos e comportamentos de um tipo de objeto. Um **objeto** é uma instância dessa classe, criada em memória.

- **Atributos:** representam o estado do objeto, como `nome`, `titulo` e `disponivel`.
- **Métodos:** representam comportamentos, como `cadastrar()`, `emprestar()` e `devolver()`.
- **Referência:** variável que permite acessar um objeto. Uma referência pode ter um tipo mais genérico do que o objeto real.

Exemplo de `App.java`:

```java
Pessoa aluno = new Aluno(1, "Gustavo", "Sistemas de Informacao");
Material livro = new Livro("Introducao a Java", "Autor Exemplo");
```

`Pessoa` e `Material` são os tipos das referências, enquanto `Aluno` e `Livro` são os tipos reais dos objetos criados com `new`.

### 4.2. Encapsulamento, getters e setters

O encapsulamento protege o estado interno dos objetos, controlando a maneira como seus atributos podem ser acessados ou modificados. No projeto, os atributos são privados e o acesso ocorre por métodos.

Exemplo em `Pessoa.java`:

```java
private String nome;

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    if (nome == null || nome.trim().isEmpty()) {
        throw new IllegalArgumentException("Nome obrigatorio");
    }
    this.nome = nome.trim();
}
```

O getter retorna o valor do atributo. O setter valida o valor recebido antes de alterar o estado do objeto. O uso de setters não é obrigatório para todo atributo: identificadores e outros valores fixos possuem apenas getters.

Outro exemplo é `Material`, que altera a disponibilidade através dos métodos `emprestar()` e `devolver()`, em vez de disponibilizar um setter público para o atributo `disponivel`.

### 4.3. Modificadores de acesso

| Modificador | Pra que serve | Aplicação no projeto |
|---|---|---|
| `public` | Permite acesso a partir de outras classes que tenham acesso ao tipo. | Métodos de cadastro, empréstimo e getters. |
| `private` | Restringe o acesso à própria classe e aos tipos aninhados do mesmo contexto. | Atributos das classes e a classe aninhada `Prazo`. |
| `protected` | Permite acesso no mesmo pacote e, conforme as regras do Java, pelas subclasses. | Construtores de `Pessoa` e `Material`. |
| Sem modificador (*package-private*) | Restringe o acesso ao mesmo pacote. | Construtor de `Emprestimo` e método `finalizar()`. |

O modificador de acesso não faz parte da assinatura de um método para fins de sobrecarga.

### 4.4. Construtores, inicialização, this e super

Construtores inicializam objetos. Possuem o mesmo nome da classe, não declaram tipo de retorno e são executados na criação de uma instância.

Exemplo em `Aluno.java`:

```java
public Aluno(int id, String nome, String curso) {
    super(id, nome);
    if (curso == null || curso.trim().isEmpty()) {
        throw new IllegalArgumentException("Curso obrigatorio");
    }
    this.curso = curso;
}
```

- `this.curso` referencia o atributo do objeto atual, diferenciando-o do parâmetro `curso`.
- `super(id, nome)` chama o construtor da superclasse `Pessoa`.
- `this(...)` delega a inicialização a outro construtor da mesma classe.
- Construtores não são herdados nem sobrescritos.
- Quando nenhum construtor é declarado, o compilador fornece um construtor padrão sem parâmetros, desde que a inicialização da superclasse seja válida.

### 4.5. Herança

A herança permite que uma classe especializada reutilize comportamentos e características de uma classe mais genérica. Em Java, é representada pela palavra-chave `extends`.

```java
public class Aluno extends Pessoa
public class Professor extends Pessoa
public class Livro extends Material
public class Revista extends Material
```

A relação representa uma especialização, ou relação **é um**:

- Todo aluno é uma pessoa.
- Todo professor é uma pessoa.
- Todo livro é um material.
- Toda revista é um material.

Os atributos privados da superclasse integram o estado do objeto, mas não podem ser acessados diretamente pela subclasse. A comunicação ocorre pelos construtores e métodos acessíveis.

Java permite apenas uma superclasse direta por classe, mas permite a implementação de múltiplas interfaces.

### 4.6. Abstração e classes abstratas

A abstração consiste em representar as características essenciais de um objeto, deixando de lado detalhes desnecessários para o problema.

Uma classe abstrata pode ter atributos, construtores, métodos concretos e métodos abstratos. Ela não pode ser instanciada diretamente.

```java
public abstract class Pessoa {
    // Demais atributos e métodos
    public abstract int getLimiteEmprestimos();
}
```

```java
public abstract class Material implements Emprestavel {
    // Demais atributos e métodos
    public abstract String getTipo();
}
```

As classes concretas devem implementar os métodos abstratos ainda pendentes. `Aluno` e `Professor` implementam `getLimiteEmprestimos()`; `Livro` e `Revista` implementam `getTipo()`.

### 4.7. Interfaces e contratos

Uma interface define um contrato de comportamentos que as classes implementadoras devem disponibilizar.

Exemplo completo de `Emprestavel.java`:

```java
public interface Emprestavel {
    boolean estaDisponivel();
    void emprestar() throws BibliotecaException;
    void devolver() throws BibliotecaException;
}
```

A classe `Material` implementa esse contrato:

```java
public abstract class Material implements Emprestavel
```

Os métodos desse contrato são implicitamente públicos e abstratos, pois não possuem corpo nem modificadores especiais. `Material` fornece as implementações concretas, que são herdadas por `Livro` e `Revista`.

| Classe abstrata | Interface |
|---|---|
| Define um tipo base com estado e implementação compartilhada. | Define um contrato que tipos distintos podem implementar. |
| Pode possuir atributos de instância e construtores. | Não possui construtores nem atributos de instância. |
| É herdada com `extends`. | É implementada por uma classe com `implements`. |
| Uma classe pode estender apenas uma classe diretamente. | Uma classe pode implementar várias interfaces. |

Interfaces modernas também podem declarar métodos `default`, `static` e `private` com implementação, além de constantes; esse recurso não foi necessário neste projeto.

### 4.8. Polimorfismo

Polimorfismo permite tratar objetos de tipos diferentes através de uma referência de um tipo comum. A execução de métodos de instância sobrescritos depende do tipo real do objeto.

```java
Pessoa aluno = new Aluno(1, "Gustavo", "Sistemas de Informacao");
Pessoa professor = new Professor(2, "Filipe", "Informatica");

System.out.println(aluno.getLimiteEmprestimos());     // 2
System.out.println(professor.getLimiteEmprestimos()); // 5
```

A classe `Biblioteca` utiliza `pessoa.getLimiteEmprestimos()` sem precisar verificar se o usuário é aluno ou professor.

Também ocorre polimorfismo através da interface:

```java
for (Material m : validados) {
    Emprestavel item = m;
    item.emprestar();
}
```

Assim, um livro ou uma revista pode ser tratado como um objeto emprestável. A chamada respeita o contrato definido pela interface.

### 4.9. Sobrecarga de métodos e construtores (overload)

Sobrecarga ocorre quando existem métodos com o mesmo nome, mas listas de parâmetros diferentes em quantidade, tipos ou ordem. A escolha da versão aplicável ocorre em tempo de compilação.

Em `Biblioteca.java`:

```java
public void cadastrar(Pessoa pessoa) throws BibliotecaException
public void cadastrar(Material material) throws BibliotecaException
```

Também há sobrecarga no empréstimo:

```java
public Emprestimo emprestar(Pessoa pessoa, Material material)
        throws BibliotecaException {
    return emprestar(pessoa, Arrays.asList(material));
}

public Emprestimo emprestar(Pessoa pessoa, List<Material> itens)
        throws BibliotecaException
```

O método que recebe um único material delega para a versão que recebe uma lista, evitando repetir as regras de validação.

Em `Livro.java`, os construtores são sobrecarregados:

```java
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
```

Alterar somente o tipo de retorno, o modificador de acesso ou a cláusula `throws` não cria uma sobrecarga válida. Nenhum dos três diferencia a assinatura do método.

### 4.10. Sobrescrita de métodos (override)

Sobrescrita ocorre quando uma subclasse redefine um método de instância herdado, preservando sua assinatura e respeitando as regras de visibilidade, retorno e exceções.

Exemplo em `Aluno.java`:

```java
@Override
public int getLimiteEmprestimos() {
    return 2;
}

@Override
public String descrever() {
    return "Aluno: " + super.descrever() + " | curso: " + curso;
}
```

`Professor` sobrescreve esses mesmos métodos com seu próprio limite e sua descrição. A anotação `@Override` permite que o compilador verifique se o método realmente sobrescreve ou implementa uma declaração existente.

`super.descrever()` reutiliza o comportamento da classe-pai antes de adicionar informações específicas.

| Overload (sobrecarga) | Override (sobrescrita) |
|---|---|
| Mesmo nome, parâmetros diferentes. | Mesma assinatura em uma subclasse. |
| Pode acontecer na mesma classe. | Exige uma declaração herdada ou contrato a implementar. |
| Método aplicável escolhido na compilação. | Implementação de instância selecionada em execução. |
| Exemplo: `cadastrar(Pessoa)` e `cadastrar(Material)`. | Exemplo: `Aluno.getLimiteEmprestimos()`. |

Métodos privados não são sobrescritos, métodos estáticos podem ser ocultados e métodos `final` não podem ser sobrescritos. Uma sobrescrita não pode reduzir a visibilidade do método original nem ampliar suas exceções verificadas.

### 4.11. static e final

O modificador `static` indica que um membro pertence à classe, e não individualmente a cada objeto.

Em `Material.java`:

```java
private static int proximoCodigo = 1;
private final int codigo;

protected Material(String titulo) {
    setTitulo(titulo);
    codigo = proximoCodigo++;
}
```

`proximoCodigo` é compartilhado por todas as instâncias de `Material` e suas subclasses. Cada material recebe um código próprio, que permanece fixo durante sua existência. Esse contador reinicia quando o programa é executado em uma nova JVM.

O número do próximo empréstimo, por outro lado, é um atributo de instância de `Biblioteca`: cada biblioteca mantém seu próprio contador.

O modificador `final` tem efeitos diferentes conforme o contexto:

| Uso de `final` | Significado | Exemplo |
|---|---|---|
| Atributo | Só pode ser atribuído uma vez. | `private final int id;` |
| Método | Não pode ser sobrescrito em uma subclasse. | `public final int getCodigo()` |
| Classe | Não pode ser estendida. | `private static final class Prazo` |

Em `Emprestimo.java`, a combinação `static final` define a constante:

```java
public static final int PRAZO_DIAS = 7;
```

Importante: uma referência `final` não torna o objeto referenciado imutável. Por exemplo, uma lista declarada `final` ainda pode receber ou remover elementos se for modificável.

### 4.12. Classe Object, toString(), equals() e hashCode()

Todas as classes Java herdam, direta ou indiretamente, de `Object`. Entre seus métodos estão `toString()`, `equals()` e `hashCode()`.

O projeto sobrescreve `toString()` para fornecer representações textuais úteis dos objetos. Exemplo em `Pessoa.java`:

```java
@Override
public String toString() {
    return descrever();
}
```

Isso permite exibir os dados da pessoa usando `System.out.println(pessoa)`, aproveitando o polimorfismo de `descrever()`.

- `==` compara valores primitivos ou, para referências, verifica se ambas apontam para o mesmo objeto.
- `equals()` pode ser sobrescrito para definir igualdade lógica entre objetos.
- Duas instâncias consideradas iguais por `equals()` devem produzir o mesmo `hashCode()`.

As classes do domínio não sobrescrevem `equals()` nem `hashCode()`. Portanto, neste projeto, as verificações de pertencimento de pessoas, materiais e empréstimos realizadas com `contains()` usam, na prática, igualdade por identidade. A prevenção de IDs duplicados de pessoas é feita explicitamente no cadastro.

### 4.13. Associações, agregação, composição e dependência

Os relacionamentos entre classes permitem construir um modelo do domínio.

| Relacionamento | Significado | Aplicação |
|---|---|---|
| Herança (generalização) | Relação de especialização, do tipo “é um”. | `Aluno` é uma `Pessoa`. |
| Realização | Uma classe implementa o contrato de uma interface. | `Material` implementa `Emprestavel`. |
| Associação | Um objeto mantém referência a outro. | `Emprestimo` referencia `Pessoa` e `Material`. |
| Agregação | Relação todo-parte em que as partes podem existir independentemente do todo. | `Biblioteca` reúne pessoas e materiais criados independentemente em `App`. |
| Composição | Relação todo-parte com forte dependência de existência e propriedade. | `Emprestimo` cria e mantém sua própria instância privada de `Prazo`. |
| Dependência | Uma classe utiliza outra para realizar determinada operação. | `App` instancia e usa classes do domínio. |

A classe `Emprestimo` recebe referências a objetos que já existem; finalizar um empréstimo não significa destruir a pessoa ou os materiais envolvidos.

### 4.14. Generics e coleções

O projeto utiliza a interface `List<T>` e a classe `ArrayList<T>` para armazenar objetos.

```java
private final List<Pessoa> pessoas = new ArrayList<>();
private final List<Material> materiais = new ArrayList<>();
private final List<Emprestimo> emprestimos = new ArrayList<>();
```

Os tipos genéricos garantem que a coleção aceite elementos compatíveis com o tipo informado e evitam conversões manuais desnecessárias.

| Método ou recurso | Aplicação |
|---|---|
| `add()` | Inclui objetos em uma lista. |
| `contains()` | Verifica se um objeto está presente. |
| `size()` | Obtém a quantidade de elementos. |
| `isEmpty()` | Verifica se a lista está vazia. |
| `Arrays.asList()` | Converte os argumentos fornecidos em uma lista de tamanho fixo. |
| `new ArrayList<>(itens)` | Cria uma nova lista com as referências dos elementos da coleção recebida. |
| `Collections.unmodifiableList()` | Retorna uma visão que não permite modificar a lista diretamente. |
| `for (Tipo objeto : lista)` | Percorre os elementos sem depender de índices. |

Os getters de listas preservam a estrutura das coleções internas:

```java
public List<Pessoa> getPessoas() {
    return Collections.unmodifiableList(pessoas);
}
```

A visão não é uma cópia imutável: alterações da lista original continuam visíveis e os objetos contidos nela podem manter estado mutável. No construtor de `Emprestimo`, a cópia com `new ArrayList<>(materiais)` evita compartilhar a própria estrutura da lista recebida, mas não clona os materiais.

### 4.15. Exceções: checked, unchecked, throw, throws, try, catch e finally

Exceções representam situações anormais que interrompem o fluxo normal de execução de um método.

O projeto possui uma exceção personalizada em `BibliotecaException.java`:

```java
public class BibliotecaException extends Exception {
    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}
```

Como estende `Exception` e não `RuntimeException`, a classe representa uma exceção verificada (*checked*). Quem chama um método que declara essa exceção deve tratá-la ou propagá-la.

`IllegalArgumentException`, utilizada para validar argumentos inválidos, é uma exceção não verificada (*unchecked*), derivada de `RuntimeException`, e não exige declaração nem tratamento obrigatório.

| Recurso | Função |
|---|---|
| `throw` | Lança efetivamente uma exceção. |
| `throws` | Declara na assinatura as exceções que o método pode propagar. |
| `try` | Delimita o bloco no qual uma exceção pode ocorrer. |
| `catch` | Captura e trata uma exceção compatível. |
| `finally` | Executa normalmente ao sair do bloco try/catch, mesmo havendo exceção ou retorno. |
| `getMessage()` | Recupera a mensagem associada à exceção. |

Exemplo de declaração e lançamento em `Material.java`:

```java
@Override
public void emprestar() throws BibliotecaException {
    if (!disponivel) {
        throw new BibliotecaException("Material indisponivel: " + titulo);
    }
    disponivel = false;
}
```

Exemplo de tratamento em `App.java`:

```java
try {
    biblioteca.emprestar(aluno, outroLivro);
} catch (BibliotecaException e) {
    System.out.println("Operacao recusada: " + e.getMessage());
}
```

O tratamento local permite que o programa prossiga após uma operação recusada. No bloco principal, também é utilizado *multi-catch*:

```java
} catch (BibliotecaException | IllegalArgumentException e) {
    System.err.println("Erro: " + e.getMessage());
} finally {
    System.out.println("\nFim do teste");
}
```

O `finally` é usado para executar uma ação de encerramento. Ele não é uma garantia absoluta em situações como desligamento abrupto da JVM.

### 4.16. Classes aninhadas

A classe `Prazo` é declarada dentro de `Emprestimo`:

```java
private static final class Prazo {
    private final LocalDate vencimento;

    private Prazo(LocalDate vencimento) {
        this.vencimento = vencimento;
    }

    private LocalDate getVencimento() {
        return vencimento;
    }
}
```

- `private`: restringe seu acesso externo.
- `static`: significa que não necessita de uma referência implícita a uma instância externa de `Emprestimo`.
- `final`: proíbe a criação de subclasses.

Ao contrário de uma classe interna não estática (*inner class*), a classe aninhada estática não depende de um objeto externo para ser instanciada. Nesse projeto, cada empréstimo cria seu próprio prazo.

### 4.17. Datas e constantes de negócio

A classe `LocalDate`, do pacote `java.time`, representa uma data sem horário.

```java
this.data = LocalDate.now();
this.prazo = new Prazo(data.plusDays(PRAZO_DIAS));
```

O vencimento é calculado somando sete dias à data de criação. O sistema registra e exibe o vencimento, mas não implementa multa, renovação nem verificação de atraso.

### 4.18. Pacotes, importações e ponto de entrada

Todas as classes do projeto pertencem ao pacote `doo`:

```java
package doo;
```

As importações permitem referenciar os tipos de outros pacotes sem utilizar seus nomes completos. Por exemplo:

```java
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
```

O ponto de entrada do programa é o método:

```java
public static void main(String[] args)
```

- `public`: permite seu acesso pelo mecanismo de inicialização.
- `static`: permite a execução sem instanciar `App`.
- `void`: não retorna valor.
- `String[] args`: recebe argumentos de linha de comando.

### 4.19. Validação e integridade dos objetos

Os construtores e setters validam dados para impedir a criação de objetos com estados inválidos.

A classe `Biblioteca` valida as regras de empréstimo antes de alterar a disponibilidade dos materiais. Só depois de verificar todos os itens é que cria o registro de empréstimo.

Essa separação evita alterações parciais provocadas pelas principais recusas previstas, como itens repetidos, indisponíveis ou acima do limite. Não se trata, entretanto, de uma transação de banco de dados nem de uma operação com controle de concorrência.

## 5. Diagrama de classes UML

O diagrama abaixo apresenta as classes e os principais relacionamentos da implementação.

```mermaid
classDiagram
    class App {
        +main(String[] args) void
    }
    class Biblioteca {
        -String nome
        -int proximoEmprestimo
        -List~Pessoa~ pessoas
        -List~Material~ materiais
        -List~Emprestimo~ emprestimos
        +cadastrar(Pessoa pessoa) void
        +cadastrar(Material material) void
        +contarItensAtivos(Pessoa pessoa) int
        +emprestar(Pessoa pessoa, Material material) Emprestimo
        +emprestar(Pessoa pessoa, List~Material~ itens) Emprestimo
        +devolver(Emprestimo emprestimo) void
    }
    class Pessoa {
        <<abstract>>
        -int id
        -String nome
        +getId() int
        +getNome() String
        +setNome(String nome) void
        +getLimiteEmprestimos() int*
        +descrever() String
    }
    class Aluno {
        -String curso
        +getCurso() String
        +getLimiteEmprestimos() int
        +descrever() String
    }
    class Professor {
        -String departamento
        +getDepartamento() String
        +getLimiteEmprestimos() int
        +descrever() String
    }
    class Emprestavel {
        <<interface>>
        +estaDisponivel() boolean
        +emprestar() void
        +devolver() void
    }
    class Material {
        <<abstract>>
        -int codigo
        -String titulo
        -boolean disponivel
        +getCodigo() int
        +getTitulo() String
        +setTitulo(String titulo) void
        +estaDisponivel() boolean
        +emprestar() void
        +devolver() void
        +getTipo() String*
    }
    class Livro {
        -String autor
        +getAutor() String
        +getTipo() String
    }
    class Revista {
        -int edicao
        +getEdicao() int
        +getTipo() String
    }
    class Emprestimo {
        -int id
        -Pessoa pessoa
        -LocalDate data
        -List~Material~ materiais
        -boolean ativo
        +getVencimento() LocalDate
        +getMateriais() List~Material~
        +isAtivo() boolean
        ~finalizar() void
    }
    class Prazo {
        -LocalDate vencimento
    }
    class Exception
    class BibliotecaException
    Pessoa <|-- Aluno
    Pessoa <|-- Professor
    Material <|-- Livro
    Material <|-- Revista
    Emprestavel <|.. Material
    Exception <|-- BibliotecaException
    Biblioteca o-- "0..*" Pessoa : pessoas
    Biblioteca o-- "0..*" Material : acervo
    Biblioteca --> "0..*" Emprestimo : historico
    Emprestimo --> "1" Pessoa : usuario
    Emprestimo --> "1..*" Material : itens
    Emprestimo *-- "1" Prazo : vencimento
    App ..> Biblioteca : utiliza
    Biblioteca ..> BibliotecaException : lanca
```

### Multiplicidades e símbolos

| Notação | Significado |
|---|---|
| `1` | Exatamente um objeto. |
| `0..1` | Nenhum ou um objeto. |
| `0..*` | Nenhum ou vários objetos. |
| `1..*` | Um ou vários objetos; pelo menos um é obrigatório. |
| `+` | Visibilidade pública. |
| `-` | Visibilidade privada. |
| `#` | Visibilidade protegida. |
| `~` | Visibilidade de pacote. |

No fluxo de negócio, uma biblioteca pode conter zero ou vários cadastros e registros de empréstimo. Cada empréstimo criado pela biblioteca pertence a uma pessoa e contém pelo menos um material. O diagrama simplifica os métodos e atributos para destacar a estrutura principal do projeto.

## 6. Fluxo de funcionamento

### Cadastro

1. A aplicação cria os objetos `Biblioteca`, `Aluno`, `Professor`, `Livro` e `Revista`.
2. A biblioteca recebe as pessoas e materiais pelos métodos sobrecarregados `cadastrar()`.
3. Os cadastros inválidos e as duplicidades previstas são recusados mediante exceções.

### Empréstimo

1. Verifica se a pessoa está cadastrada.
2. Verifica se a seleção de materiais é válida e não está vazia.
3. Calcula a quantidade de itens já emprestados à pessoa.
4. Confere se o novo pedido ultrapassa seu limite.
5. Verifica se cada material está cadastrado, não aparece repetido no pedido e está disponível.
6. Marca os materiais como emprestados pelo contrato `Emprestavel`.
7. Cria o objeto `Emprestimo`, calcula o prazo e o adiciona ao histórico.

### Devolução

1. Verifica se o empréstimo pertence ao histórico e continua ativo.
2. Confere a consistência da disponibilidade de todos os itens.
3. Marca os materiais como disponíveis.
4. Finaliza o empréstimo, mantendo seu registro no histórico.

## 7. Como executar

### Requisitos

- JDK com os comandos `java` e `javac` disponíveis no PATH.
- A pasta `substitutiva` deve ser aberta como raiz do projeto.
- Não há necessidade de Maven, Gradle, banco de dados ou bibliotecas externas.

Os arquivos `.class` incluídos no arquivo original foram compilados para **Java 25** (versão de classe 69). Para utilizá-los diretamente, use Java 25 ou superior. Caso utilize outro JDK compatível com o código-fonte, recompile as classes antes de executar. O código-fonte usa recursos presentes desde Java 8, incluindo `LocalDate`. A recompilação e a execução foram verificadas com Java 21; a compatibilidade com outras versões não foi testada.

### Pelo Visual Studio Code

1. Instale o JDK e configure o Java no computador.
2. Instale a extensão *Extension Pack for Java*.
3. Abra a pasta `substitutiva` no VS Code.
4. Abra `src/doo/App.java` e execute o método `main`.

### Pelo terminal (Windows CMD, PowerShell ou Linux)

Na raiz do projeto, confira a instalação:

```bash
java -version
javac -version
```

Compile os arquivos:

```bash
javac -encoding UTF-8 -sourcepath src -d bin src/doo/App.java
```

Execute:

```bash
java -cp bin doo.App
```

O parâmetro `-sourcepath src` indica onde estão os demais arquivos-fonte; `-d bin` determina o destino das classes compiladas; `-cp bin` indica o diretório onde buscar as classes na execução.

## 8. Demonstração e resultado esperado

O arquivo `App.java` funciona como um cenário de demonstração manual, executando tanto operações válidas como inválidas.

| Operação | Resultado esperado |
|---|---|
| Cadastrar Gustavo e Filipe | Cadastro realizado. |
| Cadastrar dois livros e uma revista | Materiais disponíveis no acervo. |
| Gustavo solicita um livro e uma revista | Empréstimo nº 1 realizado com 2 itens. |
| Gustavo tenta solicitar um terceiro material | Recusado por exceder o limite de aluno. |
| Filipe tenta solicitar o livro já emprestado | Recusado por indisponibilidade. |
| Filipe solicita o outro livro | Empréstimo nº 2 realizado. |
| Devolver o empréstimo nº 1 | Livro e revista voltam a ficar disponíveis. |
| Consultar histórico | Empréstimo nº 1 devolvido; nº 2 ativo. |

Ao final, a situação esperada é:

```text
ACERVO FINAL
1 - Livro: Introducao a Java [disponivel] | autor: Autor Exemplo
2 - Revista: Tecnologia Hoje [disponivel] | edicao: 12
3 - Livro: Banco de Dados [emprestado] | autor: Autor desconhecido

Fim do teste
```

A data exibida no histórico de empréstimos depende do dia da execução. O cenário foi recompilado a partir dos arquivos-fonte e executado com Java 21. A saída acima corresponde ao acervo final observado no teste.

## 9. Conteúdos complementares de DOO

Os tópicos a seguir complementam os fundamentos e a organização de programas orientados a objetos em Java. Alguns aparecem indiretamente no projeto; outros são possíveis extensões, conforme indicado.

| Conceito | Explicação |
|---|---|
| Upcasting | Conversão implícita de uma referência especializada para um tipo mais genérico. Já ocorre em `Pessoa aluno = new Aluno(...)`. |
| Downcasting | Conversão explícita para um subtipo; deve ser feita somente quando o objeto é compatível. |
| `instanceof` | Verifica se a referência é compatível com um tipo, podendo evitar um cast inválido. |
| `enum` | Define um conjunto fixo de valores. Poderia representar situações do empréstimo como ativo e devolvido, em vez de um booleano. |
| Arrays | Coleções indexadas com comprimento fixo; aparecem indiretamente no parâmetro de `main` e no uso de `Arrays.asList()`. |
| `Set` | Coleção de elementos sem duplicidade conforme sua regra de igualdade. Não é utilizada nesta versão. |
| `Map` | Estrutura de chave e valor. Poderia agilizar a busca de pessoas por ID ou materiais por código. |
| Classes internas não estáticas | Tipos declarados dentro de outra classe, associados a uma instância externa. |
| Classes anônimas | Implementações de classes ou interfaces sem um nome de classe explícito. |
| MVC | Padrão que separa modelo, visão e controlador. O sistema tem classes de domínio e uma aplicação de demonstração, mas não implementa uma arquitetura MVC completa. |
| Testes unitários | Verificam comportamentos isolados de forma automática. O `App` demonstra cenários, mas não há suíte automatizada com JUnit. |

Exemplo complementar de downcasting seguro (não utilizado no fluxo atual):

```java
if (pessoa instanceof Aluno) {
    Aluno aluno = (Aluno) pessoa;
    System.out.println(aluno.getCurso());
}
```

Sempre que um comportamento puder ser resolvido pelo polimorfismo, como consultar o limite de empréstimo, não é necessário identificar manualmente o subtipo.

### Princípios de projeto

- **Responsabilidade:** as classes possuem papéis distintos, separando pessoas, materiais, empréstimos e gerenciamento.
- **Reutilização:** métodos e classes-base centralizam comportamentos compartilhados.
- **Coesão:** os métodos de cada classe trabalham em torno de seu propósito principal.
- **Acoplamento:** o uso de tipos abstratos e interfaces reduz a necessidade de depender de classes específicas.

Essas características se relacionam com princípios de SOLID, especialmente responsabilidade única, aberto/fechado e substituição de Liskov. Elas não constituem uma afirmação de que o sistema implemente integralmente todos os princípios SOLID.

## 10. Resumo para revisão

| Pergunta | Resposta |
|---|---|
| O que é uma classe? | Molde que define atributos e comportamentos de objetos. |
| O que é um objeto? | Instância de uma classe. |
| Quais são os quatro pilares da OO? | Abstração, encapsulamento, herança e polimorfismo. |
| Por que `Pessoa` é abstrata? | Define características comuns e exige comportamentos específicos dos tipos concretos. |
| Para que serve `Emprestavel`? | Define o contrato de operações de empréstimo e devolução. |
| Diferença entre `extends` e `implements`? | Uma classe usa `extends` para herdar de outra classe e `implements` para implementar uma interface. |
| Diferença entre overload e override? | Overload usa parâmetros diferentes; override redefine um método herdado com a mesma assinatura. |
| É possível sobrecarregar alterando apenas o retorno? | Não. O tipo de retorno não diferencia a assinatura para sobrecarga. |
| Para que serve `super`? | Acessa construtores ou membros acessíveis da superclasse. |
| Para que serve `this`? | Referencia a instância atual ou delega para outro construtor da mesma classe. |
| O que acontece com um método `final`? | Pode ser herdado, quando acessível, mas não pode ser sobrescrito. |
| Por que usar `List<Pessoa>`? | Para manter uma coleção tipada de pessoas, inclusive alunos e professores. |
| Por que usar `throw`? | Para lançar uma exceção em uma situação inválida. |
| Por que usar `throws`? | Para declarar exceções que podem ser propagadas pelo método. |
| Por que a exceção personalizada precisa ser tratada ou propagada? | Porque `BibliotecaException` é uma exceção verificada. |
| O que significa multiplicidade `1..*`? | Pelo menos um objeto é obrigatório. |
| Onde está a composição? | Na relação entre um empréstimo e seu prazo criado internamente. |
| Qual é a diferença entre `==` e `equals()`? | Para referências, o primeiro compara identidade; o segundo pode expressar igualdade lógica. |

## 11. Considerações finais

O sistema demonstra como a orientação a objetos ajuda a organizar um problema real em classes com responsabilidades específicas. A herança e a abstração permitem compartilhar estruturas, enquanto a sobrescrita, o polimorfismo e as interfaces permitem especializar comportamentos. O encapsulamento e o tratamento de exceções auxiliam na proteção do estado e no cumprimento das regras de negócio.

A avaliação reúne conceitos fundamentais e intermediários de DOO aplicados a um sistema de biblioteca acadêmica em Java. O código apresentado é a base desta documentação, e os tópicos complementares foram incluídos para revisão conceitual.

---

*Documentação da Avaliação Substitutiva de Desenvolvimento Orientado a Objetos — Gustavo Silva Campos.*
