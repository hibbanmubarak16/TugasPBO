/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh2;

/**
 *
 * @author hibban mubarak
 */
public class MobilSport extends Mobil{
    public static void main(String[] args){
        Mobil Mobil = new Mobil();
        Mobil.setBahanbakar("Bensin");
        Mobil.setCaraBergerak("Berjalan dengan roda");
        Mobil.setJumlahRoda("4 Roda");
        Mobil.setMerk("Ferari");
        Mobil.setWarna("Merah");
        
        System.out.println("--- INFORMASI CLASS MOBIL---");
        System.out.println("Mobil Sport Merk " + Mobil.getMerk());
        System.out.println("Mobil berwarna " + Mobil.getWarna());
         
        System.out.println("--- INFORMASI CLASS MOBIL SPORT---"); 
        System.out.println("Menggunakan bahan bakar " + Mobil.getBahanbakar());
        System.out.println("mobil bergerak " + Mobil.getCaraBergerak());
        System.out.println("Mobil memiliki " + Mobil.getJumlahRoda());
}
}