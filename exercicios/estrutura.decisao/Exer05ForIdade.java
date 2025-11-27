/* Desenvolva um programa que leia o NOME e IDADE e SEXO de 4 pessoas
* No final do programa mostre a média do grupo
* Qual é idade do homem mais velho
* Quantas mulheres tem menos de 20 anos */

// Importação de bibliotecas
import java.util.ArrayList;
import java.util.Scanner;

//Classe
public class Exer05ForIdade {

    //Variáveis
    static int somaIdade = 0;
    static String homemVelho = " ";
    static int MulheresMenos20 = 0;
    static int idadeHomem = 0;

    //Métado
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Essa lista só adiciona string
        ArrayList<String> nomesMulheres = new ArrayList<>();


        // For para roda as 4 pessoas
        for (int p = 0; p < 5; p++ ) {

            // Pedindo entrada para o usuário
            System.out.println("Nome: ");
            String nome = scanner.nextLine( );

            System.out.println("idade: ");
            int idade = Integer.parseInt(scanner.nextLine( ));

            System.out.println("Sexo: ");
            String sexo = scanner.nextLine( );

            somaIdade = somaIdade + idade;


            // Verificando Condição
            if (sexo.equals("M") || sexo.equals("m")) {
               if (idade > idadeHomem){
                   idadeHomem = idade;
                   homemVelho = nome;

               }
            }
            if (sexo.equals("F") || sexo.equals("f") && idade <= 20){
                nomesMulheres.add(nome);
            }

        }
        // Mostrando na tela
        float mediaGrupo = somaIdade / 4;
        System.out.println("Média do grupo é de " + mediaGrupo );
        System.out.println("Nome do homem mais velho " + homemVelho + " a  Idade é de " + idadeHomem);
        System.out.println("Total de mulheres com menos de 20 anos no grupo " + nomesMulheres );

    }
}
