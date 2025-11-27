// Java todo métado deve estar dentro de uma classe
// voce precisa definir o tipo de retorno(ex:void se não retorna nada)

public class Exer01Titulo{
    public static void titulo(String txt){
        int tamanho = 60; // Definindo o tamanho de caractere
        int textCentro = txt.length(); // Passando o parametro e fazendo as contas do caractere
        int espaco = (tamanho - textCentro) / 2; // pega quantos caracteres que está em (tamanho) faz menos o
        // tanto de caractere tem o texto e dividi por 2

        //Linha superior
        for (int i = 0; i < 30; i++){
            System.out.print("-=" );
        }
        System.out.println( );

        // Texto centralizado
        for (int i = 0; i < espaco; i ++){
            System.out.print(" " );
        }
        System.out.println(txt);

        //Linha inferior
        for (int i = 0; i < 30; i++) {
            System.out.print("-=");
        }
        System.out.println( );
    }

    public static void main(String[] args) {
        titulo("Java");
    }
}
