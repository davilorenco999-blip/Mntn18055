public class Produto {

    public String nome;
    public double preco;
    public int quantidadeE;

    public void vender(int quantidade) {
        if (quantidade > quantidadeE) {
            System.out.println("Estoque insuficiente! Disponível: " + quantidadeE);
        } else {
            quantidadeE -= quantidade;
            System.out.println("Venda realizada: " + quantidade + " unidade(s) de " + nome);
        }
    }

    public void repor(int quantidade) {
        quantidadeE += quantidade;
        System.out.println("Reposição realizada: " + quantidade + " unidade(s) adicionadas.");
    }

    public double calcularValorTotal() {
        return preco * quantidadeE;
    }

    public void exibirInformacoes() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Estoque: %d unidades%n", nome, preco, quantidadeE);
        System.out.printf("Valor total em estoque: R$ %.2f%n", calcularValorTotal());
    }
}