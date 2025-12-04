
package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class DadosPressao {
    
    private LocalDate data;
    private LocalTime hora;
    private int pressaoSistolica;
    private int pressaoDiastolica;
    private boolean sobEstresse;
    
    
    public DadosPressao() {
        //Default empty
    }
    
    public DadosPressao(
            //Parametros
            LocalDate data,
            LocalTime hora,
            int pressaoSistolica,
            int pressaoDiastolica,
            boolean sobEstresse) {
            //Fim parametros
        this.data = data;
        this.hora = hora;
        this.pressaoSistolica = pressaoSistolica;
        this.pressaoDiastolica = pressaoDiastolica;
        this.sobEstresse=sobEstresse;
    }
    
    //get
    public LocalDate getData() {return data;}
    public LocalTime getHora() {return hora;}
    public int getPressaoSistolica() {return pressaoSistolica;}
    public int getPressaoDiastolica() {return pressaoDiastolica;}
    public boolean isSobEstresse() {return sobEstresse;}
    
    //set
    public void setData(LocalDate data) {this.data=data;}
    public void setHora(LocalTime hora) {this.hora=hora;}
    public void setPressaoSistolica(int pSistolica) {this.pressaoSistolica=pSistolica;}
    public void setPressaoDiastolica(int pDiastolica) {this.pressaoDiastolica=pDiastolica;}
    public void setSobEstresse(boolean sobEstresse) {this.sobEstresse = sobEstresse;}

    @Override
    public String toString() {
        return "DadosPressao{"
                +"data=" + data
                + ", hora=" + hora
                + ", pressaoSistolica=" + pressaoSistolica
                + ", pressaoDiastolica=" + pressaoDiastolica
                + ", sobEstresse=" + sobEstresse
                + '}';
    }
}
