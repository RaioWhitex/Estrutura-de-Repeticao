// Exercício 10 – Menu com do while
// Laço: do while -> o menu precisa aparecer pelo menos uma vez
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();
            System.out.println();
        } while (opcao != 3);

        System.out.println("Sistema encerrado");
        teclado.close();
    }
}
