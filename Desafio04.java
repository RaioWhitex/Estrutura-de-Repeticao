// Desafio extra – Exercício 4 (soma de 1 até 100) com for e com while
public class Desafio04 {
    public static void main(String[] args) {

        // Versão 1: for
        int somaFor = 0;
        for (int i = 1; i <= 100; i++) { // início; condição; passo -> tudo na mesma linha
            somaFor += i;
        }
        System.out.println("[for]   A soma de 1 até 100 é: " + somaFor);

        // Versão 2: while
        int somaWhile = 0;
        int i = 1;                  // 1. início (fora do laço)
        while (i <= 100) {          // 2. condição
            somaWhile += i;
            i++;                    // 3. passo (se esquecer, o laço nunca termina)
        }
        System.out.println("[while] A soma de 1 até 100 é: " + somaWhile);
    }
}

/*
 * COMPARAÇÃO – mais simples: for
 * No for, início, condição e passo ficam juntos numa linha só, então dá para
 * entender o laço inteiro de uma vez. No while essas três partes ficam
 * espalhadas pelo código, e esquecer o i++ trava o programa num laço infinito.
 */
