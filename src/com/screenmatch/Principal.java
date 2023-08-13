package com.screenmatch;

public class Principal {
    public static void main(String[] args) {
        Filme filmeUm = new Filme();
        filmeUm.nome = "O poderoso chefão";
        filmeUm.anoDeLancamento = 1970;
        filmeUm.duracaoEmMinutos = 180;

        filmeUm.exibeFichaTecnica();
        filmeUm.avalia(8);
        filmeUm.avalia(5);
        filmeUm.avalia(10);

        System.out.println(filmeUm.somaDasAvaliacoes);
        System.out.println(filmeUm.totalDeAvaliacoes);
        System.out.println(filmeUm.pegaMedia());
    }
}
