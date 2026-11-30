// Exercício 6 – Números ímpares de 1 até 50
// Laço: for + if com o operador % (resto da divisão)
public class Exercicio06 {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            if (i % 2 != 0) { // resto diferente de 0 = ímpar
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // Alternativa sem if: for (int i = 1; i <= 50; i += 2)
    }
}
