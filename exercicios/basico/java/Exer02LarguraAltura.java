package exercicios.basico.java;// Faça um programa que leia a largura de uma parede e altura
// O programa vai calcula a area e a quantidade de tinta que vai usar
// cada litro de tinta pinta uma area de 2m




import java.util.Scanner;

public class Exer02LarguraAltura {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); //Objeto (sc) para ler do teclado

        System.out.print("Qual é a largura da parede: ");
        int largura = sc.nextInt();

        System.out.print("Qual é a altura da parede: ");
        int altura = sc.nextInt();

        double area = largura * altura;
         System.out.print("Área de " + area + " metro quadrado");

    }
}
