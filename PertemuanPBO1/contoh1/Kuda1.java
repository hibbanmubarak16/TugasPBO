/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh1;

/**
 *
 * @author hibban mubarak
 */
public class Kuda1 extends Mamalia1{
    public static void main(String[] args){
        Kuda1 jantan = new Kuda1();
        jantan.setHabitat(" Padang rumput");
        jantan.setCaraberkembangbiak(" Melahirkan");
        jantan.setCarabergerak(" Berjalan dengan 4 kaki");
        jantan.setCarabernafas(" Menggunakan paru-paru");
        jantan.setJenishewan(" Mamalia ");
        jantan.setTipemakan(" Herbivora");
        
        System.out.println("--- INFORMASI CLASS DARI MAMALIA ---");
        System.out.println(" Habitat sapi berada di " + jantan.getHabitat());
        System.out.println(" berkembang biak dengan cara " + jantan.getCaraberkembangbiak());
        
        System.out.println("--- INFORMASI CLASS DARI HEWAN --- ");
        System.out.println(" Bergerak dengan cara  " + jantan.getCarabergerak());
        System.out.println(" Bernafas dengan " + jantan.getCarabernafas());
        System.out.println(" Termasuk jenis hewan " + jantan.getJenishewan());
        System.out.println(" Tipe makan kuda adalah " + jantan.getTipemakan());
        
}
}