package org.example;

import java.util.Scanner;

public class Tabuada {

    public static void main (String[] args){

        System.out.println("Digite um numero a ser gerado a tabuado");
        Scanner input = new Scanner(System.in);
        int numero = input.nextInt();

        for (int multiplicador = 1; multiplicador <=10; multiplicador++ ){
            int resultado = multiplicador * numero;

            System.out.println(numero +"x"+ multiplicador + "=" +  resultado  );
        }
    }

}
