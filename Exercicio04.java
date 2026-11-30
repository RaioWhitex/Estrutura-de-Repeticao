// Exercício 4 – Somar números de 1 até 100
// Laço: for + variável acumuladora (soma)
public class Exercicio04 {
    public static void main(String[] args) {
        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i; // mesmo que: soma = soma + i;
        }

        System.out.println("A soma de 1 até 100 é: " + soma);
    }
}
