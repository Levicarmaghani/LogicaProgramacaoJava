 /*
 Desenvolva um programa que leia o Nome, Idade e Sexo de 4 pessoas
 No final do programa mostre a media de idade grupo
 Qual é idade do homen mais velho# Quanta mulheres tem menos de 20 anos
 */

 import java.util.ArrayList;
 import java.util.Scanner;

 public class Exer06Cadastro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idadeHomemVelho = 0;
        String nomeHomemVelho = " ";

        int mulheresMenos20 = 0;
        ArrayList<String> nomesMulheres = new ArrayList<>();
        int somaIdade = 0;

        for (int c = 0; c < 4; c++){
            System.out.println("Nome: " );
            String nome = scanner.nextLine();

            System.out.println("Idade: " );
            int idade = scanner.nextInt( );
            scanner.nextLine();
            somaIdade += idade;

            System.out.println("Sexo: " );
            String sexo = scanner.nextLine().toUpperCase();


            if (c == 1){
                if (sexo.equals("M")){
                    idadeHomemVelho = idade;
                    nomeHomemVelho = nome;

                }
            }
            if (sexo.equals("M")){
                if (idade > idadeHomemVelho){
                    idadeHomemVelho = idade;
                    nomeHomemVelho = nome;
                }
            }

            if (sexo.equals("F")){
                if (idade < 20) {
                    mulheresMenos20++;
                    nomesMulheres.add(nome);
                }
            }
        }
        double mediaGrupo = (double) somaIdade / 4;
        System.out.println("Média do grupo: " + mediaGrupo );
        System.out.println("Homen mais velho do grupo: " + idadeHomemVelho );
        System.out.println(nomeHomemVelho );
        System.out.println("Mulheres com menos de 20 anos: " + mulheresMenos20 );
        for (String nome : nomesMulheres){
            System.out.println(nome );
        }
    }
}
