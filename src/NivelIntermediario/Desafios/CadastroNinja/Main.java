package NivelIntermediario.Desafios.CadastroNinja;

public class Main {

    public static void main(String[] args) {
        Ninja naruto = new Ninja("Naruto Uzumaki", 15, "Vila da Folha");
        Ninja sasuke = new Ninja("sasuke uchiha", 17, "Vila da Folha");
        Ninja sakura = new Ninja("Sakura Haruno", 16, "Vila da Folha");
        Ninja hinata = new Ninja("Hinata Hyuga", 18, "Vila da Folha");
        Ninja shikamaru = new Ninja("Shikamaru", 19, "Vila da Folha");
        Ninja kakashi = new Ninja("Kakashi Hatake", 28, "Vila da Folha");
        Ninja gaara = new Ninja("Gaara", 15, "Vila da Areia");

        ListaNinjas listaDeNinjas = new ListaNinjas();

        listaDeNinjas.adicionarNinja(naruto);
        listaDeNinjas.adicionarNinja(sasuke);
        listaDeNinjas.adicionarNinja(sakura);
        listaDeNinjas.adicionarNinja(hinata);
        listaDeNinjas.adicionarNinja(shikamaru);
        listaDeNinjas.adicionarNinja(kakashi);
        listaDeNinjas.adicionarNinja(gaara);

        listaDeNinjas.verLista();

        System.out.println("----------------");

        listaDeNinjas.removerNinja();

        listaDeNinjas.verLista();

        System.out.println("----------------");
        listaDeNinjas.adicionarNinja(naruto);
        listaDeNinjas.verLista();

        System.out.println("----------------");

        listaDeNinjas.verNinjaPorPosicao(2);
        System.out.println("----------------");
        listaDeNinjas.verNinjaPorNome("Kakashi Hatake");

        System.out.println("---------------");
        listaDeNinjas.ordenar(new NinjaOrdenadoPorNome());
        listaDeNinjas.verLista();

    }
}
