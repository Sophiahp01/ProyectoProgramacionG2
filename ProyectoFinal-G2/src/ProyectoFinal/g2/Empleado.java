/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 *
 * @author fapis
 */
public class Empleado {
    private String id;
    private String nombre;
    private boolean esDirector;          // puede usar espacios de parqueo "D"
    private boolean tieneDiscapacidad;   // puede usar espacios de parqueo "E"

    // Constructor1: empleado regular
    public Empleado(String id, String nombre) {
        setId(id);
        setNombre(nombre);
        this.esDirector = false;
        this.tieneDiscapacidad = false;
    }

    // Constructor2: con todos los datos
    public Empleado(String id, String nombre, boolean esDirector, boolean tieneDiscapacidad) {
        setId(id);
        setNombre(nombre);
        this.esDirector = esDirector;
        this.tieneDiscapacidad = tieneDiscapacidad;
    }

    //Validacion: el ID no puede ser nulo ni vacío, devuelve true si se guardo
    public boolean setId(String id) {
        if (id == null || id.length() == 0) {
            return false;
        }
        this.id = id;
        return true;
    }

    // Validacion: el nombre no puede ser nulo ni vacio, devuelve true si se guardo
    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.length() == 0) {
            return false;
        }
        this.nombre = nombre;
        return true;
    }

    public void setEsDirector(boolean esDirector) {
        this.esDirector = esDirector;
    }

    public void setTieneDiscapacidad(boolean tieneDiscapacidad) {
        this.tieneDiscapacidad = tieneDiscapacidad;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean getEsDirector() {
        return esDirector;
    }

    public boolean getTieneDiscapacidad() {
        return tieneDiscapacidad;
    }

    // Devuelve la informacion del empleado, con validacion de que tenga datos completos
    public String obtenerInformacion() {
        if (id == null || nombre == null) {
            return "Empleado sin datos completos";
        }
        String info = "ID: " + id + " | Nombre: " + nombre;
        if (esDirector) {
            info = info + " | Director";
        }
        if (tieneDiscapacidad) {
            info = info + " | Requiere espacio accesible";
        }
        return info;
    }
       
}
    
