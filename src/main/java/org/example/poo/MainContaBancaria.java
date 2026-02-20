package org.example.poo;

public class MainContaBancaria {
    public static void main (String[] args) {
        ContaBancaria contaCorrente = new ContaBancaria(
                "Tatiane",
                 2000.00,
                "1052-0"
        );

        ContaBancaria contaPoupanca = new ContaBancaria(
                "Tatiane",
                30000.0,
                "1052-1"
        );

        System.out.println("===CONTA CORRENTE===");

        contaCorrente.exibirDados();
        contaCorrente.depositar(1000);
        contaCorrente.sacar(200);
        System.out.println("===DADOS ATUAIS===");
        contaCorrente.exibirDados();

        System.out.println("===CONTA POUPANÇA===");

        contaPoupanca.exibirDados();
        contaPoupanca.depositar(50000.00);
        contaPoupanca.sacar(10000.00);
        System.out.println("===DADOS ATUAIS===");
        contaPoupanca.exibirDados();
    }
}
