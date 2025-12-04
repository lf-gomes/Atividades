
package controller;

import javax.swing.table.DefaultTableModel;
import model.DadosPressao;
import model.ListaDadosPressao;

public class Tabela {
    
    public static DefaultTableModel mostrarNaTabela() {
        
        String[] colunas = {
            "Data", "Hora", "Pressão Sistólica", "Pressão Diastólica", "Sob estresse?"};
        
        DefaultTableModel tabela = new DefaultTableModel(colunas, 0);
        
        for (DadosPressao d : ListaDadosPressao.listar()) {
            tabela.addRow(new Object[]{
                d.getData(),
                d.getHora(),
                d.getPressaoSistolica(),
                d.getPressaoDiastolica(),
                d.isSobEstresse() ? "Sim" : "Não"
            });
        }
        
        return tabela;   
    }
}
