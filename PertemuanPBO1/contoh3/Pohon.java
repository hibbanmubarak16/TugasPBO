/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh3;

import contoh3.Tumbuhan;

/**
 *
 * @author hibban mubarak
 */
public class Pohon extends Tumbuhan{

    /**
     * @param Tinggi the Tinggi to set
     */
    protected void setTinggi(String Tinggi) {
        this.Tinggi = Tinggi;
    }

    /**
     * @return the Tinggi
     */
    protected String getTinggi() {
        return Tinggi;
    }

    /**
     * @param Tinggi the Tinggi to set
     */
    protected void setTinggi(int Tinggi) {
        this.setTinggi(Tinggi);
    }

    /**
     * @return the Jenisdaun
     */
    protected String getJenisdaun() {
        return Jenisdaun;
    }

    /**
     * @param Jenisdaun the Jenisdaun to set
     */
    protected void setJenisdaun(String Jenisdaun) {
        this.Jenisdaun = Jenisdaun;
    }
        private String Tinggi;
        private String Jenisdaun;
        
}
