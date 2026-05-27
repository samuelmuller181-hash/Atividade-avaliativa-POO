package org.example;

public class Main {

    public static void main(String[] args) {

        Livro livro1 =
                new Livro("Java Básico", "1", 12);

        Livro livro2 = new Livro("POO", "2", 16);

        Revista revista1 = new Revista("Batman", "3", 10);

        HQ hq1 = new HQ("Batman", "4", 18);

        LeitorComum comum = new LeitorComum("Samuel", 15);

        LeitorPremium premium = new LeitorPremium("Carlos", 25);

        System.out.println("========== TESTE 1 ==========");

        comum.pegarEmprestado(livro1);

        comum.pegarEmprestado(livro2);

        comum.pegarEmprestado(revista1);

        comum.pegarEmprestado(hq1);

        System.out.println("========== TESTE 2 ==========");

        comum.mostrarItens();

        System.out.println("========== TESTE 3 ==========");

        comum.devolverItem("1");

        comum.mostrarItens();

        System.out.println("========== TESTE 4 ==========");

        premium.pegarEmprestado(hq1);

        premium.mostrarItens();

        System.out.println("========== TESTE 5 ==========");

        livro1.exibirDados();

        System.out.println("Prazo: " + livro1.calcularPrazo() + " dias");

        livro1.renovar();

        livro1.verficarDisponibiladade();

        System.out.println("========== TESTE 6 ==========");

        hq1.exibirDados();

        System.out.println("Prazo: " + hq1.calcularPrazo() + " dias");

        hq1.renovar();

        hq1.verficarDisponibiladade();
    }
}