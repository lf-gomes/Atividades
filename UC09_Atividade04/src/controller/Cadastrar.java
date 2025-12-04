
package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import model.DadosPressao;
import model.ListaDadosPressao;


public class Cadastrar {
    
    public static boolean CadastrarNaLista(
            String data,
            String hora,
            String pressSis,
            String pressDias,
            boolean sobEstresse) {
        
        if(data.isEmpty() || hora.isEmpty() || pressSis.isEmpty() || pressDias.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha todos os campos.");
            return false;
            
        } else {
            
            if(!ValidarDados.isDataValido(data)) {
                JOptionPane.showMessageDialog(null, "Informe uma data válida.\nEx.: 01/12/23");
                return false;
            }

            if(!ValidarDados.isHoraValido(hora)) {
                JOptionPane.showMessageDialog(null, "Infome um horário correto.\nEx.: 17:03");
                return false;
            }

            if(!ValidarDados.isPressaoSisValido(pressSis)) {
                JOptionPane.showMessageDialog(null, "Infome um valor válido");
                return false;
            }
            if(!ValidarDados.isPressaoDiasValido(pressDias)) {
                JOptionPane.showMessageDialog(null, "Infome um valor válido");
                return false;
            }
        }
        
        
        //Gambiarra:
        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yy");
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm");
        
        LocalDate d = LocalDate.parse(data, formatterData);
        LocalTime h = LocalTime.parse(hora, formatterHora);
        var s = Integer.parseInt(pressSis);
        var di = Integer.parseInt(pressDias);
            
        DadosPressao dados = new DadosPressao(d, h, s, di, sobEstresse);
        ListaDadosPressao.adicionarNaLista(dados);

        return true;
    }
    
}
