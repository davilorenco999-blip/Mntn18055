public class App {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.titulo        = "De Olhos Bem Fechados";
        filme.diretor       = "Stanley Kubrick";
        filme.anoLancamento = 1999;
        filme.duracao       = 159;
        filme.nota          = 8.1;

        filme.exibirDetalhes();
    }
}