package NivelIntermediario.Desafios.CadastroNinja;

import java.util.Comparator;

public class NinjaOrdenadoPorVila implements Comparator<Ninja> {
    @Override
    public int compare(Ninja ninja1, Ninja ninja2) {
        return ninja1.getVila().compareTo(ninja2.getVila());
    }
}
