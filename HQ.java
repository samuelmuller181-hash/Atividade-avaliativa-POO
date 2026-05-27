package org.example;

public class HQ extends Item {

    public HQ(String titulo, String codigo, int faixaEtaria) {

        super(titulo, codigo, faixaEtaria);
    }

    @Override
    public int calcularPrazo() {

        return 10;
    }

    @Override
    public void renovar() {

        System.out.println("HQ não pode renovar");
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

            System.out.println("Devolução concluída: " + titulo
            );

            disponivel = true;


        } else {

            System.out.println("HQ " + titulo + " já está na biblioteca");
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