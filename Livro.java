package org.example;

public class Livro extends Item {

    private boolean renovado;

    public Livro(String titulo, String codigo, int faixaEtaria) {

        super(titulo, codigo, faixaEtaria);

        renovado = false;
    }

    @Override
    public int calcularPrazo() {

        return 14;
    }

    @Override
    public void renovar() {

        if (!renovado) {

            renovado = true;

            System.out.println("Livro renovado");

        } else {

            System.out.println("Livro já renovado");
        }
    }

    @Override
    public void emprestar() {
        if (disponivel) {

            disponivel = false;

            System.out.println(titulo + " emprestado");

        } else {

            System.out.println(titulo + " indisponível");
        }
    }

    @Override
    public void devolver() {
        if (!disponivel) {

            System.out.println("Devolução concluída: " + titulo);

            disponivel = true;


        } else {

            System.out.println(
                    "Revista " + titulo + " já está na biblioteca");
        }
    }

    @Override
    public void verficarDisponibiladade() {
        if (disponivel) {

            System.out.println(titulo + " está disponível");

        } else {

            System.out.println(
                    titulo + " não está disponível no momento. ");
        }
    }
}


