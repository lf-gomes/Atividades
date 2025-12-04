
package model;

import java.util.ArrayList;
import java.util.List;

public class ListaDadosPressao {
    
    private static final List<DadosPressao> lista = new ArrayList<>();
    
    public static List<DadosPressao> listar() {
        return lista;
    }
    
    public static void adicionarNaLista(DadosPressao d) {
        lista.add(d);
    }
    
    public static void removerDaLista(int i) {
        lista.remove(i);
    }
    
}
