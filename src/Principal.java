import br.com.alura.screenmatch.modelos.Filme;

public class Principal {
    public static void main(String[] args) {
        Filme filmeUm = new Filme();
        filmeUm.setNome("O poderoso chefão");
        filmeUm.setAnoDeLancamento(1970);
        filmeUm.setDuracaoEmMinutos(180);

        filmeUm.exibeFichaTecnica();
        filmeUm.avalia(8);
        filmeUm.avalia(5);
        filmeUm.avalia(10);

        System.out.println("Total de avaliações: " + filmeUm.getTotalDeAvaliacoes());
        System.out.println(filmeUm.pegaMedia());

    }
}
