package org.example.aulas;

import java.util.Locale;
import java.util.Scanner;

public class aula1 {
    public static void main (String[] args) {

       //aula 1 - 10/02/2026
       Scanner scanner = new Scanner(System.in);
       scanner.useLocale(Locale.US); //para usar . ao digitar float e double

        System.out.println("Digite seu nome: ");
       String nome = scanner.nextLine();
        System.out.println("Digite sua idade: ");
       int idade = scanner.nextInt();
        System.out.println("Digite sua altura: ");
       float altura = scanner.nextFloat();
        System.out.println("Digite seu salário: ");
       double salario = scanner.nextDouble();
        System.out.println("Seu salário atual será: ");
       double salarioAtual = salario + 0.15;
        System.out.println("A afirmação, Voce foi aprovada, é true ou false? : ");
       boolean aprovada = scanner.nextBoolean();


        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.printf("Altura: %.2f%n", altura);
        System.out.printf("Salário: %.2f%n" , salario);
        System.out.printf("Salário Atual: %.2f%n" , salarioAtual);
        System.out.println("Aprovada: " + aprovada);


    }
}
