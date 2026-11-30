# Laços de Repetição em Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

Lista de exercícios resolvidos para praticar as três estruturas de repetição do Java: `for`, `while` e `do while`. São 10 exercícios e um desafio extra, no qual três deles foram resolvidos com dois laços diferentes para comparar qual versão fica mais simples de entender.

## Conceitos praticados

- Estruturas de repetição `for`, `while` e `do while`
- Contadores (`i++`, `i--`) e acumuladores (`soma += i`)
- Operador de resto `%` para identificar números pares e ímpares
- Leitura de dados do teclado com `Scanner`
- Condição de parada e prevenção de laço infinito

## Estrutura do projeto

```
exercicios-lacos-java/
├── Exercicio01.java ... Exercicio10.java   # os 10 exercícios da lista
├── Desafio04.java                         # Soma de 1 até 100: for × while
├── Desafio09.java                         # Tentativas de login: for × while
├── Desafio10.java                         # Menu: do while × while
└── README.md
```

Cada arquivo tem seu próprio método `main` e pode ser executado separadamente.

## Exercícios

| Nº | Exercício | Laço usado | O que o programa faz |
|----|-----------|------------|----------------------|
| 01 | Contagem de 1 até 10 | `for` | Imprime os números de 1 a 10 |
| 02 | Contagem regressiva | `for` (decrementando) | Conta de 10 até 0 e exibe "Fim da contagem" |
| 03 | Tabuada | `for` | Mostra a tabuada de `numero` de 1 a 10 |
| 04 | Soma de 1 até 100 | `for` + acumulador | Soma os números de 1 a 100 (resultado: 5050) |
| 05 | Números pares | `for` + `%` | Imprime os pares de 1 a 50 |
| 06 | Números ímpares | `for` + `%` | Imprime os ímpares de 1 a 50 |
| 07 | Contador de vendas | `for` + acumulador | Soma R$ 50,00 por venda (8 vendas = R$ 400.0) |
| 08 | Caixa registradora | `for` + acumulador | Soma R$ 20,00 por produto (5 produtos = R$ 100.0) |
| 09 | Tentativas de login | `while` | Tenta o login enquanto `tentativas < 3` e avisa quando atinge o limite |
| 10 | Menu | `do while` | Exibe o menu e lê a opção até o usuário escolher 3 (Sair) |

Nos exercícios 7 e 8, o total é calculado somando o valor a cada volta do laço, sem usar multiplicação, como pede o enunciado.

## Desafio extra: mesmo problema, laços diferentes

| Exercício | Versões | Mais simples | Por quê |
|-----------|---------|--------------|---------|
| 04 – Soma de 1 até 100 | `for` × `while` | `for` | Início, condição e incremento ficam em uma única linha. No `while` essas partes ficam espalhadas, e esquecer o `i++` gera um laço infinito. |
| 09 – Tentativas de login | `for` × `while` | `while` | Lê exatamente como o enunciado ("enquanto tentativas < 3") e se adapta a um login real, que pararia ao acertar a senha. |
| 10 – Menu | `do while` × `while` | `do while` | Executa antes de testar, então o menu aparece pelo menos uma vez. No `while` foi preciso iniciar `opcao = 0` só para conseguir entrar no laço. |

### Conclusão

| Laço | Quando usar |
|------|-------------|
| `for` | Quando se sabe quantas vezes o código vai repetir |
| `while` | Quando a repetição depende de uma condição |
| `do while` | Quando o bloco precisa executar pelo menos uma vez |

## Como executar

**Pré-requisito:** JDK 8 ou superior (testado com o JDK 21).

### Pela IDE (IntelliJ, NetBeans, Eclipse ou VS Code)

1. Abra a pasta do projeto na IDE ou copie os arquivos `.java` para a pasta `src` de um projeto Java.
2. Abra o exercício desejado e execute o método `main` (botão Run).

### Pelo terminal

```bash
cd exercicios-lacos-java
javac -encoding UTF-8 *.java
java Exercicio04
```

Troque `Exercicio04` pelo nome da classe que quiser executar.

## Exemplos de saída

```
$ java Exercicio04
A soma de 1 até 100 é: 5050
```

```
$ java Exercicio10
1 - Cadastrar usuário
2 - Listar usuários
3 - Sair
Escolha uma opção: 3

Sistema encerrado
```

## Autor

Desenvolvido por **Gustavo Steferson de Souza Rocha**, estudante de Análise e Desenvolvimento de Sistemas.
