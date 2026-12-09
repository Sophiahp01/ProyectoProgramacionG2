/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 * Auditorio con capacidad para 50 personas, hay dos sesiones diarias:
 * sesión 1 a las 10am y sesión 2 a las 3pm
 * @author fapis
 */
public class Auditorio {
    private int capacidad=50;
    private int[] ocupacion=new int[2]; //inscritas en cada sesion
    
    public boolean sesionValida(int sesion){
        return sesion==1 || sesion==2;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getOcupacion(int sesion) {
        if (!sesionValida(sesion)) {
            return 0;
        }
        return ocupacion[sesion-1];
    }
    
    public int getDisponibles(int sesion){
        return capacidad-getOcupacion(sesion);
    }
    
    //No mas de 50 participantes por sesion
    public boolean reservar(int sesion, int cantidad) {
        if (!sesionValida(sesion) || cantidad < 1) {
            return false;
        }
        if (ocupacion[sesion - 1] + cantidad > capacidad) {
            return false;
        }
        ocupacion[sesion - 1] = ocupacion[sesion - 1] + cantidad;
        return true;
    }
    
    public boolean liberar(int sesion, int cantidad) {
        if (!sesionValida(sesion) || cantidad < 1 || cantidad > ocupacion[sesion - 1]) {
            return false;
        }
        ocupacion[sesion - 1] = ocupacion[sesion - 1] - cantidad;
        return true;
    }

    public String getNombreSesion(int sesion) {
        if (sesion == 1) {
            return "10:00 a. m.";
        } else if (sesion == 2) {
            return "3:00 p. m.";
        }
        return "Sesión no válida";
    }
    
    
    
    
    
    
    
    
    
}
