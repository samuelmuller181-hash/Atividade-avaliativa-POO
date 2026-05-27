package org.example;

public abstract class Leitor {

    protected String nome;
    protected Item[] itensEmprestados;
    protected int quantidadeItens;
    protected int idade;

    public Leitor(String nome,int idade) {

        this.nome = nome;
        this.idade=idade;

        itensEmprestados = new Item[limiteEmprestimos()];

        quantidadeItens = 0;
    }

    public abstract int limiteEmprestimos();

    public void pegarEmprestado(Item item) {

        if ( idade < item.faixaEtaria) {

            System.out.println("Idade insuficiente");

            return;
        }

        if (quantidadeItens < limiteEmprestimos()) {

            itensEmprestados[quantidadeItens] = item;

            quantidadeItens++;

            item.emprestar();

            System.out.println(nome + " pegou " + item.titulo);

        } else {

            System.out.println("Limite atingido");
        }
    }

    public void devolverItem(String codigo) {

        for (int i = 0; i < quantidadeItens; i++) {

            if (itensEmprestados[i].codigo.equals(codigo)) {

                itensEmprestados[i].devolver();

                System.out.println(nome + " devolveu " + itensEmprestados[i].titulo);

                itensEmprestados[i] = itensEmprestados[quantidadeItens - 1];

                itensEmprestados[quantidadeItens - 1] = null;

                quantidadeItens--;

                return;
            }
        }

        System.out.println("Item não encontrado");
    }

    public void mostrarItens() {

        System.out.println("Itens de " + nome);

        for (int i = 0; i < quantidadeItens;i++) {

            System.out.println(itensEmprestados[i].titulo);
        }
    }
}