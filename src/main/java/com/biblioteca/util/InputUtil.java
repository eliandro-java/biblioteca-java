package com.biblioteca.util;

import java.util.Scanner;

/**
 * Classe utilitária para facilitar a entrada de dados do usuário.
 * Demonstra encapsulamento de funcionalidades auxiliares.
 */
public class InputUtil {
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Lê uma string do usuário
     */
    public static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
    
    /**
     * Lê um inteiro do usuário com validação
     */
    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido!");
            }
        }
    }
    
    /**
     * Lê um inteiro dentro de um intervalo
     */
    public static int lerInteiro(String mensagem, int min, int max) {
        while (true) {
            int valor = lerInteiro(mensagem);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Erro: Digite um número entre " + min + " e " + max + "!");
        }
    }
    
    /**
     * Aguarda o usuário pressionar Enter
     */
    public static void aguardarEnter() {
        System.out.print("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }
    
    /**
     * Fecha o scanner (chamar ao finalizar o programa)
     */
    public static void fechar() {
        scanner.close();
    }
}
