# Sistema de Gerenciamento de Biblioteca

Um projeto Java básico para aprendizado de **Orientação a Objetos** com foco em **Encapsulamento**.

## 📚 Sobre o Projeto

Este é um sistema de gerenciamento de biblioteca desenvolvido em Java que demonstra os conceitos fundamentais de Orientação a Objetos, especialmente o **encapsulamento**. O sistema permite gerenciar livros, usuários e operações de empréstimo/devolução através de uma interface de console interativa.

## 🎯 Conceitos de OO Demonstrados

### Encapsulamento

O projeto demonstra encapsulamento através de:

- **Atributos privados**: Todos os atributos das classes são privados, protegendo o acesso direto aos dados
- **Métodos públicos (getters/setters)**: Acesso controlado aos atributos através de métodos públicos
- **Validação de dados**: Os setters validam os dados antes de modificar os atributos
- **Ocultação de implementação**: A lógica interna das classes está escondida do usuário

### Outros Conceitos

- **Classes e Objetos**: Modelagem de entidades do mundo real (Livro, Usuario)
- **Composição**: Usuario possui uma lista de Livros emprestados
- **Métodos de instância**: Comportamentos específicos de cada objeto
- **Construtores**: Inicialização adequada dos objetos

## 📁 Estrutura do Projeto

```
biblioteca-java/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── biblioteca/
│                   ├── Main.java                    # Classe principal com menu
│                   ├── model/
│                   │   ├── Livro.java              # Modelo de Livro
│                   │   └── Usuario.java            # Modelo de Usuário
│                   ├── service/
│                   │   └── BibliotecaService.java  # Lógica de negócio
│                   └── util/
│                       └── InputUtil.java          # Utilitários de entrada
├── bin/                                             # Classes compiladas
├── compilar.sh                                      # Script de compilação
├── executar.sh                                      # Script de execução
└── README.md                                        # Este arquivo
```

## 🚀 Como Executar

### Pré-requisitos

- Java JDK 11 ou superior instalado
- Terminal/Console

### Passo 1: Compilar o Projeto

```bash
cd biblioteca-java
./compilar.sh
```

Ou manualmente:

```bash
javac -d bin -sourcepath src/main/java src/main/java/com/biblioteca/Main.java
```

### Passo 2: Executar o Sistema

```bash
./executar.sh
```

Ou manualmente:

```bash
java -cp bin com.biblioteca.Main
```

## 🎮 Como Usar

Ao executar o sistema, você verá um menu interativo com as seguintes opções:

1. **Listar todos os livros** - Exibe todo o acervo da biblioteca
2. **Listar livros disponíveis** - Exibe apenas livros que podem ser emprestados
3. **Cadastrar novo livro** - Adiciona um novo livro ao acervo
4. **Listar usuários** - Exibe todos os usuários cadastrados e seus empréstimos
5. **Cadastrar novo usuário** - Adiciona um novo usuário ao sistema
6. **Realizar empréstimo** - Empresta um livro para um usuário
7. **Realizar devolução** - Devolve um livro emprestado
0. **Sair** - Encerra o sistema

### Dados de Exemplo

O sistema já vem com dados pré-cadastrados para facilitar os testes:

**Livros:**
- L001 - Clean Code (Robert C. Martin)
- L002 - Design Patterns (Gang of Four)
- L003 - Effective Java (Joshua Bloch)
- L004 - Java: Como Programar (Deitel & Deitel)

**Usuários:**
- U001 - João Silva (joao@email.com)
- U002 - Maria Santos (maria@email.com)

### Exemplo de Uso

```
1. Liste os livros disponíveis (opção 2)
2. Realize um empréstimo (opção 6)
   - Código do livro: L001
   - ID do usuário: U001
3. Liste os usuários para ver o empréstimo (opção 4)
4. Realize a devolução (opção 7)
   - Código do livro: L001
   - ID do usuário: U001
```

## 📖 Aprendendo com o Código

### 1. Classe Livro (model/Livro.java)

Observe como o encapsulamento é aplicado:

```java
// Atributos PRIVADOS - não podem ser acessados diretamente
private String titulo;
private boolean disponivel;

// Métodos PÚBLICOS - acesso controlado
public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    // VALIDAÇÃO - protege a integridade dos dados
    if (titulo != null && !titulo.trim().isEmpty()) {
        this.titulo = titulo;
    } else {
        throw new IllegalArgumentException("Título não pode ser vazio");
    }
}
```

**Por que isso é importante?**
- Protege os dados de modificações inválidas
- Permite adicionar validações e regras de negócio
- Facilita manutenção e evolução do código

### 2. Classe Usuario (model/Usuario.java)

Demonstra composição e encapsulamento de coleções:

```java
// Lista PRIVADA - protegida
private List<Livro> livrosEmprestados;

// Retorna uma CÓPIA para proteger o encapsulamento
public List<Livro> getLivrosEmprestados() {
    return new ArrayList<>(livrosEmprestados);
}
```

**Por que retornar uma cópia?**
- Evita que código externo modifique a lista diretamente
- Mantém o controle sobre as operações na lista
- Garante a integridade dos dados

### 3. Classe BibliotecaService (service/BibliotecaService.java)

Encapsula toda a lógica de negócio:

```java
public String emprestarLivro(String codigoLivro, String idUsuario) {
    // Validações encapsuladas
    // Regras de negócio centralizadas
    // Retorno padronizado
}
```

**Vantagens:**
- Lógica centralizada e reutilizável
- Fácil de testar e manter
- Separa responsabilidades (separação de camadas)

## 🔍 Exercícios Sugeridos

Para aprofundar seu aprendizado, tente implementar:

1. **Adicionar categoria aos livros** (Ficção, Técnico, etc.)
2. **Implementar data de empréstimo e devolução**
3. **Adicionar multa por atraso na devolução**
4. **Criar um sistema de busca de livros por título ou autor**
5. **Implementar persistência de dados em arquivo**
6. **Adicionar diferentes tipos de usuários** (Professor, Aluno) usando Herança

## 💡 Próximos Passos no Aprendizado

Depois de dominar este projeto, você pode evoluir para:

1. **Herança e Polimorfismo**: Criar diferentes tipos de livros (LivroFisico, Ebook)
2. **Interfaces**: Definir contratos para diferentes serviços
3. **Classes Abstratas**: Criar uma hierarquia de usuários
4. **Tratamento de Exceções**: Criar exceções personalizadas
5. **Coleções Avançadas**: Usar HashMap para busca mais eficiente
6. **Persistência**: Salvar dados em banco de dados ou arquivos

## 📝 Notas Importantes

- O sistema usa `Scanner` para entrada de dados no console
- Limite de 3 livros por usuário simultaneamente
- Validações básicas estão implementadas nos setters
- O código possui comentários explicativos para facilitar o aprendizado

## 🤝 Contribuindo para seu Aprendizado

Este projeto foi criado com propósito educacional. Sinta-se livre para:

- Modificar e experimentar com o código
- Adicionar novas funcionalidades
- Refatorar usando outros conceitos de OO
- Compartilhar com outros estudantes

## 📚 Recursos Adicionais

Para aprofundar seus conhecimentos em Java e OO:

- **Livro**: "Java: Como Programar" - Deitel & Deitel
- **Livro**: "Effective Java" - Joshua Bloch
- **Documentação**: [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- **Prática**: [Exercism Java Track](https://exercism.org/tracks/java)

---

**Bons estudos e divirta-se programando! 🚀**
