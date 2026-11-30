// Exercício 7 – Contador de vendas
// Laço: for -> soma o valor de cada venda, uma por volta (sem multiplicação)
public class Exercicio07 {
    public static void main(String[] args) {
        int quantidadeVendas = 8;
        double valorVenda = 50;
        double faturamento = 0;

        for (int i = 1; i <= quantidadeVendas; i++) {
            faturamento += valorVenda; // cada volta = uma venda registrada
        }

        System.out.println("Quantidade de vendas: " + quantidadeVendas);
        System.out.println("Faturamento total: R$ " + faturamento);
    }
}
