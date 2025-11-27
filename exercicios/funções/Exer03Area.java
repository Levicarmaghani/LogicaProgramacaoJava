/* Faça um programa que tenha uma função chamada área
* Ela vai receber as dimensões de um terreno retangular
* Largura e comprimento*/


import java.util.Scanner;

public class Exer03Area {
    public static void texto(String txt){
        int comprimento = 60;
        int texto = txt.length();
        int caractere = (comprimento - texto) / 2;

        for (int i = 0; i < 30; i++){
            System.out.print("-=" );
        }
        System.out.println( );
        for (int i =  0; i < caractere; i++ ){
            System.out.print(" " );
        }
        System.out.println(txt );

        for (int i = 0; i < 30; i++){
            System.out.print("-=" );
        }
        System.out.println( );
    }





    public static void area(double largura, double comprimento){
        double area = largura * comprimento;
        double perimetro = 2 * (comprimento + largura);
        texto("Tamanho do terreno");
        System.out.println("Largura do terrno: " + largura + " cm " );
        System.out.println("Comprimento: " + comprimento + " cm" );
        System.out.println("Perímetro: " + perimetro + " cm" );
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Comprimento: " );
        double comprimento = input.nextDouble();

        System.out.println("Largura: " );
        double largura = input.nextDouble();

        area(largura, comprimento);
    }
}
