/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class KonversiSuhu {
    double celcius;

    KonversiSuhu(double celcius){
        this.celcius = celcius;
    }

    double celciusToFahrenheit(){
        return (9.0/5.0 * celcius) + 32;
    }

    double celciusToReamur(){
        return (4.0/5.0 * celcius);
    }
}
    
