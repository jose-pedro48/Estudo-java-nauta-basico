package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digit 3 valores: ");
        double valor1 = input.nextInt();
        double valor2 = input.nextInt();
        double valor3 = input.nextInt();

        if (valor1 + valor2 > valor3 && valor1 + valor3 > valor2 && valor2 + valor3 > valor1) {
            System.out.println("Forma triângulo ");
        } else {
            System.out.println("Não forma triângulo");
        }

        input.close();
    }
}
