package org.example.poo;
//aula 4  19/02/26

public class Bolo {

    //atributos

    String sabor;
    int tamanho;
    String cor;

    //construtor
    //Construtor é um método especial que é executado quando criamos um objeto.
    //
    //Ele serve para:
    //
    //- Inicializar valores
    //
    //- Preparar o objeto
    //
    //- Garantir que ele já nasça configurado
    //
    //
    //Quando você utilizar esse objeto e passar os parametros você está dizendo:
    //
    //Crie um objeto Pessoa e execute o construtor.
    //Existe construtor padrão?
    //
    //Sim.
    //
    //Se você NÃO criar um construtor, o Java cria automaticamente um construtor vazio:
    //
    //public Pessoa() {
    //}
    //
    //Mas se você criar um construtor com parâmetros, o vazio deixa de existir.
    //🎯 Por que usar construtor?
    //
    //Para garantir que o objeto já nasça correto.
    //
    //19:52
    //
    //RafPB disse:📌 Analogia fácil
    //
    //Classe = planta de uma casa
    //Construtor = momento que você constrói a casa
    //Objeto = a casa pronta

    public Bolo(String sabor, int tamanho, String cor) {
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.cor = cor;
    }
    //Novo construtor:
    public Bolo(String sabor, String cor) {
        this.sabor = sabor;
        this.cor = cor;
    }
    // abaixo é um metodo, pois temos um tipo (String aqui), diferente do construtor
    // public String detalhesBolo() {}
    // void nao retorna valor:

    //metodo da classe:
     public void detalhesBoloLaranja (String sabor, int tamanho, String cor) {
         System.out.println("Criando bolo de " + sabor + ", no tamanho " + tamanho + " e na cor " + cor);
     }
     public void detalhesBoloChocolate (String sabor, String cor) {
         System.out.println("Criando bolo de " + sabor + " na cor " + cor);
     }

}
