/* Leia o ano de nascimento de um atleta
*  Mostre a categoria conforme a idade
*  Até 9 anos, Mirim. 14 anos infantil. 19 anos junior
*  Até 20 anos. senior acima master*/

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;


public class Exer11Natacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner((System.in));

        System.out.println("Ano nascimento: " );
        int anoNascimento = scanner.nextInt();
        int atual = LocalDate.now().getYear();
        int idade = atual - anoNascimento;


        if (idade <= 9){
            System.out.println("Idade: " + idade + " Anos categoria Mirin.");
        } else if (idade <= 14) {
            System.out.println("Idade: " + idade + " Anos categoria infantil." );
        } else if (idade <= 19 ) {
            System.out.println("Idade: " + idade + " Anos categoria junior." );
        } else if (idade == 20) {
            System.out.println("Idade: " + idade + " Anos categoria senior."  );
        }else{
            System.out.println("Idade: " + idade + " Anos categoria master." );

        }
    }
}
