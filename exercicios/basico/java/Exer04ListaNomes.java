package exercicios.basico.java;// Professor quer sortear um dos seus quatro alunos
// Tarefa é apagar o quadro
// Faça um programa que ajude ele
// Leia o nome dos 4 alunos e faça um sorteio

// Professor quer sortear um dos seus quatro alunos
// Tarefa: apagar o quadro
// Programa que lê os 4 nomes e sorteia um aluno

import java.util.Scanner;  // Importa modo de entrada pelo teclado
import java.util.Random; // Random importa para dados aleatórios
import java.util.ArrayList;

public class Exer04ListaNomes {
    public static void main(String[] args){
        Scanner objeto01 = new Scanner(System.in); // Criando meu objeto que recebe e scanner
        Random random = new Random(); // Criando outro objeto que recebe dados aleatórios
        ArrayList<String> nomes = new ArrayList<>(); // Criando objeto que vai ser uma lista

        // Pedindo nomes pelo teclado


        System.out.println("Nome aluno 01: ");
        String nome01 = objeto01.nextLine();
        nomes.add(nome01);

        System.out.println("Nome aluno 02: ");
        String nome02 = objeto01.nextLine();
        nomes.add(nome02);

        System.out.println("Nome aluno 03: ");
        String nome03 = objeto01.nextLine();
        nomes.add(nome03);

        System.out.println("Nome aluno 04: ");
        String nome04 = objeto01.nextLine();
        nomes.add(nome04);

        // Sorteio
        // int indece para pegar números interiros
        // random.nexint retorna números inteiros
        // nomes é minha lista
        // size() retorna a quantidade de elementos de uma lista
        int indice = random.nextInt(nomes.size());
        String sorteado = nomes.get(indice);

        // Resultado
        System.out.println("Nome sorteado: " + sorteado);

        objeto01.close(); // sempre bom fechar o Scanner
    }
}
