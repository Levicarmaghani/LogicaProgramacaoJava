package exercicios.estrutura.controle.repeticao;




// Escreva um programa que leia um número inteiro
// Peça ao usuário para escolher qual será a base de convensão

// - 1 Binário
// - 2 Octal
// - 3 Hexadecimal
import java.util.Scanner;

public class Exer04ConversaoDeNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = scanner.nextInt( );

        System.out.println("""
                Qual opção abaixo voce deseja converte o número
                ---------------------------------
                [1] Converter para BINÁRIO
                [2] Converte para OCTAL
                [3] Conveter para HEXADECIMAL
                ----------------------------------
                """);
        System.out.println("Opcao: ");
        int opcao = scanner.nextInt( );

        // Integer - È a classe que tem métados úteis para trabalhar com números inteiros (int)
        // toHexString - È o métado que converte um número inteiro para sua representação

        if (opcao == 1) {
            String binario = Integer.toBinaryString(numero);
            System.out.println("Número: " + numero + " convertido em BINÁRIO: " + binario);
        } else if (opcao == 2) {
            String octal = Integer.toOctalString(numero);
            System.out.println("Número: " + numero + " convertido em OCTAL: " + octal);
        } else if (opcao == 3) {
            String hexadecimal = Integer.toHexString(numero);
            System.out.println("Número: " + numero + " comvertido em HEXADECIMAL: " + hexadecimal);
        }
    }
}