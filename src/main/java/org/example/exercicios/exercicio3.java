package org.example.exercicios;
import java.util.Scanner;

// 3 - Faça um programa que faça os cálculos matemáticos com todos os operadores aritméticos visto em aula.
public class exercicio3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);

        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();
        System.out.println("Operações matemáticas com " + numero + ":");
        System.out.println(numero + " + " + numero + " = " + (numero + numero));
        System.out.println(numero + " - " + numero + " = " + (numero - numero));
        System.out.println(numero + " x " + numero + " = " + (numero * numero));
        System.out.println(numero + " / " + numero + " = " + (numero / numero));
        System.out.println("Resto da divisão de " + numero + " = " + (numero % numero));

    }

}
