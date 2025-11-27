/*
Escreve um programa que leia um número inteiro qualquer
Mostre na tela os primeiros elementos de uma sequência de fibonacci
* */

import java.util.Scanner;

public class Exer02SequenciaFibonnaci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t1 = 0;
        int t2 = 1;
        int c = 3;

        System.out.println("Escreva um número na tela pra ver a quantidade da sequencia de fibonacci: " );
        int usuario = scanner.nextInt();

        System.out.print(t1 + ", " + t2);

        while (c <= usuario) {
            int t3 = t2 + t1;
            System.out.print(", " + t3);
            t1 = t2;
            t2 = t3;
            c++;
        }
        System.out.println(" Fim");
    }
}
