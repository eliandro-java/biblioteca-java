package com.biblioteca;

import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import com.biblioteca.service.BibliotecaService;
import com.biblioteca.util.InputUtil;

/**
 * Classe principal do Sistema de Gerenciamento de Biblioteca.
 * Demonstra o uso de todas as classes criadas com encapsulamento.
 */
public class Main {
    private static BibliotecaService biblioteca = new BibliotecaService();
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  SISTEMA DE GERENCIAMENTO DE BIBLIOTECA  ");
        System.out.println("===========================================\n");
        
        boolean continuar = true;
        
        while (continuar) {
            exibirMenuPrincipal();
            int opcao = InputUtil.lerInteiro("\nEscolha uma opção: ", 0, 7);
            System.out.println();
            
            switch (opcao) {
                case 1:
                    listarTodosLivros();
                    break;
                case 2:
                    listarLivrosDisponiveis();
                    break;
                case 3:
                    cadastrarLivro();
                    break;
                case 4:
                    listarUsuarios();
                    break;
                case 5:
                    cadastrarUsuario();
                    break;
                case 6:
                    realizarEmprestimo();
                    break;
                case 7:
                    realizarDevolucao();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
            }
            
            if (continuar) {
                InputUtil.aguardarEnter();
            }
        }
        
        InputUtil.fechar();
    }
    
    /**
     * Exibe o menu principal
     */
    private static void exibirMenuPrincipal() {
        System.out.println("\n========== MENU PRINCIPAL ==========");
        System.out.println("1. Listar todos os livros");
        System.out.println("2. Listar livros disponíveis");
        System.out.println("3. Cadastrar novo livro");
        System.out.println("4. Listar usuários");
        System.out.println("5. Cadastrar novo usuário");
        System.out.println("6. Realizar empréstimo");
        System.out.println("7. Realizar devolução");
        System.out.println("0. Sair");
        System.out.println("====================================");
    }
    
    /**
     * Lista todos os livros do acervo
     */
    private static void listarTodosLivros() {
        System.out.println("========== ACERVO COMPLETO ==========");
        var livros = biblioteca.listarTodosLivros();
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            for (Livro livro : livros) {
                System.out.println(livro);
            }
        }
    }
    
    /**
     * Lista apenas livros disponíveis
     */
    private static void listarLivrosDisponiveis() {
        System.out.println("========== LIVROS DISPONÍVEIS ==========");
        var livros = biblioteca.listarLivrosDisponiveis();
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro disponível no momento.");
        } else {
            for (Livro livro : livros) {
                System.out.println(livro);
            }
        }
    }
    
    /**
     * Cadastra um novo livro
     */
    private static void cadastrarLivro() {
        System.out.println("========== CADASTRAR LIVRO ==========");
        
        String codigo = InputUtil.lerString("Código do livro: ");
        String titulo = InputUtil.lerString("Título: ");
        String autor = InputUtil.lerString("Autor: ");
        int ano = InputUtil.lerInteiro("Ano de publicação: ", 1000, 2026);
        
        try {
            Livro novoLivro = new Livro(codigo, titulo, autor, ano);
            
            if (biblioteca.adicionarLivro(novoLivro)) {
                System.out.println("\n✓ Livro cadastrado com sucesso!");
            } else {
                System.out.println("\n✗ Erro: Já existe um livro com este código.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Erro: " + e.getMessage());
        }
    }
    
    /**
     * Lista todos os usuários
     */
    private static void listarUsuarios() {
        System.out.println("========== USUÁRIOS CADASTRADOS ==========");
        var usuarios = biblioteca.listarTodosUsuarios();
        
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.println(usuario);
                
                // Mostrar livros emprestados
                var livrosEmprestados = usuario.getLivrosEmprestados();
                if (!livrosEmprestados.isEmpty()) {
                    System.out.println("  Livros emprestados:");
                    for (Livro livro : livrosEmprestados) {
                        System.out.println("    - " + livro.getTitulo());
                    }
                }
            }
        }
    }
    
    /**
     * Cadastra um novo usuário
     */
    private static void cadastrarUsuario() {
        System.out.println("========== CADASTRAR USUÁRIO ==========");
        
        String id = InputUtil.lerString("ID do usuário: ");
        String nome = InputUtil.lerString("Nome: ");
        String email = InputUtil.lerString("Email: ");
        
        try {
            Usuario novoUsuario = new Usuario(id, nome, email);
            
            if (biblioteca.adicionarUsuario(novoUsuario)) {
                System.out.println("\n✓ Usuário cadastrado com sucesso!");
            } else {
                System.out.println("\n✗ Erro: Já existe um usuário com este ID.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Erro: " + e.getMessage());
        }
    }
    
    /**
     * Realiza um empréstimo de livro
     */
    private static void realizarEmprestimo() {
        System.out.println("========== REALIZAR EMPRÉSTIMO ==========");
        
        String codigoLivro = InputUtil.lerString("Código do livro: ");
        String idUsuario = InputUtil.lerString("ID do usuário: ");
        
        String resultado = biblioteca.emprestarLivro(codigoLivro, idUsuario);
        System.out.println("\n" + resultado);
    }
    
    /**
     * Realiza uma devolução de livro
     */
    private static void realizarDevolucao() {
        System.out.println("========== REALIZAR DEVOLUÇÃO ==========");
        
        String codigoLivro = InputUtil.lerString("Código do livro: ");
        String idUsuario = InputUtil.lerString("ID do usuário: ");
        
        String resultado = biblioteca.devolverLivro(codigoLivro, idUsuario);
        System.out.println("\n" + resultado);
    }
}
