package org.example;

public class LeitorComum extends Leitor {

    public LeitorComum(String nome,int idade) {

        super(nome,idade);
    }

    @Override
    public int limiteEmprestimos() {

        return 3;
    }
}