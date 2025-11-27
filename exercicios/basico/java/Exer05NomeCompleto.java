package exercicios.basico.java;

import java.util.Scanner;


public class Exer05NomeCompleto {
    public static void main (String[] args){
        Scanner objeto01 = new Scanner(System.in);


        System.out.println("Digite seu nome interiro: ");
        String nome = objeto01.nextLine();
        String[] partes = nome.split(" ");

        String primeitoNome = partes[0];
        String segundoNome = partes[partes.length-1];


        System.out.println("Seu primeiro nome: " + primeitoNome +  "\nUltimo nome: " + segundoNome);


    }
}
