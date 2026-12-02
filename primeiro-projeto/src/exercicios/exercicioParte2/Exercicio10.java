package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a nota: ");
        double nota = input.nextDouble();

        if (nota >= 0 && nota < 5) {
            System.out.println("Recebeu D ");
        } else if (nota >= 5 && nota < 7) {
            System.out.println("Recebeu C ");
        } else if (nota >= 7 && nota < 9) {
            System.out.println("Recebeu B ");
        } else if (nota >= 9 && nota <= 10) {
            System.out.println("Recebeu A ");
        } else {
            System.out.println("Nota invalida, digite entre 0 a 10");
        }

        input.close();
    }
}
