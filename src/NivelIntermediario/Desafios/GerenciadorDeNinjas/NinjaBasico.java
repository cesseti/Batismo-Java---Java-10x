package NivelIntermediario.Desafios.GerenciadorDeNinjas;

public class NinjaBasico implements Ninja{

    String nome;
    int idade;
    TipoHabilidade tipoHabilidade;

    public NinjaBasico(String nome, int idade, TipoHabilidade tipoHabilidade) {
        this.nome = nome;
        this.idade = idade;
        this.tipoHabilidade = tipoHabilidade;
    }

    @Override
    public void mostraInformacoes() {
        System.out.println("Eu sou um ninja básico e me chamo " + nome + " e tenho " + idade + " anos");
    }

    @Override
    public void executarHabilidade() {
        System.out.println("Executando habilidade básica");
    }
}
