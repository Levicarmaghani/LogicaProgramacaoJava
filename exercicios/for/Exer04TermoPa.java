/* Desenvolva um programa que leia o primeiro termo
* A razão de uma PA
* No final, mostre os 10 primeiros termos dessa progressão*/

import java.util.Scanner;

public class Exer04TermoPa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String linha = "-=".repeat(50);

        System.out.println(linha );
        System.out.println("Digite Razão de uma PA e veja seus 10 primeiros termos" );
        System.out.println(linha);

        System.out.println("Termo: " );
        int primeiroTermo = scanner.nextInt();

        System.out.println("Razão: " );
        int razao = scanner.nextInt( );



       for (int c = 0; c < 10; c++){
           int termo = primeiroTermo + c * razao;
           System.out.println(termo);
       }

    }
}


