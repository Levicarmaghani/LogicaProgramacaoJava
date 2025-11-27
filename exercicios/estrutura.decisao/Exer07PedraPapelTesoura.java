// Faça um programa de pedra papel tesoura


import java.util.Random;
import java.util.Scanner;

public class Exer07PedraPapelTesoura {
    public static void main(String[] args){

        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);


        //Strings[] significa que não é umA string unica, e sim um array de strings ou seja uma caixinha que
        // guarda varias strings
        String[] items = {"Pedra", "Papel", "Tesoura"};
        int computador = rand.nextInt(3);
        String sorteo = items[computador];



        System.out.println("[0] Pedra\n[01] Papel\n[02] Tesoura");
        System.out.println("Qual é sua opção." );
        int usuario = scanner.nextInt(3) ;

        if (usuario !=0 && usuario != 1 && usuario != 2){
            System.out.println("Digito invalido" );
        }
        else {

            System.out.println("JO\nKENNNN\nPOOOOOO");
            System.out.println("Voce jogou " + items[usuario]);
            System.out.println("Jogada da maquina " + items[computador]);

            if (computador == 0) {
                if (usuario == 0) {
                    System.out.println("Empate.");
                } else if (usuario == 1) {
                    System.out.println("Voce venceu.");
                } else {
                    System.out.println("Voce perdeu.");
                }
            } else if (computador == 1) {
                if (usuario == 0) {
                    System.out.println("Voce perdeu.");
                } else if (usuario == 1) {
                    System.out.println("Empate.");
                } else{
                    System.out.println("Voce ganhou.");
                }
            } else {
                if (usuario == 0) {
                    System.out.println("Voce venceu.");
                } else if (usuario == 1) {
                    System.out.println("Voce perdeu.");
                } else{
                    System.out.println("Empate.");
                }
            }
        }
    }
}
