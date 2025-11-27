/*  Faça um programa que tenha uma lista chamada números
* Esse programa vamos ter 2 funções
* - sorteios e somaPar
* Primeira função vai sortear 5 números e coloca-los em uma lista
* Segunda função vai mostrar a soma de todos os valores pares sorteado pela
* função anterior*/

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Random;

public class Exer04ListaNumeros {

    // Cria uma lista de números
    static ArrayList<Integer> numeros = new ArrayList<>();

    // Métado
     public static void sorteios(){
        Random random = new Random(); //Cria um objeto random
        numeros.clear(); // Limpando a lista, quando chamamos o métado novamente


        for (int i = 0; i < 5; i++){
            int sorteio = random.nextInt( 50 );
            numeros.add(sorteio);
        }
         System.out.println("Item da lista " );
        for(int num : numeros) {
            System.out.print(num + " " );
        }
         System.out.println( );
     }

     public static void somaPar() {
         int soma = 0;

         System.out.println("Valores pares" );
         for (int num : numeros) {
             if (num % 2 == 0) {

                 System.out.print(num + " " );
                 soma += num;
             }
         }
         System.out.println( );
         System.out.println("Soma dos valores pares: " + soma);

     }

    public static void main(String[] args) {
        sorteios();
        somaPar();
    }
}
