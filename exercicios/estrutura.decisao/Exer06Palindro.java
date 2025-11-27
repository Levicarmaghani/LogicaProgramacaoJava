import java.util.Scanner;

/* Crie um programa que leia uma frase
Diga se ela é um palindro
Descosidere os Espaços
* */
import java.util.Scanner;

public class Exer06Palindro {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("-=-".repeat(20));
        System.out.println("\033[0;35;49mDigite uma frase e veja se ela é um palíndromo.\033[m");
        System.out.println("-=-".repeat(20));

        System.out.println("\033[0;34;49mDigite uma frase para verificar: \033[m");
        String frase = scanner.nextLine();

        // remove espaços e transforma em minúsculas
        String junto = frase.replace(" ", "").toLowerCase();

        // inverte a string
        // StringBuilder é uma classe em java que permiti manipular strings de forma mais eficiente
        // Reverse inverte a Frase
        String inverso = new StringBuilder(junto).reverse().toString();

        // Verificação se inverso for ingual a junto
        if (inverso.equals(junto)){
            System.out.println("Sua palavra ou frase é um palíndromo.");
        } else  {
            System.out.println("Sua palavra ou frase não é um palíndromo.");
        }
    }
}
