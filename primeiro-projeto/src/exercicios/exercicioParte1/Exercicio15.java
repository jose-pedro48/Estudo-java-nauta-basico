package exercicios.exercicioParte1;

import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Qual a distancia percorrida? ");
        double distanciaPercorrida = input.nextDouble();
        System.out.println("Qual o tempo em horas gasto? ");
        double tempoEmHorasGasto = input.nextDouble();

        //Lógica de obter a velocidade média
        double velocidade = distanciaPercorrida / tempoEmHorasGasto;

        System.out.println("A velocidade média é: " + String.format("%.2f km/h ", velocidade));

        input.close();
    }
}
