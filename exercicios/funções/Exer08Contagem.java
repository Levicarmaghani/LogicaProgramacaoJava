/*Faça um programa que tenha uma função
* Função vai se chamar contador
* Receba três parâmetros
* Início, Passo, Fim realiza a contagem
* O programa tem que realizar três contagem atraves da função criada */

import java.util.Scanner;

import static java.lang.Thread.sleep;

public class Exer08Contagem {
    public static void contador(int inicio, int passo, int fim){
        int contador;

        // Se o passo for menor que \erp
        if (passo < 0){
            passo *= - 1;
        }

        // Se passo for igual a 0
        if (passo == 0){
            passo = 1;
        }
        System.out.println("Contagem" );

        // se o inicio for menor que o fim conta de forma crescente
        if (inicio < fim){  // ex; se o inicio for 10 e o fim 20
           for (int i = inicio; i <= fim; i += passo){
               System.out.print(i + " " );

               //Tratamento de exceção de erro
                try{
                    Thread.sleep(500); // 0,5 segundo
                }
                catch (InterruptedException e){
                    e.printStackTrace(); // Imprime o caminho do erro("Rastro de exceção, mostra
                    // em qual linha e em qual exceção aconteceu
                    // é util para debug, conseguimos indentifica o erro
                }
           }
            System.out.println( );
        }
        // Decrescente
        else {
            for (int i = inicio; i >= fim; i -= passo){
                System.out.print(i + " " );
                try {
                    Thread.sleep(500);
                }
                catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
        System.out.println( );
        }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Começo: " );
        int inicio = input.nextInt();

        System.out.println("Passo: " );
        int passo = input.nextInt( );

        System.out.println("Fim: " );
        int fim = input.nextInt();

        contador(inicio, passo, fim);

        input.close();

    }
}
