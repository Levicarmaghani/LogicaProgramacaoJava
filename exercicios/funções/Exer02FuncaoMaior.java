/*Faça um programa que tenha uma função chamada maior
* Receba vários parametros com valores inteiros
*  O programa tem que analisar todos os valores e dizer qual deles é o maior*/

import java.util.Scanner;

public class Exer02FuncaoMaior {
    public static void maior(int num){
        int maior = 0;
        Scanner input = new Scanner(System.in);
        int c = 0;

        while (true) {
            System.out.println("Digite um número inteiro: ou 0 Para sair ");
            int n = input.nextInt( );
            if (n == 0) {
                break;
            }

            c++;
            if (n == 0){
                maior = n;
            } else if (n > maior) {
                maior = n;
            }
        }
        System.out.println("Número maior foi o " + maior);
    }

    public static void main(String[] args) {
        maior(0);

    }
}
