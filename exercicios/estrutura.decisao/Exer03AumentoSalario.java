// Faça um programa que peça o salário de um funcionário
// Calcule o valor do seu aumento
// Para salários superiores a R$ 1.250200 calcule o aumento de 10%
// Para inferiores ou iguais é de 15%

package exercicios.estrutura.controle.repeticao;

import java.util.Scanner;

public class Exer03AumentoSalario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Qual é seu salário R$ ");
        float salario = scanner.nextFloat( );

        if (salario >= 1.250){
            float aumento =  salario + (salario * 10) / 100;
            System.out.println("Salário atua R$: " + salario);
            System.out.println("Como o aumento de 10% passou a ser R$: " + aumento );
        } else if (salario < 1.250) {
            float aumento = salario + (salario * 15) / 100;
            System.out.println("Salário atual R$: " + salario );
            System.out.println("Com aumento de 15 % passou a ser R$: " + aumento);

        }


    }
}
