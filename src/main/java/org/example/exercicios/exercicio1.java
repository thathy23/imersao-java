package org.example.exercicios;
import java.util.Scanner;

//1 - Faça um programa que mostre o dobro e o triplo de um número.

public class exercicio1 {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número");
        int numero = scanner.nextInt();
        System.out.println("O dobro do numero é: " + numero * 2);
        System.out.println("O triplo do numero é: " + numero * 3);





    }
}
