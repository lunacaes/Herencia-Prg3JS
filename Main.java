
import Clases.Automovil;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Luna Caes
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Automovil automovil1 = new Automovil(
            "2002-04-09", 
            "KS1STRAY8SF08CLHJ", 
            "SK25LHBI142568", 
            "Mazda", 
            "XR7", 
            30000
        );

        automovil1.mostrarDatos();
    }
}