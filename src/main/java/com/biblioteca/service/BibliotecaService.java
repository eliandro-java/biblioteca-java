package com.biblioteca.service;

import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe de serviço que gerencia as operações da biblioteca.
 * Demonstra encapsulamento da lógica de negócio.
 */
public class BibliotecaService {
    // Atributos privados - coleções encapsuladas
    private List<Livro> acervo;
    private List<Usuario> usuarios;
    
    /**
     * Construtor - inicializa as coleções
     */
    public BibliotecaService() {
        this.acervo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        inicializarDadosExemplo();
    }
    
    /**
     * Adiciona alguns dados de exemplo para facilitar os testes
     */
    private void inicializarDadosExemplo() {
        // Adicionar livros de exemplo
        acervo.add(new Livro("L001", "Clean Code", "Robert C. Martin", 2008));
        acervo.add(new Livro("L002", "Design Patterns", "Gang of Four", 1994));
        acervo.add(new Livro("L003", "Effective Java", "Joshua Bloch", 2018));
        acervo.add(new Livro("L004", "Java: Como Programar", "Deitel & Deitel", 2016));
        
        // Adicionar usuários de exemplo
        usuarios.add(new Usuario("U001", "João Silva", "joao@email.com"));
        usuarios.add(new Usuario("U002", "Maria Santos", "maria@email.com"));
    }
    
    // ===== OPERAÇÕES COM LIVROS =====
    
    /**
     * Adiciona um livro ao acervo
     */
    public boolean adicionarLivro(Livro livro) {
        if (livro != null && buscarLivroPorCodigo(livro.getCodigo()) == null) {
            acervo.add(livro);
            return true;
        }
        return false;
    }
    
    /**
     * Busca um livro pelo código
     */
    public Livro buscarLivroPorCodigo(String codigo) {
        for (Livro livro : acervo) {
            if (livro.getCodigo().equalsIgnoreCase(codigo)) {
                return livro;
            }
        }
        return null;
    }
    
    /**
     * Lista todos os livros do acervo
     */
    public List<Livro> listarTodosLivros() {
        return new ArrayList<>(acervo);
    }
    
    /**
     * Lista apenas livros disponíveis
     */
    public List<Livro> listarLivrosDisponiveis() {
        List<Livro> disponiveis = new ArrayList<>();
        for (Livro livro : acervo) {
            if (livro.isDisponivel()) {
                disponiveis.add(livro);
            }
        }
        return disponiveis;
    }
    
    // ===== OPERAÇÕES COM USUÁRIOS =====
    
    /**
     * Adiciona um usuário
     */
    public boolean adicionarUsuario(Usuario usuario) {
        if (usuario != null && buscarUsuarioPorId(usuario.getId()) == null) {
            usuarios.add(usuario);
            return true;
        }
        return false;
    }
    
    /**
     * Busca um usuário pelo ID
     */
    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equalsIgnoreCase(id)) {
                return usuario;
            }
        }
        return null;
    }
    
    /**
     * Lista todos os usuários
     */
    public List<Usuario> listarTodosUsuarios() {
        return new ArrayList<>(usuarios);
    }
    
    // ===== OPERAÇÕES DE EMPRÉSTIMO =====
    
    /**
     * Realiza o empréstimo de um livro para um usuário
     */
    public String emprestarLivro(String codigoLivro, String idUsuario) {
        Livro livro = buscarLivroPorCodigo(codigoLivro);
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        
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
            return "Erro: Usuário atingiu o limite de empréstimos (3 livros).";
        }
        
        // Realizar o empréstimo
        livro.emprestar();
        usuario.adicionarLivroEmprestado(livro);
        
        return "Sucesso: Livro emprestado com sucesso!";
    }
    
    /**
     * Realiza a devolução de um livro
     */
    public String devolverLivro(String codigoLivro, String idUsuario) {
        Livro livro = buscarLivroPorCodigo(codigoLivro);
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        
        if (livro == null) {
            return "Erro: Livro não encontrado.";
        }
        
        if (usuario == null) {
            return "Erro: Usuário não encontrado.";
        }
        
        if (livro.isDisponivel()) {
            return "Erro: Este livro não está emprestado.";
        }
        
        if (!usuario.getLivrosEmprestados().contains(livro)) {
            return "Erro: Este livro não está emprestado para este usuário.";
        }
        
        // Realizar a devolução
        livro.devolver();
        usuario.removerLivroEmprestado(livro);
        
        return "Sucesso: Livro devolvido com sucesso!";
    }
}
