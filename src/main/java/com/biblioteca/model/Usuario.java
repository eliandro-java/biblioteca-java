package com.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um Usuário da biblioteca.
 * Demonstra encapsulamento e composição (usuário possui lista de livros).
 */
public class Usuario {
    // Atributos privados
    private String id;
    private String nome;
    private String email;
    private List<Livro> livrosEmprestados;
    private static final int LIMITE_EMPRESTIMOS = 3;
    
    /**
     * Construtor
     */
    public Usuario(String id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.livrosEmprestados = new ArrayList<>();
    }
    
    // Getters e Setters
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("ID não pode ser vazio");
        }
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            throw new IllegalArgumentException("Email inválido");
        }
    }
    
    /**
     * Retorna uma cópia da lista para proteger o encapsulamento
     */
    public List<Livro> getLivrosEmprestados() {
        return new ArrayList<>(livrosEmprestados);
    }
    
    public int getQuantidadeLivrosEmprestados() {
        return livrosEmprestados.size();
    }
    
    /**
     * Verifica se o usuário pode emprestar mais livros
     */
    public boolean podeEmprestar() {
        return livrosEmprestados.size() < LIMITE_EMPRESTIMOS;
    }
    
    /**
     * Adiciona um livro à lista de empréstimos
     */
    public boolean adicionarLivroEmprestado(Livro livro) {
        if (podeEmprestar() && !livrosEmprestados.contains(livro)) {
            livrosEmprestados.add(livro);
            return true;
        }
        return false;
    }
    
    /**
     * Remove um livro da lista de empréstimos
     */
    public boolean removerLivroEmprestado(Livro livro) {
        return livrosEmprestados.remove(livro);
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (Livros emprestados: %d/%d)", 
            id, 
            nome, 
            email,
            livrosEmprestados.size(),
            LIMITE_EMPRESTIMOS);
    }
}
