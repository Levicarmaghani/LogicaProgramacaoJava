package exercicios.basico.java;//Crie um programa que leia o nome completo de uma pessoa
// O nome com letras maiúsculas
// O nome com todas letra minúsculas
// Quantas letras ao todo sem considera o espaço
// Quantas letras tem o primeiro nome

import java.util.Scanner;

public class Exer03Letra {
    public static void main (String[] Args){
        Scanner objeto1 = new Scanner(System.in);

        System.out.print("Digite seu nome completo: ");
        String nome = objeto1.nextLine();

        //Transformando em maiúscula
        String maiuscula = nome.toUpperCase();
        System.out.println("Seu nome em Maiúscula: " + maiuscula );

        String minuscula = nome.toLowerCase();
        System.out.println("Seu nome em letra minúscula: " + minuscula);

        //Removendo espaço
        nome = nome.replace(" ", "");
        int soma = 0; // contador

        // Percorre cada caractere da String
        //inicialização = int i = 0, (começa com um contador)
        //condição = i < nome.length(), (enquanto a condição for verdadeira, o lop continua)
        //incremento = i++ (a cada volta, aumenta i em 1

        //“Para cada número inteiro i que começa em 0 e vai enquanto for menor que o tamanho
        // da string nome, pegue o caractere na posição i e adicione o valor dele à soma.”
        int tamanho = nome.length();
        for (int i = 0; i < tamanho; i++) {
            char c = nome.charAt(i);// pega o caractere na posição i
            soma += c;          }
        System.out.println("Seu nome tem " + soma + "Letras ");

        String[] partes = nome.split(" ");
        String primeiroNome = partes[0];

        int tamanhooo = primeiroNome.length();
        System.out.println("Primeiro nome: " + primeiroNome);

    }
}
