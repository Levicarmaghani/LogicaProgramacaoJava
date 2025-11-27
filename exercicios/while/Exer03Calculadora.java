// Crie um programa que leia os valores
// Mostre um menu
// O programa vai solicitar a operação solicidde e
/*Crie um programa que leia dois valores
* Mostra o menu
* O Programa devera realizar operação de calculadora com uma opção de saida
* */
import java.util.Scanner;

public class Exer03Calculadora {

    // Funções
    public static  int somar(int a, int b){
        int resultado = a + b;
         System.out.println(a + " + " + b + " = " + resultado );
         return resultado;
    }

    public static int multiplicar(int a, int b){
        int resultado = a * b;
        System.out.println(a + " . " + b + " = " + resultado );
        return resultado;
    }
    public static int dividir(int a, int b){
        int resultado = a / b;
        System.out.println(a + " dividido " + b + " = " + resultado );
        return resultado;
    }
    public static int subtrair(int a, int b){
        int resultado = a - b;
        System.out.println(a + " - " + b + " = " + resultado );
        return resultado;
    }
    // Gerando o programa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int opcao = 0;
        int n1, n2;

        System.out.println("Primeiro valor: " );
        n1 = scanner.nextInt();
        System.out.println("Segundo valor: " );
        n2 = scanner.nextInt();


        while (opcao != 6) {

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

            System.out.println("Digite sua opção: " );
            opcao = scanner.nextInt();

            if (opcao == 1){
                somar(n1,n2);
            }
            else if (opcao == 2){
                subtrair(n1, n2);
            }
            else if (opcao == 3) {
                multiplicar(n1,n2);
            }
            else if (opcao == 4) {
                if (n2 != 0){
                    dividir(n1, n2);
                }
                else {
                    System.out.println("Erro! não é possivel dividir por zero" );
                }
            }
            else if (opcao == 5) {
                System.out.println("Primeiro valor: " );
                n1 = scanner.nextInt();
                System.out.println("Segundo valor: " );
                n2 = scanner.nextInt();
            }
        }
    }
}

