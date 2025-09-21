package org.example;
import java.util.Scanner;

public class VerificadorDeTriangulos {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double ladoA, ladoB, ladoC;

        System.out.println("Verificador de Triângulo");

        System.out.print("Digite o comprimento do lado A");
        ladoA = input.nextDouble();

        System.out.print("Digite o comprimento do lado B");
        ladoB = input.nextDouble();

        System.out.print("Digite o comprimento do lado C");
        ladoC= input.nextDouble();

        if ((ladoA + ladoB > ladoC) && (ladoA + ladoC > ladoC) && (ladoB +ladoC > ladoA)) {

            System.out.println("Os comprimentos informados estão validos");

            if (ladoA == ladoB && ladoB == ladoC) {
                System.out.println("O triângulo é Equilátero.");
            } else if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC){
                System.out.println("O triângulo é Isósceles");
            } else {
                System.out.println("O triângulo é Escaleno");
            }
        } else {
            System.out.println("Os comprimentos informados estão invalidos!");
        }
        input.close();
    }
}
