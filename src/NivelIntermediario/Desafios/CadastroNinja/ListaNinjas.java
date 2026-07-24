package NivelIntermediario.Desafios.CadastroNinja;

import java.util.Comparator;
import java.util.LinkedList;

public class ListaNinjas {
    private LinkedList<Ninja> listaDeNinjas = new LinkedList();

    public void removerNinja(){
        if(listaDeNinjas.isEmpty()){
            System.out.println("Não há nenhum ninja cadastrado");
        }else {listaDeNinjas.remove();}
    }

    public void adicionarNinja(Ninja ninja){
        listaDeNinjas.add(ninja);
    }

    public void verLista(){
        for(Ninja ninja: listaDeNinjas){
            System.out.println(ninja);
        }
    }

    public void verNinjaPorPosicao(int i){
        System.out.println(listaDeNinjas.get(i));
    }

    public void verNinjaPorNome(String nomeNinja){
        for (Ninja ninja: listaDeNinjas){
            if (nomeNinja.equals(ninja.getNome())){
                System.out.println(ninja);
            }
        }
    }

    public void ordenar(Comparator<Ninja> comparator){
        listaDeNinjas.sort(comparator);
    }
}
