package exercicios.basico.java;

import java.util.Scanner;

// Desenvolva um programa para calcula a nota do aluno
public class Exer05NotaAluno {
    public static void main (String[] args){
        Scanner objeto01 = new Scanner(System.in);

        System.out.println("Nota01: ");
        int nota01 = objeto01.nextInt();

        System.out.println("Nota02: ");
        int nota02 = objeto01.nextInt();

        System.out.println("Nota03: ");
        int nota03 = objeto01.nextInt();

        System.out.println("Nota04: ");
        int nota04 = objeto01.nextInt();

        int soma = (nota01 + nota02 + nota03 + nota04) / 4;
        System.out.println("A média do aluno é de " + soma);
    }
}
