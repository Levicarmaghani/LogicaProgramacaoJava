package estrutura.controle.repeticao;

// Importa a classe de outro pacote

// Importa a classe Scanner para ler dados do teclado
import java.util.Scanner;

/*
 * Faça um programa que leia o comprimento do cateto oposto
 * e do cateto adjacente de um triângulo.
 * Calcule e mostre o resultado da hipotenusa.
 */

public class Exer01Hipotenuza {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler dados do teclado
        Scanner sc = new Scanner(System.in);

        // Solicita e lê o valor do cateto oposto
        System.out.print("Qual é o tamanho do seu cateto oposto: ");
        int cateto = sc.nextInt(); // Usando método do objeto Scanner

        // Solicita e lê o valor do cateto adjacente
        System.out.print("Qual é o tamanho do seu cateto adjacente: ");
        int adjacente = sc.nextInt();

        // Calcula a hipotenusa usando o Teorema de Pitágoras
        double hipotenusa = Math.sqrt(Math.pow(cateto, 2) + Math.pow(adjacente, 2));

        // Mostra o resultado da hipotenusa
        System.out.println("Hipotenusa: " + hipotenusa);

        /*
         * Explicação:
         * Math.pow(cateto, 2) → calcula cateto²
         * Math.pow(adjacente, 2) → calcula adjacente²
         * O + soma os dois resultados
         * Math.sqrt(...) → tira a raiz quadrada da soma, resultando na hipotenusa
         */

        // Se quiser, pode limpar o terminal usando a classe LimpaTerminal
        // LimpaTerminal.limpar();
    }
}
