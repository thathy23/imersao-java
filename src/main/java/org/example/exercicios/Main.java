package org.example.exercicios;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        //exercício 1:

//        double valorVenda = 10.0;
//        double bonus = 50.0;
//        double valorComissao = 5.0 + bonus;
//        double somaComissaoMaisVenda = valorComissao + valorVenda;
//        double valorTotalDaVenda = somaComissaoMaisVenda;
//
//        valorVenda = 0;
//        valorComissao = 0;
//
//        System.out.println(" ");
//        System.out.println("Valor total da venda com comissão de R$10,00: R$" + valorTotalDaVenda);
//        System.out.println(" ");
//
//        // opção com condicionais para valor da comissão:

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da venda:");
        double valorDaVenda = scanner.nextDouble();
        double bonus2 = 50.0;
        double valorComissao2 = (valorDaVenda * 0.05) + bonus2;
        double valorComissao3 = (valorDaVenda * 0.10) + bonus2;
        double valorComissao4 = (valorDaVenda * 0.15) + bonus2;
        double valorTotalDaVenda2 = valorDaVenda + valorComissao2;
        double valorTotalDaVenda3 = valorDaVenda + valorComissao3;
        double valorTotalDaVenda4 = valorDaVenda + valorComissao4;

        if (valorDaVenda < 50.0) {
            System.out.println("Valor total da venda com comissão de 5%: R$" + valorTotalDaVenda2);
        } else if (valorDaVenda >= 50.0 && valorDaVenda < 100.0) {
            System.out.println("Valor total da venda com comissão de 10%: R$" + valorTotalDaVenda3);
        } else {
            System.out.println("Valor total da venda com comissão de 15%: R$" + valorTotalDaVenda4);
        }
        valorDaVenda = 0;
        valorComissao2 = 0;
        valorComissao3 = 0;
        valorComissao4 = 0;



    }
}