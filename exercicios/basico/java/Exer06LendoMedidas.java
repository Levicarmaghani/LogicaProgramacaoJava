package exercicios.basico.java;//Escreva um programa que leia um valor em metros
// Exiba convertido em centimetro e melimitros
import java.util.Scanner;

public class Exer06LendoMedidas {
    public static void main (String[] args){
        Scanner objeto01 = new Scanner(System.in);

        System.out.println( "Digite uma medida: " );
        float medida = objeto01.nextInt();

        float centimetros = medida * 100;
        float milimetros  = medida * 1000;

        System.out.println("Sua medida " + medida + "equivale " + centimetros + "cm, milimetros são " + milimetros);
    }
}
