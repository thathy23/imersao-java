package org.example.poo;

public class ContaBancaria {
    String titular;
    double saldo;
    String numeroDaConta;

    public ContaBancaria(String titular, double saldo, String numeroDaConta ){
        this.titular = titular;
        this.saldo = saldo;
        this.numeroDaConta = numeroDaConta;

    }

    public double depositar(double valor) {

        if (valor <= 0) {
            System.out.println("Deposite um valor maior que zero");
            return saldo;
        }

        saldo += valor;
        return saldo;
    }

    public double sacar(double valor) {

        if (valor <= 0) {
            System.out.println("Digite um valor maior que zero");
            return saldo;
        }

        if (saldo < valor){
          System.out.println("Saldo insuficiente");
          return saldo;
        }

        saldo -= valor;
        return saldo;

    }

    public void exibirDados(){
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroDaConta);
        System.out.println("Saldo: " + saldo);
    }
}


