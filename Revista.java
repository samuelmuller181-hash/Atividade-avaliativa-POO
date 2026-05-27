package org.example;

public class Revista extends Item {

    public Revista(String titulo, String codigo,int faixaEtaria) {

        super(titulo, codigo, faixaEtaria  );
    }

    @Override
    public int calcularPrazo() {

        return 7;
    }

    @Override
    public void renovar() {

        System.out.println("Revista não pode renovar");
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

            System.out.println("Revista " + titulo + " já está na biblioteca");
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