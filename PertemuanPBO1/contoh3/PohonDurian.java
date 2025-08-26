/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh3;

import contoh3.Pohon;

/**
 *
 * @author hibban mubarak
 */
public class PohonDurian extends Pohon{
    public static void main(String[] args){
        PohonDurian durian = new PohonDurian();
        durian.setCaratumbuh("Tumbuh dari biji");
        durian.setCarareproduksi("Generatif melalui bunga");
        durian.setJenisdaun("Menjari");
        durian.setTinggi("15 meter");
        
        System.out.println("--- INFORMASI CLASS POHON---");
        System.out.println(" Pohon durian " + durian.getCaratumbuh());
        System.out.println(" Cara reproduksinya dengan " + durian.getCarareproduksi());
        
        System.out.println("--- INFORMASI CLASS POHON DURIAN---");
        System.out.println(" Pohon durian memiliki ketinggian sampai " + durian.getTinggi());
        System.out.println(" Jenis daun pohon durian yaitu " + durian.getJenisdaun());
    }
}