///*Crie um programa que leia o nome e preço de varios produtos
//# O programa devera perguntar se o usúario vai continuar e no final mostre
//# A) Qual é total gasto na compras
//# B) Quantos produtos custam mais de 1.000 mil reais
//# C) Qual é o nome dos produto mais barato
//*/

import java.util.Scanner;

public class Exer05Cadastro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String produto;
        float valor;
        float totalGasto = 0;
        int maiorMil = 0;
        float menorValor = Float.MAX_VALUE;
        String barato = "";
        char continuar;

        do {
            System.out.print("Produto: ");
            produto = input.nextLine();

            System.out.print("Valor: ");
            valor = input.nextFloat();
            input.nextLine(); // limpa o buffer do Enter

            totalGasto += valor;

            if (valor > 1000) {
                maiorMil += 1;
            }

            // Verifica o produto mais barato
            if (valor < menorValor) {
                menorValor = valor;
                barato = produto;
            }

            // Pergunta se o usuário quer continuar
            do {
                System.out.print("Deseja continuar? (S/N): ");
                continuar = input.nextLine().toUpperCase().charAt(0);
            } while (continuar != 'S' && continuar != 'N');

        } while (continuar == 'S');

        System.out.println("\nResumo da compra:");
        System.out.println("Gasto total: R$ " + totalGasto);
        System.out.println("Produtos acima de R$1000: " + maiorMil);
        System.out.println("Produto mais barato: " + barato);
    }
}
