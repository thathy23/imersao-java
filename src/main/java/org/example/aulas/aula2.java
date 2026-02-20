package org.example.aulas;
import java.util.Scanner;

public class aula2 {
    public static void main (String[] args) {

        //aula 2 - 11/02/2026
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int numero1 = scanner.nextInt();

        System.out.println("Digite o segundo número: ");
        int numero2 = scanner.nextInt();

        System.out.println("Soma: " + (numero1 + numero2));
        System.out.println("Subtração: " + (numero1 - numero2));
        System.out.println("Multiplicação: " +(numero1 * numero2));
        System.out.println("Divisão: " + (numero1 / numero2));
        System.out.println("Resto da Divisão: " + (numero1 % numero2));



    }
}
