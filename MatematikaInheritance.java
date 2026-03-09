/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fajar Ramadhan
 */
public class MatematikaInheritance {
    public static void main(String[] args) {

        Matematika2 mtk = new Matematika2();

        System.out.println("Pertambahan : 12 + 2 = " + mtk.pertambahan(12, 2));
        System.out.println("Pengurangan : 12 - 2 = " + mtk.pengurangan(12, 2));
        System.out.println("Perkalian   : 12 * 2 = " + mtk.perkalian(12, 2));
        System.out.println("Pembagian   : 12 / 2 = " + mtk.pembagian(12, 2));
        System.out.println("Modulus     : 12 % 2 = " + mtk.modulus(12, 2));
    }
}
