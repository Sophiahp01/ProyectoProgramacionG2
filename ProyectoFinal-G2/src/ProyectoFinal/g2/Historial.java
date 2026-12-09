/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 * Historial de acciones realizadas en el sistema 
 * @author fapis
 */
public class Historial {
    private String[] acciones = new String[200];
    private int cantidad=0;
    private int totalRegistradas=0;
    
    public void registrar(String accion){
        if (cantidad == acciones.length) {
            for (int i = 0; i < cantidad-1; i++) {
                acciones[i]=acciones[i+1];
            }
            cantidad--;
        }
        totalRegistradas++;
        acciones[cantidad]="# " + totalRegistradas + " " + accion;
        cantidad++;
    }
    public String obtenerTexto(int maximo){
        if (cantidad==0) {
            return "Todavia no hay acciones registradas ";
        }
        String texto= "--- HISTORIAL DE ACCIONES (mas recientes primero)---\n";
        int mostradas=0;
        for (int i = cantidad -1; i >= 0 && mostradas < maximo; i++) {
            texto=texto+acciones[i]+ "\n";
            mostradas++;
        }
        return texto;
    }
    
    public int getCantidad(){
        return cantidad;
    }
    public String obtenerTodasLasAcciones() {
        if (cantidad == 0) {
            return "Todavia no hay acciones registradas";
        }
        String texto = "--- HISTORIAL DE ACCIONES (TODAS) ---\n";
        for (int i = 0; i < cantidad; i++) {
            texto = texto + acciones[i] + "\n";
        }
        return texto;
    }
}
