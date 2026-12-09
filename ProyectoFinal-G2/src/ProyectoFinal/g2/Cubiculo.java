/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 *
 * @author fapis
 */
public class Cubiculo {
    private int numero;
    private String[] horas=new String[9];
    
    public Cubiculo(int numero) {
        this.numero = numero;
    }

    public boolean horaValida(int hora) {
        return hora>= 9 && hora <= 17;
    }

    public boolean estaLibre(int hora) {
        return horaValida(hora) && horas[hora - 9] == null;
    }

    public boolean reservarHora(int hora, String idEmpleado) {
        if (!estaLibre(hora)) {
            return false;
        }
        horas[hora - 9] = idEmpleado;
        return true;
    }

    public boolean liberarHora(int hora) {
        if (!horaValida(hora) || horas[hora - 9] == null) {
            return false;
        }
        horas[hora - 9] = null;
        return true;
    }

    public String getIdEn(int hora) {
        if (!horaValida(hora)) {
            return null;
        }
        return horas[hora - 9];
    }

    public boolean tieneReservas() {
        for (int i = 0; i < horas.length; i++) {
            if (horas[i] != null) {
                return true;
            }
        }
        return false;
    }

    public String obtenerEtiquetaHora(int hora) {
        if (hora < 12) {
            return hora + ":00am";
        } else if (hora == 12) {
            return "12:00pm";
        } else {
            return (hora - 12) + ":00pm";
        }
    }

    public int getNumero() {
        return numero;
    }
}
