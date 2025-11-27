import java.util.Scanner;

/*
- Elabore um programa que calcule o valor a ser pago por um produto
- Considerando seu preço normal e condições de pagamentos
- 1 A vista dinheiro cheque: 10 % de desconto
- 2 A vista no cartão: 5% de desconto
- 3 Em até 20 X no cartão preço normal
- 4 30 X ou mais no cartão 20% de juros
*/
public class Exer07Porcentagem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor do Produto R$ ");
        float produto = scanner.nextFloat( );
        double valorDesconto;
        double valorJuros;

        String menu = """
                FORMA DE PAGAMENTO
                - [1] À vista dinheiro/cheque: 10 % de desconto
                - [2] À vista no cartão: 5% de desconto
                - [3] Em até 20 X no cartão: preço normal
                - [4] 30 X ou mais no cartão: 20% de juros
                
                """;
        System.out.println(menu);
        int opcao = scanner.nextInt( );

        if (opcao == 1) {
            valorDesconto = produto - ((produto * 10) / 100);
            System.out.println("Valor do Produto: R$ " + produto);
            System.out.println(("Com 10% de desconto: R$ " + valorDesconto));
        } else if (opcao == 2) {
            valorDesconto = produto - ((produto * 5) / 100);
            System.out.println("Valor do Produto: R$ " + produto);
            System.out.println(("Com 5% de desconto R$ " + valorDesconto));
        } else if (opcao == 3) {
            System.out.println("Em até 20x no cartão: R$ " + produto);
        } else if (opcao == 4) {
            valorJuros = produto + ((produto * 20) / 100);
            System.out.println("Valor do Produto: R$ " + produto);
            System.out.println("Com 20% de juros (30X ou mais): " + valorJuros);
        } else {
            System.out.println("Opção inválida. Tente novamente.");
        }
    }
}
