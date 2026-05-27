package org.example;

public abstract class Item {

    protected String titulo;
    protected String codigo;
    protected boolean disponivel;
    protected int faixaEtaria;

    public Item(String titulo, String codigo,int faixaEtaria) {

        this.titulo = titulo;
        this.codigo = codigo;
        this.faixaEtaria=faixaEtaria;
        disponivel = true;
    }

    public abstract int calcularPrazo();

    public abstract void renovar();

    public abstract void emprestar();

    public abstract void devolver();

    public abstract void verficarDisponibiladade();

    public void exibirDados() {

        System.out.println("Título: " + titulo);

        System.out.println("Código: " + codigo);

        System.out.println("Faixa etária: " + faixaEtaria);


    }

}