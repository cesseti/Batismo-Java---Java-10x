package NivelIntermediario.Desafios.GerenciadorDeNinjas;

public class Main {
    public static void main(String[] args) {
        NinjaBasico ninjaBasico = new NinjaBasico("Naruto",8, TipoHabilidade.NINJUTSU);
        NinjaAvancado ninjaAvancado = new NinjaAvancado("Kakashi", 20, TipoHabilidade.TAIJUTSU, "Ensinar");

        ninjaBasico.mostraInformacoes();
        ninjaBasico.executarHabilidade();
        System.out.println("-----------");
        ninjaAvancado.mostraInformacoes();
        ninjaAvancado.executarHabilidade();
    }
}
