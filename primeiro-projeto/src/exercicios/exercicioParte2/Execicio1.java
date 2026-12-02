package exercicios.exercicioParte2;


import java.util.Scanner;

public class Execicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println(" Primeiro número: ");
        int primeiro = input.nextInt();
        System.out.println("Segundo número: ");
        int segundo = input.nextInt();

        if (primeiro > segundo) {
            System.out.println("O primeiro número é maior: ");
        } else if (primeiro < segundo) {
            System.out.println("O segundo número e maior");
        } else {
            System.out.println("Os números são iguais");
        }

        input.close();
    }
}
