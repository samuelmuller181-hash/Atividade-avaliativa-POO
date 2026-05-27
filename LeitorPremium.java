package org.example;

public class LeitorPremium extends Leitor {

    public LeitorPremium(String nome, int idade) {

        super(nome,idade);
    }

    @Override
    public int limiteEmprestimos() {

        return 7;
    }
}