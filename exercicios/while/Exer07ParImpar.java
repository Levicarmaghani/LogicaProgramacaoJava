// Faça um programa que leia um número
// Ele vai dizer se par ou impar

import java.util.Scanner;

public class Exer07ParImpar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: " );
        int n = input.nextInt();

        while (n != 0){
            if (n %2 == 0){
                System.out.println("Número é par: " + n );
                break;
            }
            else{
                System.out.println("Número impar: " + n );
                break;
            }
        }
    }
}
