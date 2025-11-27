import java.util.Scanner;


/*
Faça um programa que leia a contagem regressiva
Para estouro de fogos de artificios
Indo de 10 até 0 com pausa de 1 segundo

* */
public class Exer07ContagemRegressiva {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int c = 10; c > 0; c--){
            System.out.println("borrrrrrrraaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" );
            System.out.println(c);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("Feliz ano novo.............." );
    }
}
