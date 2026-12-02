package exercicios.exercicioParte2;

import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Obtendo o valor da compra
        System.out.println("Qual o valor da compra: ");
        double valorCompra = input.nextDouble();

        if (valorCompra > 100) {
            double valorDesconto = (valorCompra * 10) / 100;
            double valorPagar = valorCompra - valorDesconto;
            System.out.println("Desconto de 10% acima de R$ 100: "
                    + String.format("R$ %.2f", valorPagar));

        } else if (valorCompra >= 50 && valorCompra <= 100) {
            double valorDesconto2 = (valorCompra * 5) / 100;
            double valorPagar2 = valorCompra - valorDesconto2;
            System.out.println("Desconto de 5% entre 50 e 100: "
                    + String.format("R$ %.2f", valorPagar2));

        } else {
            System.out.println("Não tem desconto abaixo de R$ 50 "
                    + String.format("R$ %.2f", valorCompra));
        }

        //verifique o quanto enxuto ficou o código
        double novo;
        if (valorCompra > 100.00) novo = valorCompra * 0.90;//porcentagem de 10%
        else if (valorCompra >= 50.00) novo = valorCompra * 0.95;//porcentagem de 5%
        else novo = valorCompra;//sem porcentagem
        System.out.printf("Pagar o valor: R$ %.2f", novo);

        input.close();
    }
}
