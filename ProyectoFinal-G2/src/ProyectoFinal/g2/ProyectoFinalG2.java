/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ProyectoFinal.g2;

/**
 * @author fapis
 */
public class ProyectoFinalG2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Inicializar clases del sistema
        SistemaEspacios sistema = new SistemaEspacios();

        //Inicializar Javaswing y mostrarla
        VentanaPrincipalJFrame ventana = new VentanaPrincipalJFrame(sistema);
        ventana.setVisible(true);
    }
    
}


