package exercicios.estrutura.controle.repeticao;

import java.util.Scanner;
import java.time.LocalDate;

// faça um programa que leia o ano de nascimento de um jovem
// Informe de acordo com sua idade o alistamento militar
// Se passou o tempo do usuário se alistar
// Mostra o tempo que falta ou que passou do prazo
public class Exer01AlistamentoMilitar {
    public static void main(String[] args) {
        //Local
        int anoAtual = LocalDate.now().getYear();
        Scanner scanner = new Scanner(System.in);

        System.out.println( "Ano Nascimento: " );
        int anoNascimento = scanner.nextInt();

        int idade = anoAtual- anoNascimento;
        
        if (idade < 17 ){
            System.out.println("Idade: " + idade + " Ainda não precisa se alistar");
        } else if (idade >= 18 && idade <= 21 ) {
            System.out.println("Idade: " + idade + "E stá na idade de se alistar" );
        } else {
            System.out.println(" Já passou da hora do alistamento militar " );
        }
    }   
    
}
