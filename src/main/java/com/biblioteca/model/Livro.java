package com.biblioteca.model;

/**
 * Classe que representa um Livro na biblioteca.
 * Demonstra o conceito de ENCAPSULAMENTO através de:
 * - Atributos privados
 * - Métodos getters e setters públicos
 * - Validação de dados
 */
public class Livro {
    // Atributos privados (encapsulamento)
    private String codigo;
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;
    
    /**
     * Construtor completo
     */
    public Livro(String codigo, String titulo, String autor, int anoPublicacao) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true; // Por padrão, livro está disponível
    }
    
    // Getters e Setters (acesso controlado aos atributos privados)
    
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
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
        if (autor != null && !autor.trim().isEmpty()) {
            this.autor = autor;
        } else {
            throw new IllegalArgumentException("Autor não pode ser vazio");
        }
    }
    
    public int getAnoPublicacao() {
        return anoPublicacao;
    }
    
    public void setAnoPublicacao(int anoPublicacao) {
        if (anoPublicacao > 0 && anoPublicacao <= 2026) {
            this.anoPublicacao = anoPublicacao;
        } else {
            throw new IllegalArgumentException("Ano de publicação inválido");
        }
    }
    
    public boolean isDisponivel() {
        return disponivel;
    }
    
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    
    /**
     * Método para emprestar o livro
     */
    public boolean emprestar() {
        if (disponivel) {
            disponivel = false;
            return true;
        }
        return false;
    }
    
    /**
     * Método para devolver o livro
     */
    public void devolver() {
        disponivel = true;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%d) - %s", 
            codigo, 
            titulo, 
            autor, 
            anoPublicacao,
            disponivel ? "DISPONÍVEL" : "EMPRESTADO");
    }
}
