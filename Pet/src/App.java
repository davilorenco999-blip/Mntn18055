public class App {
    public static void main(String[] args) {
        Pet pet = new Pet();
        pet.nome    = "Brida";
        pet.especie = "cachorro";
        pet.raca    = "Fox Paulistinha";
        pet.idade   = 2;
        pet.peso    = 5;

        pet.apresentar();
        pet.aniversario();
        pet.avaliarPeso(5.5);
    }
}