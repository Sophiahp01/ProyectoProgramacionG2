/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 * Sala de reuniones de 5, 10, 15, o 20 espacios
 * @author fapis
 */
public class SalaReunion {
    private int numero;
    private int capacidad;
    private String idEmpleado;
    private int cantidadPersonas;

    public SalaReunion(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = 0;
        setCapacidad(capacidad);
        
    }
    
    public boolean setCapacidad(int capacidad){
        if (capacidad != 5 && capacidad !=10 && capacidad !=15 && capacidad !=20 ) {
            return false;
        }
        if (estaOcupada()) {
            return false;
        }
        this.capacidad=capacidad;
        return true;
    }
    
    public boolean estaOcupada(){
        return idEmpleado !=null;
    }
    
    // Reserva la ssla para un grupo de personas 
    public boolean reservar(String idEmpleado, int cantidad){
        if (estaOcupada()) {
            return false;
        }
        if (cantidad < 1 || cantidad>capacidad) {
            return false;
        }
        this.idEmpleado=idEmpleado;
        this.cantidadPersonas=cantidad;
        return true;
    }
    
    public void liberar(){
        idEmpleado=null;
        cantidadPersonas=0;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }
    
}
