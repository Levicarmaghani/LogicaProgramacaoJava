import java.util.Scanner;

/*
Faça um programa que leia um número
Ele vai efetuar a tabuada
* */
public class Exer11Tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número para ver sua tabuada: " );
        int tabuada = scanner.nextInt();

        for (int c = 1; c <= 10; c++){
            int resultado = tabuada * c;
            System.out.println(tabuada + " X " + c + " = " + resultado  );
        }
    }
}
