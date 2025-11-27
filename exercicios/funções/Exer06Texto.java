/* Escreva um programa que tenha a função escreva
* Vai receber um parametro texto
* Mostra o texto tamanho e no centro*/

public class Exer06Texto {
    public static void texto(String txt){
        int comprimento  = 60;
        int texto = txt.length();
        int textoCentro = (comprimento - texto) / 2;

        //Linha superior
        for (int c = 0; c < 30; c++){
            System.out.print("-=" );
        }
        System.out.println( );

        //Texto centro
        for (int c = 0; c < textoCentro; c ++ ){
            System.out.print(" " );
        }
        System.out.print(txt );
        System.out.println( );

        //Linha inferior
        for (int c = 0; c < 30; c++ ){
            System.out.print("-=" );

        }
        System.out.println( );
    }

    public static void main(String[] args) {
        texto("Levi");
    }
}
