/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class KonversiSuhu2 extends KonversiSuhu{
    KonversiSuhu2(double celcius){
        super(celcius);
    }

    double fahrenheitToReamur(){
        double fahrenheit = celciusToFahrenheit();
        return (fahrenheit - 32) * 4.0/9.0;
    }
}
    
