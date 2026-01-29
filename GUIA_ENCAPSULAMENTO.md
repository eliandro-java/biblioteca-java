# Guia de Aprendizado: Encapsulamento em Java

## 📌 O que é Encapsulamento?

**Encapsulamento** é um dos quatro pilares da Orientação a Objetos (junto com Herança, Polimorfismo e Abstração). Ele consiste em **ocultar os detalhes internos de implementação** de uma classe e **controlar o acesso** aos seus dados através de métodos públicos.

### Analogia do Mundo Real

Pense em um carro:
- Você não precisa saber como o motor funciona internamente
- Você interage com o carro através de interfaces simples: volante, pedais, câmbio
- O fabricante pode mudar o motor internamente sem afetar como você dirige

Da mesma forma, uma classe encapsulada:
- Esconde seus detalhes internos (atributos privados)
- Fornece interfaces públicas (métodos públicos)
- Pode mudar sua implementação interna sem afetar quem usa a classe

## 🎯 Por que Encapsular?

### 1. Proteção de Dados

**Sem encapsulamento:**
```java
public class Livro {
    public String titulo;  // Qualquer um pode modificar!
    public int anoPublicacao;
}

// Uso:
Livro livro = new Livro();
livro.titulo = "";  // ❌ Título vazio - inválido!
livro.anoPublicacao = -500;  // ❌ Ano negativo - absurdo!
```

**Com encapsulamento:**
```java
public class Livro {
    private String titulo;  // Protegido!
    private int anoPublicacao;
    
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
    }
    
    public void setAnoPublicacao(int ano) {
        if (ano > 0 && ano <= 2026) {
            this.anoPublicacao = ano;
        } else {
            throw new IllegalArgumentException("Ano inválido");
        }
    }
}

// Uso:
Livro livro = new Livro();
livro.setTitulo("");  // ✅ Lança exceção - dados protegidos!
livro.setAnoPublicacao(-500);  // ✅ Lança exceção - validação funcionou!
```

### 2. Controle de Acesso

Você pode controlar **como** e **quando** os dados são acessados:

```java
public class Usuario {
    private List<Livro> livrosEmprestados;
    private static final int LIMITE = 3;
    
    // Não permite acesso direto à lista
    // Retorna uma cópia para proteger a lista interna
    public List<Livro> getLivrosEmprestados() {
        return new ArrayList<>(livrosEmprestados);
    }
    
    // Controla a adição com regras de negócio
    public boolean adicionarLivro(Livro livro) {
        if (livrosEmprestados.size() < LIMITE) {
            livrosEmprestados.add(livro);
            return true;
        }
        return false;  // Limite atingido
    }
}
```

### 3. Flexibilidade e Manutenção

Com encapsulamento, você pode mudar a implementação interna sem afetar o código que usa a classe:

```java
// Versão 1: armazena ano como int
public class Livro {
    private int anoPublicacao;
    
    public int getAnoPublicacao() {
        return anoPublicacao;
    }
}

// Versão 2: mudou para LocalDate, mas a interface permanece igual!
public class Livro {
    private LocalDate dataPublicacao;
    
    public int getAnoPublicacao() {
        return dataPublicacao.getYear();  // Implementação mudou
    }
}
// ✅ Código que usa getAnoPublicacao() continua funcionando!
```

## 🔑 Modificadores de Acesso em Java

Java possui quatro níveis de acesso:

| Modificador | Classe | Pacote | Subclasse | Todos |
|-------------|--------|--------|-----------|-------|
| `private`   | ✅     | ❌     | ❌        | ❌    |
| (default)   | ✅     | ✅     | ❌        | ❌    |
| `protected` | ✅     | ✅     | ✅        | ❌    |
| `public`    | ✅     | ✅     | ✅        | ✅    |

### Regra de Ouro

Para um bom encapsulamento:
- **Atributos**: sempre `private`
- **Métodos de acesso (getters/setters)**: `public`
- **Métodos auxiliares internos**: `private`
- **Constantes**: `public static final` (se devem ser compartilhadas)

## 📚 Exemplos no Projeto

### Exemplo 1: Classe Livro

```java
public class Livro {
    // ❌ NÃO FAÇA ISSO:
    // public String codigo;
    // public boolean disponivel;
    
    // ✅ FAÇA ISSO:
    private String codigo;
    private boolean disponivel;
    
    // Acesso controlado
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        if (codigo != null && !codigo.trim().isEmpty()) {
            this.codigo = codigo;
        } else {
            throw new IllegalArgumentException("Código não pode ser vazio");
        }
    }
    
    // Método de negócio que encapsula lógica
    public boolean emprestar() {
        if (disponivel) {
            disponivel = false;
            return true;
        }
        return false;
    }
}
```

**Benefícios:**
- `codigo` não pode ser modificado para um valor inválido
- A lógica de empréstimo está encapsulada no método `emprestar()`
- Não é possível emprestar um livro já emprestado

### Exemplo 2: Proteção de Coleções

```java
public class Usuario {
    private List<Livro> livrosEmprestados;
    
    // ❌ PERIGO: Retorna a lista original
    public List<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }
    
    // ✅ SEGURO: Retorna uma cópia
    public List<Livro> getLivrosEmprestados() {
        return new ArrayList<>(livrosEmprestados);
    }
}
```

**Por quê?**

```java
// Com retorno da lista original (PERIGO):
Usuario usuario = new Usuario();
List<Livro> livros = usuario.getLivrosEmprestados();
livros.clear();  // ❌ Limpou a lista interna do usuário!

// Com retorno de cópia (SEGURO):
Usuario usuario = new Usuario();
List<Livro> livros = usuario.getLivrosEmprestados();
livros.clear();  // ✅ Limpou apenas a cópia, lista interna intacta!
```

### Exemplo 3: Encapsulamento de Lógica de Negócio

```java
public class BibliotecaService {
    private List<Livro> acervo;
    private List<Usuario> usuarios;
    
    // Toda a lógica de empréstimo encapsulada
    public String emprestarLivro(String codigoLivro, String idUsuario) {
        Livro livro = buscarLivroPorCodigo(codigoLivro);
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        
        // Validações centralizadas
        if (livro == null) {
            return "Erro: Livro não encontrado.";
        }
        
        if (usuario == null) {
            return "Erro: Usuário não encontrado.";
        }
        
        if (!livro.isDisponivel()) {
            return "Erro: Livro já está emprestado.";
        }
        
        if (!usuario.podeEmprestar()) {
            return "Erro: Usuário atingiu o limite de empréstimos.";
        }
        
        // Operação
        livro.emprestar();
        usuario.adicionarLivroEmprestado(livro);
        
        return "Sucesso: Livro emprestado com sucesso!";
    }
}
```

**Vantagens:**
- Toda a lógica está em um único lugar
- Fácil de testar e manter
- Validações consistentes
- Código reutilizável

## 🎓 Boas Práticas

### 1. Sempre Valide nos Setters

```java
public void setEmail(String email) {
    if (email != null && email.contains("@")) {
        this.email = email;
    } else {
        throw new IllegalArgumentException("Email inválido");
    }
}
```

### 2. Use Getters para Lógica Derivada

```java
public class Usuario {
    private List<Livro> livrosEmprestados;
    
    // Não precisa de um atributo separado
    public int getQuantidadeLivrosEmprestados() {
        return livrosEmprestados.size();
    }
}
```

### 3. Não Crie Getters/Setters Desnecessários

Se um atributo não deve ser modificado após a criação, não crie um setter:

```java
public class Livro {
    private final String codigo;  // Imutável
    
    public Livro(String codigo) {
        this.codigo = codigo;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    // ❌ NÃO crie setCodigo() se o código não deve mudar
}
```

### 4. Use Constantes para Limites

```java
public class Usuario {
    private static final int LIMITE_EMPRESTIMOS = 3;  // Encapsula a regra
    
    public boolean podeEmprestar() {
        return livrosEmprestados.size() < LIMITE_EMPRESTIMOS;
    }
}
```

## 🚫 Erros Comuns

### Erro 1: Getters que Quebram o Encapsulamento

```java
// ❌ ERRADO
public Date getDataNascimento() {
    return dataNascimento;  // Date é mutável!
}

// ✅ CORRETO
public Date getDataNascimento() {
    return new Date(dataNascimento.getTime());  // Retorna cópia
}

// ✅ MELHOR AINDA (Java 8+)
public LocalDate getDataNascimento() {
    return dataNascimento;  // LocalDate é imutável
}
```

### Erro 2: Validação Inconsistente

```java
// ❌ ERRADO
public Livro(String titulo) {
    this.titulo = titulo;  // Sem validação
}

public void setTitulo(String titulo) {
    if (titulo != null && !titulo.isEmpty()) {
        this.titulo = titulo;  // Com validação
    }
}

// ✅ CORRETO - Use o setter no construtor
public Livro(String titulo) {
    setTitulo(titulo);  // Reutiliza a validação
}
```

### Erro 3: Expor Detalhes de Implementação

```java
// ❌ ERRADO
public ArrayList<Livro> getLivros() {
    return livros;  // Expõe que é ArrayList
}

// ✅ CORRETO
public List<Livro> getLivros() {
    return new ArrayList<>(livros);  // Interface genérica
}
```

## 🔬 Exercícios Práticos

### Exercício 1: Adicionar Validação

Modifique a classe `Livro` para adicionar validação no ano de publicação:
- Não pode ser negativo
- Não pode ser maior que o ano atual
- Deve ser maior que 1450 (invenção da imprensa)

### Exercício 2: Proteger Coleção

Crie uma classe `Biblioteca` que tenha uma lista de livros e implemente métodos para:
- Adicionar livro (sem permitir duplicatas)
- Remover livro
- Buscar livro por código
- Listar todos os livros (retornando uma cópia)

### Exercício 3: Encapsular Lógica

Adicione à classe `Usuario` um método `podeEmprestarLivro(Livro livro)` que verifica:
- Se o usuário não atingiu o limite de empréstimos
- Se o livro está disponível
- Se o usuário já não tem esse livro emprestado

## 📖 Resumo

**Encapsulamento é:**
- Tornar atributos `private`
- Fornecer acesso através de métodos `public`
- Validar dados nos setters
- Proteger coleções retornando cópias
- Encapsular lógica de negócio em métodos
- Ocultar detalhes de implementação

**Benefícios:**
- ✅ Dados protegidos contra valores inválidos
- ✅ Código mais fácil de manter e modificar
- ✅ Reduz acoplamento entre classes
- ✅ Facilita testes e debugging
- ✅ Permite evolução do código sem quebrar compatibilidade

**Lembre-se:** Encapsulamento não é apenas sobre getters e setters, é sobre **controlar o acesso** e **proteger a integridade** dos dados da sua classe!

---

**Continue praticando e explorando o código do projeto para solidificar esses conceitos! 🚀**
