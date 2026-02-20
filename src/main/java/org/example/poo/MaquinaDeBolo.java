package org.example.poo;
//aula 4  19/02/26
public class MaquinaDeBolo {
    public static void main(String[] args) {

        Bolo boloDeLaranja = new Bolo("Laranja", 20, "Creme");
        Bolo boloDeChocolate = new Bolo("Chocolate", "Preto" );
        boloDeLaranja.detalhesBoloLaranja("Laranja", 20, "Creme");
        boloDeLaranja.detalhesBoloChocolate("Chocolate",  "Preto");
    }

}
