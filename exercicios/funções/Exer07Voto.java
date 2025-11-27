/* Faça um programa que tenha a função Voto
* Vai receber o ano de nascimento como parametro
* Retornando o valor litoral indicando se a pessoa tem o voto negado
* opcional ou obrigatório nas eleições*/


import java.time.LocalDate;
import java.util.Scanner;

public class Exer07Voto {
    // agora o método retorna String
    public static String voto(int anoNascimento) {
        int anoAtual = LocalDate.now().getYear();
        int idade = anoAtual - anoNascimento;



        if (idade < 16) {
            return idade + " anos - Voto negado.";
        } else if ((idade >= 16 && idade < 18) || idade > 65) {
            return idade + " anos - Voto opcional.";
        } else {
            return idade + " anos - Voto obrigatório.";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Ano Nascimento: " );
        int anoNascimento = input.nextInt();
        System.out.println(voto(anoNascimento) );
    }
       
}

