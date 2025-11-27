// Faça um programa que leia o sexo de uma pessoa
// Mais só aceita os valores M ou F caso esteja errado peça de novo

import java.util.Scanner;

public class Exer02Sexo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner((System.in));
        char sexo; // representa um uníco caractere

        System.out.println("Qual é seu sexo M/F: ");
        sexo = scanner.nextLine( ).charAt(0); //Para pega o caractere da primeira string
        sexo = Character.toUpperCase(sexo); //Transforma letra minúscula em maiscúscula


        while (sexo != 'M' && sexo != 'F') {
            System.out.println("Sexo invalido " + sexo);
            System.out.println("Apenas F para feminino ou M para masculino");

            System.out.println("Qual é seu sexo M/F: ");
            sexo = scanner.nextLine( ).charAt(0);
            sexo = Character.toUpperCase(sexo);


        }
        if (sexo == 'F'){
            System.out.println("Sexo feminino " + sexo);
        }
        if (sexo == 'M'){
            System.out.println("Sexo masculino " + sexo );
        }
    }
}
