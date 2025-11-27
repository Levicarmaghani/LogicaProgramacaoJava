import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

/*Crie um programa que leia dois valores
 * Mostra o menu
 * O Programa devera realizar operação de calculadora com uma opção de saida
 * */
public class Exer04CaculadoraCas{

    //Função
    public static double somar(double a, double b){
        double r = a + b;
        System.out.println(a + " + " + b + " = " + r );
        return r;
    }
    public static double subtrair(double a, double b){
        double r = a - b;
        System.out.println(a + " - " + b + " = " + r );
        return r;
    }
    public static double dividir(double a, double b) {
        if (b != 0) {
            double r = a / b;
            System.out.println(a + " dividido " + b + " = " + r);
            return r;
        } else {
            System.out.println("Erro, não é possivel dividir por zero");
            return 0; // ou outro valor que faça sentido para você
        }
    }


    public static double multiplicar (double a, double b) {
        double r = a * b;
        System.out.println(a + " . " + b + " = " + r);
        return r;
    }

    //Metados
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;
        int v1, v2;

        System.out.println("Calculadora básica" );

        System.out.println("Valor 1:  " );
        v1 = scanner.nextInt();
        System.out.println("valor 2: " );
        v2 = scanner.nextInt();

        while (opcao != 6){
            String menu =
                    "Calculadora Básica\n" +
                            "VEJA AS OPÇÕES\n" +
                            " 1 - Somar\n" +
                            " 2 - Subtrair\n" +
                            " 3 - Multiplicar\n" +
                            " 4 - Dividir\n" +
                            " 5 - Novos valores\n" +
                            " 6 - Sair";

            System.out.println(menu);

            System.out.println("Digita sua opção: " );
            opcao = scanner.nextInt();

            switch (opcao){
                case 1 -> somar(v1, v2);
                case 2 -> subtrair(v1, v2);
                case 3 -> multiplicar(v1, v2);
                case 4 -> dividir(v1, v2);
                case 5 -> {
                    System.out.println("Valor 1:  " );
                    v1 = scanner.nextInt();
                    System.out.println("valor 2: " );
                    v2 = scanner.nextInt();
                }
                case 6 -> System.out.println("Encerrando o programa" );
                default -> System.out.println("Opção invalida tente novamente" );


            }
        }
    }
}
