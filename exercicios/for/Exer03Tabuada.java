// Crie uma tabuada

import java.util.Scanner;

public class Exer03Tabuada {

    static int multiplicador (int a, int b){
        return a * b;
    }


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite um número para ver sua tabuada: " );
        int numero = scanner.nextInt( );

        int tabuada = 1;
        for (;tabuada < 10; tabuada ++){
            int resultado = multiplicador(numero, tabuada);
            System.out.println(numero + " X " + tabuada + " = " + resultado );
        }
        scanner.close();
    }
}

