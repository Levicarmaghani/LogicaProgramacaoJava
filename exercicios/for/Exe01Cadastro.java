import java.util.Scanner;

/*
Crie um programa que leia a idade e sexo de várias pessoas
A cada cadastro realizado o programa deve ou não pergunta se o usuário deve continuar
No final mostre
a) Quantas pessoas tem mais de 18 anos
b) Quantos homens foram cadastrados
c) Quantas mulheres tem menos de 20 anos
*/

public class Exe01Cadastro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maior18 = 0;
        int homensCadastrados = 0;
        int mulheresMenos20 = 0;


        while (true){

            System.out.println("Idade: " );
            int idade = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Sexo (M/F:" );
            String sexo = scanner.nextLine().trim().toLowerCase();

            if (idade > 18){
                maior18 ++;
            }
            if (sexo.equals("m")){
                homensCadastrados ++;
            }
            if (idade <= 20 && sexo.equals("f")){
                mulheresMenos20 ++;
            }

            System.out.println("Deseja continuar (S)sim ou (N)não: " );
            //trim para remover espaço, tolowecase() para menuscúlo
            String continuar = scanner.nextLine( ).trim().toLowerCase();

            while (continuar.isEmpty() || !"sn".contains(continuar)){
                System.out.println("Deseja continuar (S)sim ou (N)não: " );
                continuar = scanner.nextLine( ).trim().toLowerCase();

            }
            if (continuar.equals("s")){
                continue;
            }
            else{
                break;
            }
        }
        System.out.println("Pessoas com mais de 18 anos: " + maior18 );
        System.out.println("Total de homens cadastrados: " + homensCadastrados );
        System.out.println("Mulheres com menos de 20 anos: " + mulheresMenos20 );

        scanner.close();
    }
}
