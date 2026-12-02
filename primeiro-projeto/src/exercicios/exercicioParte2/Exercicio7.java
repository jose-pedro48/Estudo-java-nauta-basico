package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o ano: ");
        int ano = input.nextInt();

        boolean bissexto = (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
        if (bissexto) {
            System.out.println("Bissexto " + ano);
        } else {
            System.out.println("Nao é Bissexto " + ano);
        }

        input.close();
    }
}
