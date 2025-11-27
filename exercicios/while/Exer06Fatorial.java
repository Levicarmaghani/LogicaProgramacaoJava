/*Desenvolva um program que leia o primeiro termo
* A razão de uma Pa
* No final, mostre os 10 primeiros termos dessa progressão
* */
import java.util.Scanner;


public class Exer06Fatorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int c = 0;

        System.out.println("Primeiro termo: ");
        int termo = input.nextInt( );

        System.out.println("Razão: ");
        int razao = input.nextInt( );

        while (c < 10) {
            termo += razao;
            c++;
            System.out.println(c + "° Termo " + termo);
        }
    }
}

