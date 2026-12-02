package exercicios.exercicioParte1;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("O salário fixo so mês: ");
        double salarioFixo = entrada.nextDouble();
        System.out.println("Qual total das vendas do mês do vendedor: ");
        double totalVendas = entrada.nextDouble();

        //Lógica de buscar a porcentagem das vendas que nesse caso é 10%
        double vendas = (totalVendas * 10) / 100;

        //Lógica de juntar a porcentagem com o salário fixo mês
        double valorSalarioFinal = salarioFixo + vendas;

        //Mostrar o resultado ao usuário simples
        System.out.println("O valor do salário desse mês é: " + valorSalarioFinal);

        //Mostrar o resultado ao usuário formatando a saída para o padrão de moeda brasileiro
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(new Locale("pt", "BR"));
        DecimalFormat df = new DecimalFormat("R$ #,##0.00", simbolos);
        System.out.println("Formatação mais elaborada do salário: " + df.format(valorSalarioFinal));


        entrada.close();
    }
}
