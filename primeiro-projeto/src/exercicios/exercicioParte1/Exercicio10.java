package exercicios.exercicioParte1;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //Recebendo os valores de entrada
        int num1;
        int num2;
        System.out.println("´Primeiro número ");
        num1 = entrada.nextInt();
        System.out.println("Segundo número ");
        num2 = entrada.nextInt();

        //Mostrando os valores normal
        System.out.println("Os valores informados, num1 é: " + num1 + " e num2 é: " + num2);
        System.out.println("============================================================");

        //Criando a lógica para trocar os valores
        int num3 = num1;

        //Montando a toca dos valores
        num1 = num2;
        num2 = num3;

        //Exibindo o resultado da troca
        System.out.println("Valor trocado do num2 para o num1 é: " + num1);
        System.out.println("Valor trocado do num1 para o num2 é: " + num2);


    }
}
