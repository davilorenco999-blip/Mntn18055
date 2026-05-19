public class Filme {  


    
    public String titulo;
    public String diretor;
    public int duracao;
    public double nota;
    public int anoLancamento;



    public String duracaoFormatada() {
        int horas   = duracao / 60;
        int minutos = duracao % 60;
        return horas + "h " + minutos + "m";
    }



    public boolean recomendado() {
        return nota >= 8.0;
    }



    public void exibirDetalhes() {
        System.out.println("Título: " + titulo + " (" + anoLancamento + ")");
        System.out.println("Diretor: " + diretor);
        System.out.println("Duração: " + duracaoFormatada());
        System.out.println("Nota: " + nota + " *");
        System.out.println("Recomendado: " + (recomendado() ? "SIM" : "NÃO"));
    }
}