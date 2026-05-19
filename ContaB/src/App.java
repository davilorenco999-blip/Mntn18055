public class App {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular     = "Davi Assis";
        conta.numeroConta = "4446-9";
        conta.saldo       = 0;

        conta.depositar(2500.00);
        conta.depositar(600.00);
        conta.sacar(190.00);
        conta.exibirExtrato();
    }
}