
package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ValidarDados {
   
    public static boolean isDataValido(String data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
        
        try {LocalDate.parse(data, formatter);
            return true;} 
        
        catch(Exception e) {
            return false;
        }
    }
    
    public static boolean isHoraValido(String hora) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        
        try {
            LocalTime.parse(hora, formatter);
            return true;
            
        } catch(Exception e) {
            return false;
        }
    }
    
    public static boolean isPressaoSisValido(String sis) {
        return sis.matches("[0-9]{2}");
    }
    
    public static boolean isPressaoDiasValido(String dias) {
        return dias.matches("[0-9]{2}");
    }
}
