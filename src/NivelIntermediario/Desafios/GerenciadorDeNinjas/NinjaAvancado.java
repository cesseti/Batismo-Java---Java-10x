package NivelIntermediario.Desafios.GerenciadorDeNinjas;

public class NinjaAvancado implements Ninja{

    String nome;
    int idade;
    TipoHabilidade tipoHabilidade;
    String especialidade;

    public NinjaAvancado(String nome, int idade, TipoHabilidade tipoHabilidade, String especialidade) {
        this.nome = nome;
        this.idade = idade;
        this.tipoHabilidade = tipoHabilidade;
        this.especialidade = especialidade;
    }

    @Override
    public void mostraInformacoes() {
        System.out.println("Eu sou um ninja avançado e me chamo " + nome + ". Tenho " + idade + " anos " + "e minha habilidade especial é " + tipoHabilidade);
    }

    @Override
    public void executarHabilidade() {
        System.out.println("Executando habilidade avançada");
    }
}
