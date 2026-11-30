// Exercício 5 – Números pares de 1 até 50
// Laço: for + if com o operador % (resto da divisão)
public class Exercicio05 {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) { // resto 0 na divisão por 2 = par
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // Alternativa sem if: for (int i = 2; i <= 50; i += 2)
    }
}
