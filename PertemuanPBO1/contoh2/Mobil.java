/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh2;

/**
 *
 * @author hibban mubarak
 */
public class Mobil extends Kendaraan {

    /**
     * @return the Warna
     */
    protected String getWarna() {
        return Warna;
    }

    /**
     * @param Warna the Warna to set
     */
    protected void setWarna(String Warna) {
        this.Warna = Warna;
    }

    /**
     * @return the Merk
     */
    protected String getMerk() {
        return Merk;
    }

    /**
     * @param Merk the Merk to set
     */
    protected void setMerk(String Merk) {
        this.Merk = Merk;
    }

    private String Warna;
    private String Merk;
}       



