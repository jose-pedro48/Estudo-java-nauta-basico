package exercicios.exercicioParte1;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {

        //Entrada dos dados do usuário
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a quilometragem: ");
        double quilometro = entrada.nextDouble();

        //Lógica da conversão de quilômetros para litros
        double litrosKilometros = quilometro / 12;

        //Exibindo o resultada
        System.out.printf("Consumo combustível " + "%.2f litros ", litrosKilometros);
        System.out.println("\nO consumo do combustível foi: " + String.format("%.2f", litrosKilometros) + " Litros");
    }
}
