package org.example.exercicios;
import java.util.Scanner;

//4 - Faça um sistema que calcule a média de um aluno e diga se ele foi aprovado.

public class exercicio4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a nota 1 : ");
        int nota1 = scanner.nextInt();

        System.out.println("Digite a nota 2 : ");
        int nota2 = scanner.nextInt();

        int media = (nota1 + nota2)/2;

        System.out.println("A media do aluno é: " + media);

        if (media >= 7) {
            System.out.println("Parabens vc foi aprovado!");
        }else {
            System.out.println("Estude mais, vc foi reprovado");
        }

    }
}
