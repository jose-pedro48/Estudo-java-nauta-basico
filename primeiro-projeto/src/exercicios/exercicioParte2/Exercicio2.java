package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o número: ");
        int numero = input.nextInt();


        if (numero % 2 == 0) {
            System.out.println("O número é par ");
        } else {
            System.out.println("O número é impar ");
        }

        input.close();

    }
}
