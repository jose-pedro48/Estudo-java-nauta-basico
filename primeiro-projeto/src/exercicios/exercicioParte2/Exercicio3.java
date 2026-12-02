package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int numero = input.nextInt();

        if (numero > 0) {
            System.out.println("O número é positivo ");
        } else if (numero < 0) {
            System.out.println("O número é negativo ");
        } else {
            System.out.println("O número igual a zero ");
        }

    }
}
