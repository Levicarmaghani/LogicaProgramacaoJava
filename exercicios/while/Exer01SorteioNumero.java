/*
Faça um programa que o computador pensa em número
Usuário vai adivinha o número que o computador jogou
Mostra no final quantos palpites foram necessário para vencer
* */

import java.util.Scanner;
import java.util.Random;

public class Exer01SorteioNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int palpite = 0;
        int usuario = -1;
        int computador = random.nextInt( 1,  11 );

        while (computador != usuario){
            System.out.println("Tente acerta o número que o computador gerou de 0 a 10 " );
            usuario = scanner.nextInt();

            palpite ++;
            if (usuario > computador){
                System.out.println("Tente um número menor. " );
            }
            else{
                System.out.println("Tente um número maior. " );
            }



        }
        System.out.println("Parabens voce acertou" );
        System.out.println("Computador " + computador + " Usuário " + usuario );
        System.out.println("Foram nescessario " + palpite + " para acerta" );
    }
}
