package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a primeiro nota: ");
        float nota = input.nextFloat();
        System.out.println("Digite a segundo nota: ");
        float nota2 = input.nextFloat();

        double resultado = (nota + nota2) / 2;

        if (resultado >= 7) {
            System.out.println("Aprovado ");
        } else {
            System.out.println("Reprovado ");
        }

        input.close();
    }
}
