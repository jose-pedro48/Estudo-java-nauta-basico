package exercicios.exercicioParte1;

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        //Solicitando os dados ao usuário
        System.out.println("Diga seu peso: ");
        int peso = entrada.nextInt();
        System.out.println("Diga seu altura: ");
        double altura = entrada.nextDouble();

        //Lógica de obter o resultada do IMC
        double pesoFinal = peso / (altura * altura);

        //Mostrando ao usuário o resultado formatado as casas decimais na saída
        System.out.println("O seu IMC é: " +  String.format("%.2f", pesoFinal) );

        entrada.close();

    }
}
