public class ContaBancaria {



    public String titular;
    public String numeroConta;
    public double saldo;



    public void depositar(double valor) {
        if (valor <=0) {
            System.out.println("Valor inválido para depósito.");
        } else {
            saldo +=valor;
            System.out.printf("Depósito de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        }
    }



    public void sacar(double valor) {
        if (valor <=0) {
            System.out.println("Valor inválido para saque.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", saldo));
        } else {
            saldo -=valor;
            System.out.printf("Saque de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        }
    }



    public void exibirExtrato() {
        System.out.println("====== Extrato ======");
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }
}