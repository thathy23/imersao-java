package org.example.exercicios;
import java.util.Scanner;

//2 - Faça um programa que verifica qual é o maior números dentre dois.

public class exercicio2 {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numeroMaior = 0;

        System.out.println("Digite o primeiro numero: ");
        int numero1 = scanner.nextInt();

        System.out.println("Digite o segundo numero: ");
        int numero2 = scanner.nextInt();

        if ( numero1 > numero2 ){
            numeroMaior = numero1;
        } else {
            numeroMaior = numero2;
        }

        System.out.println("O maior numero digitado foi: " + numeroMaior);


    }
}
