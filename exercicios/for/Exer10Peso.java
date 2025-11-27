import java.util.Scanner;

/*
Faça um exercício que leia o peso de 5 pessoa
Mostre no final qual foi o peso maior e menor
 */
public class Exer10Peso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maiorPeso = 0;
        int menorPeso = 0;

        for (int c = 1; c <= 5; c++){

            System.out.println("Peso KG " + c + ": ");
            int peso = scanner.nextInt( );

            if (c == 1){
                maiorPeso = peso;
                menorPeso = peso;
            }
            else {
                if (peso > maiorPeso) {
                    maiorPeso = peso;
                }
                if (peso < menorPeso) {
                    menorPeso = peso;
                }
            }
        }
        System.out.println("Maior peso: " + maiorPeso );
        System.out.println("Menor peso: " + menorPeso);

    }
}
