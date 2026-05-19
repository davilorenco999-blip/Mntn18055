public class App {
    public static void main(String[] args) {


        Produto produto = new Produto();
        produto.nome = "Caneta Azul";
        produto.preco = 2.00;
        produto.quantidadeE = 200;

        produto.vender(30);
        produto.exibirInformacoes();
    }
}