package exercicios.exercicioParte1;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        //Instânciando a classe Scanner de entrada de dados
        Scanner entrada = new Scanner(System.in);

        //Solicitando os dados ao usuário
        System.out.println("Qual o valor que você tem em Reais ");
        double reais = entrada.nextDouble();
        System.out.println("Qual o valor do dólar atual? ");
        double dolar = entrada.nextDouble();

        // A lógica da conversão do real para dólar
        double conversao = reais / dolar;

        //Exibindo o resultado ao usuário e formatando a saída dos números
        System.out.println("quantidade de Dólar a ser comprado: " + String.format("%.2f", conversao));

        //Fechamento da classe Scanner
        entrada.close();
    }
}
