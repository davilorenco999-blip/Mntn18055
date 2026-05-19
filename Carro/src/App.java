public class App {
    public static void main(String[] args) throws Exception {
        Carro carro1 = new Carro();
        carro1.marca = "Volkswagen";
        carro1.modelo = "Jetta";
        carro1.ano = 2014;

        carro1.acelerar(50);
        carro1.frear(20);

        carro1.exxibirDados();

    }
}