package NivelIntermediario.Desafios.CadastroNinja;

import java.util.Comparator;

public class NinjaOrdenadoPorNome implements Comparator<Ninja> {
    @Override
    public int compare(Ninja ninja1, Ninja ninja2) {
        return  ninja1.getNome().compareTo(ninja2.getNome());
    }
}
