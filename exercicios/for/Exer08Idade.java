// Faça um programa que leia o ano de nascimento de 7 pessoas.
// No final mostre quantas pessoas ainda não atingiram a maioridade
// Quantas são de maiores

import java.time.LocalDate;
import java.util.Scanner;
import java.time.LocalDateTime;
public class Exer08Idade {
    public static void main(String[] args) {
        int anoNascimento;
        int anoAtual;
        int idade;
        int maior = 0;
        int menor = 0;
        Scanner scanner = new Scanner(System.in);

        for (int c = 0; c < 7; c++){
            System.out.println("Ano nascimento: " );
            anoNascimento = scanner.nextInt();
            scanner.nextLine();

            anoAtual = LocalDate.now().getYear( );
            idade = anoAtual - anoNascimento;

            if (idade < 18){
                menor ++;
                System.out.println("Idade: " + idade );
            }
            if (idade >= 18){
                maior ++;
                System.out.println("Idade: " + idade );
            }
        }
        System.out.println("total de pessoa menores que 18 anos: " + menor );
        System.out.println("Total de essoa maiores de 18 anos: " + maior );
    }
}
