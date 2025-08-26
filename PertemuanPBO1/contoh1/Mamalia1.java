/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contoh1;

import contoh1.Hewan1;

/**
 *
 * @author hibban mubarak
 */
public class Mamalia1 extends Hewan1{

    /**
     * @return the Habitat
     */
    protected String getHabitat() {
        return Habitat;
    }

    /**
     * @param Habitat the Habitat to set
     */
    protected void setHabitat(String Habitat) {
        this.Habitat = Habitat;
    }

    /**
     * @return the Caraberkembangbiak
     */
    protected String getCaraberkembangbiak() {
        return Caraberkembangbiak;
    }

    /**
     * @param Caraberkembangbiak the Caraberkembangbiak to set
     */
    protected void setCaraberkembangbiak(String Caraberkembangbiak) {
        this.Caraberkembangbiak = Caraberkembangbiak;
    }
    private String Habitat;
    private String Caraberkembangbiak;
    
            
//    public static void main(String[] args){
//       Hewan1 Mamalia = new Hewan1();
//       Mamalia.setTipemakan("herbivora,karnivora atau omnivora");
//       Mamalia.setBergerak("berjalan,melata atau berenang");
//       Mamalia.setReproduksi("melahirkan atau bertelur");     
}
//}