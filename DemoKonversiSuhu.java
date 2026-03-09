/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {

        KonversiSuhu2 suhu = new KonversiSuhu2(25);

        System.out.println("Celcius: " + suhu.celcius);
        System.out.println("Celcius ke Fahrenheit: " + suhu.celciusToFahrenheit());
        System.out.println("Celcius ke Reamur: " + suhu.celciusToReamur());
        System.out.println("Fahrenheit ke Reamur: " + suhu.fahrenheitToReamur());
    }
}

