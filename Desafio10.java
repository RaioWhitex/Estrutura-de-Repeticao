// Desafio extra – Exercício 10 (menu) com do while e com while
import java.util.Scanner;

public class Desafio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;

        // Versão 1: do while
        System.out.println("--- Versão do while ---");
        do {
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();
            System.out.println();
        } while (opcao != 3);
        System.out.println("Sistema encerrado");

        // Versão 2: while
        System.out.println("\n--- Versão while ---");
        opcao = 0; // precisa começar diferente de 3, senão o while nem entra
        while (opcao != 3) {
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();
            System.out.println();
        }
        System.out.println("Sistema encerrado");

        teclado.close();
    }
}

/*
 * COMPARAÇÃO – mais simples: do while
 * O menu sempre precisa aparecer pelo menos uma vez, e é exatamente isso que o
 * do while garante: executa primeiro, testa depois. No while foi preciso dar um
 * valor "falso" para a opcao (0) só para conseguir entrar no laço.
 */
