package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int numero1 = input.nextInt();
        System.out.println("Digite o segundo número: ");
        int numero2 = input.nextInt();
        System.out.println("Digite o terceiro número: ");
        int numero3 = input.nextInt();

        if (numero1 > numero2 && numero1 > numero3) {
            System.out.println("O primeiro número é o maior ");
        } else if (numero2 > numero1 && numero2 > numero3) {
            System.out.println("O segundo número é o maior ");
        } else if (numero3 > numero1 && numero3 > numero2) {
            System.out.println("O terceiro número é o maior ");
        } else {
            System.out.println("Não tem número maior ");
        }

        input.close();
    }
}
