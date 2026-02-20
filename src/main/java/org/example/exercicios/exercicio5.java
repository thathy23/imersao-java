package org.example.exercicios;
import java.util.Scanner;

//5 Sistema de Desconto
//Crie um programa que: Declare uma variável double valorCompra Se o valor for maior que 200 reais,
//aplique 10% de desconto Mostre o valor final Informe se o cliente recebeu desconto (boolean)
//Dica: desconto de 10% = valorCompra * 0.10

public class exercicio5 {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean recebeuDesconto = false;

        System.out.println("Digite o valor da compra: ");
        double valorCompra = scanner.nextDouble();

        if (valorCompra > 200.00) {
            double valorFinal = (valorCompra - (valorCompra * 0.10));
            System.out.println("O valor final da compra com desconto de 10% é R$" + valorFinal);
            recebeuDesconto = true;
            System.out.println(recebeuDesconto + " -> Cliente recebeu o desconto" );
        }else {
            System.out.println("Descontos nas compras acima de R$200,00.");
            System.out.println(recebeuDesconto + " -> Cliente não recebeu o desconto");
        }



    }
}
