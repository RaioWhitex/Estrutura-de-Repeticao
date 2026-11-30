// Desafio extra – Exercício 9 (tentativas de login) com for e com while
public class Desafio09 {
    public static void main(String[] args) {

        // Versão 1: for
        System.out.println("--- Versão for ---");
        for (int tentativas = 0; tentativas < 3; tentativas++) {
            System.out.println("Tentando fazer login...");
        }
        System.out.println("Número máximo de tentativas atingido");

        // Versão 2: while
        System.out.println("\n--- Versão while ---");
        int tentativas = 0;
        while (tentativas < 3) {
            System.out.println("Tentando fazer login...");
            tentativas++;
        }
        System.out.println("Número máximo de tentativas atingido");
    }
}

/*
 * COMPARAÇÃO – mais simples: while
 * O for ficou mais curto, mas o while é mais fácil de entender aqui porque se lê
 * igual ao enunciado: "enquanto tentativas < 3". Além disso, num login de verdade
 * o laço também pararia quando a senha estivesse certa, ou seja, depende de uma
 * condição e não só de uma contagem, e é para isso que o while existe.
 */
