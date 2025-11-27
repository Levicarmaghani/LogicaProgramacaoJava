// Faça um programa que mostre a tabuada de varios números
// Um de cada vez para varios valores digitados pelo usuários
// O programa será interrompido quando o número solicitado for negativo

import java.util.Scanner;

public class Exer09Tabuada {
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);

        while (true){
            System.out.println("Digite um número para ver sua tabuada: ou (0) para sair " );
            int num = input.nextInt();

            if (num == 0){
                break;
            }

            for (int c = 1; c < 11; c++){
                int resultado = num * c;
                System.out.println(num + " X " + c + " = " + resultado );

            }
        }
    }
}
