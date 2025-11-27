/* Faça um programa que tenha uma lista chamada números
* Também vamos adicionar duas funções
* Sorteios ()
* SomaPar
* Primeira função vai sortear 5 números, vamos coloca ele numa lista
* A segunda lista vai mostrar a soma entre todos os valores pares sorteados pela
* função anterior*/


import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Exer11ListaSorteioSomaPar {

    //Função ou métodos para sortear números aleatórios
    public static ArrayList<Integer> sorteios(){
        Random rand = new Random();
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 1; i < 5; i++){
            int num= rand.nextInt(20);
            numeros.add(num);
        }
        return numeros;

        }
    }

    public static void somar(List<Integer>sorteios){
        int soma = 0;
        for (int num: sorteios){
            soma += num;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> lista = Exer11ListaSorteioSomaPar.sorteios();
        ArrayList<Integer> somaLista = Exer11ListaSorteioSomaPar.somar();
        System.out.println("Números sorteados: " + lista );
        System.out.println("Soma dos Valores: " +  );
    }
}


