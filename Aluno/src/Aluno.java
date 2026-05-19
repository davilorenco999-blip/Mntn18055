public class Aluno {

    public String nome;
    public String matricula;
    public double nota1;
    public double nota2;

    public double calcularM() {
        return (nota1 + nota2) / 2;
    }

    public boolean aprovado() {
        return calcularM() >= 6.0;
    }

    public void exibirBoletim() {
        System.out.println("Aluno: " + nome + " | Matrícula: " + matricula);
        System.out.println("Nota 1: " + nota1 + " | Nota 2: " + nota2);
        System.out.println("Média: " + calcularM());
       
    }
}