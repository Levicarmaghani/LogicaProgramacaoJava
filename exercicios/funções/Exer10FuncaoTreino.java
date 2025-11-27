/*Faça um programa que tenha uma função chamada maior e txt
* Função parâmetros vai receber vários parâmetros inteiros
* O programa vai analisar todos os valores e mostrar qual é o maior
* */

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;


// Classe que faz o cáculo do maior número
import java.util.ArrayList;
import java.util.Scanner;

// Classe que faz o cálculo do maior número
class MaiorNumero {
    private Scanner input = new Scanner(System.in);
    private ArrayList<Integer> listaNumeros = new ArrayList<>();

    // Método que executa toda a lógica
    public void executar() {
        int num;

        System.out.println("Digite números inteiros e veja qual é o maior (0 para sair):");

        while (true) {
            num = input.nextInt();

            if (num == 0) {
                System.out.println("Saindo do sistema.");
                break;
            }

            listaNumeros.add(num);
        }

        if (listaNumeros.isEmpty()) {
            System.out.println("Nenhum número foi digitado.");
        } else {
            System.out.println("Sua lista de números:");
            for (int item : listaNumeros) {
                System.out.print(item + " - ");
            }
            System.out.println();

            int maior = listaNumeros.get(0); // pega a primeira posição
            for (int item : listaNumeros) {
                if (item > maior) {
                    maior = item;
                }
            }

            System.out.println("O maior número é: " + maior);
        }
    }
}

// Classe principal para rodar o programa
public class Exer10FuncaoTreino {
    public static void main(String[] args) {
        MaiorNumero m = new MaiorNumero();
        m.executar();
    }
}


