/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 *
 * @author fapis
 */
public class Reserva {
    private String idEmpleado;
    private String tipoEspacio;     
    private String espacio;         
    private String horario;         
    private int cantidadPersonas;

    // Datos internos para poder liberar el espacio correcto despues:
    //   Parqueo: indice = nivel,  detalleA = fila,   detalleB = columna
    //   Sala: indice = numero de sala
    //   Cubiculo: indice = numero de cubiculo, detalleA = hora
    //   Auditorio: detalleA = sesion (1 o 2)
    //   Recreacion: indice = posicion en el arreglo, detalleA = turno (mesas)
    private int indice;
    private int detalleA;
    private int detalleB;

    public Reserva(String idEmpleado, String tipoEspacio, String espacio, String horario,int cantidadPersonas, int indice, int detalleA, int detalleB) {
        this.idEmpleado = idEmpleado;
        this.tipoEspacio = tipoEspacio;
        this.espacio = espacio;
        this.horario = horario;
        this.cantidadPersonas = cantidadPersonas;
        this.indice = indice;
        this.detalleA = detalleA;
        this.detalleB = detalleB;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getTipoEspacio() {
        return tipoEspacio;
    }

    public String getEspacio() {
        return espacio;
    }

    public String getHorario() {
        return horario;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public int getIndice() {
        return indice;
    }

    public int getDetalleA() {
        return detalleA;
    }

    public int getDetalleB() {
        return detalleB;
    }

    // Recibe el nombre ya buscado, para mostrar el nombre y no el ID
    public String obtenerInformacion(String nombreEmpleado) {
        return nombreEmpleado + " (" + idEmpleado + ") | " + tipoEspacio + ": " + espacio
                + " | " + horario + " | " + cantidadPersonas + " persona(s)";
    }
}
