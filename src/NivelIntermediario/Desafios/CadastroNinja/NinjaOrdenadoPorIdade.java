package NivelIntermediario.Desafios.CadastroNinja;

import java.util.Comparator;

public class NinjaOrdenadoPorIdade implements Comparator<Ninja> {
    @Override
    public int compare(Ninja ninja1, Ninja ninja2) {

        Integer idadeNinja1 = Integer.valueOf(ninja1.getIdade());
        Integer idadeNinja2 = Integer.valueOf(ninja2.getIdade());
        return idadeNinja1.compareTo(idadeNinja2);
    }
}
