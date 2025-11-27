// Crie um programa que leia vários números inteíros
// No final do programa mostre a média entre todos os valores
// Qual foi o maior número e qual foi o menor valor lido
// O Programa deve pergunta para o usuário se ele quer ou não continuar

import java.util.Scanner;

// Definindo minha classe
public class Exer08Valores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int contador = 0;
        int valor = 0;
        int media;
        int maior = 0;
        int menor = 0;

        while (true){
            System.out.println("Digite um número inteiro: ");
            int num = input.nextInt( );

            // Soma dos valores
            contador += 1;
            valor += num;
            media = valor  / contador;

            // Definindo o maior número e menor
            if (contador == 1){
                maior = num;
                menor = num;
            } else if (num > maior) {
                maior = num;
            } else if (num < menor) {
                menor = num;
            }

            // Opção se usuário deseja continuar
            System.out.println("Deseja continuar? (S/N)" );
            char continuar = Character.toUpperCase(input.next().charAt(0));

            while (continuar != 'S' && continuar != 'N'){
                System.out.println("ERRO! Somente S para sim e N para não" );
                System.out.println("Deseja continuar? (S/N)" );
                continuar = Character.toUpperCase(input.next().charAt(0));
            }
            if (continuar == 'N') {
                break;
            }
            else {
                continue;
            }
        }
        System.out.println("Média dos valores: " + media );
        System.out.println("Maior valor: " + maior );
        System.out.println("Menor valor: " + menor);
    }
}
