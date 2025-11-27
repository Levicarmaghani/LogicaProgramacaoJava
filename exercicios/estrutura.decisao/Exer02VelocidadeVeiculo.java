// Escreva um programa que leia a velocidade de um carro
// Se ele ultrapassar 80 km por hora, escreva uma mensagem que ele foi multado
// A multa vai custar R$ 7,00 acima do limite
package exercicios.estrutura.controle.repeticao;

import java.util.Scanner;

public class Exer02VelocidadeVeiculo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual era a velocidade do veículo " );
        float velocidade = scanner.nextFloat();

        float multa = (velocidade - 80) * 7;

        if (velocidade > 80){
            System.out.println("Multado em R$ " + multa + " ultrapassou o limite da pista de 80 Km\nSua velocidade é de " + velocidade + "Km" );
        } else if (velocidade < 75) {
            System.out.println("Cuidado dirija com segurança" );
        }else{
            System.out.println("Cuidado com o maximo de velocidade permitida " );
        }


    }
}
