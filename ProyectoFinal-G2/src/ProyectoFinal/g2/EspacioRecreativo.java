/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 *
 * @author fapis
 */
public class EspacioRecreativo {
    private TipoRecreativo tipo;
    private int numero;
    private int capacidad;
    private int ocupacion;                        // jugadores reservados (canchas)
    private String[] turnos = new String[18];     // ID del empleado por turno (mesas)

    public EspacioRecreativo(TipoRecreativo tipo, int numero, int capacidad) {
        this.tipo = tipo;
        this.numero = numero;
        this.capacidad = capacidad;
        this.ocupacion = 0;
    }

    public boolean esMesa() {
        return tipo == TipoRecreativo.PingPong || tipo == TipoRecreativo.Billar;
    }

    public String obtenerNombre() {
        if (tipo == TipoRecreativo.PingPong) {
            return "Mesa de ping-pong #" + numero;
        } else if (tipo == TipoRecreativo.Billar) {
            return "Mesa de billar #" + numero;
        } else if (tipo == TipoRecreativo.Futbol) {
            return "Cancha de fútbol #" + numero;
        } else if (tipo == TipoRecreativo.Basket) {
            return "Cancha de baloncesto #" + numero;
        } else if (tipo == TipoRecreativo.Tenis) {
            return "Cancha de tenis #" + numero;
        }
        return "";
    }

    // Mesas: turnos del 1 al 18
    public boolean turnoValido(int turno) {
        return turno >= 1 && turno <= 18;
    }

    public boolean reservarTurno(int turno, String idEmpleado) {
        if (!esMesa() || !turnoValido(turno) || turnos[turno - 1] != null) {
            return false;
        }
        turnos[turno - 1] = idEmpleado;
        return true;
    }

    public boolean liberarTurno(int turno) {
        if (!esMesa() || !turnoValido(turno) || turnos[turno - 1] == null) {
            return false;
        }
        turnos[turno - 1] = null;
        return true;
    }

    public String getIdTurno(int turno) {
        if (!turnoValido(turno)) {
            return null;
        }
        return turnos[turno - 1];
    }

    public int contarTurnosLibres() {
        int libres = 0;
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i] == null) {
                libres++;
            }
        }
        return libres;
    }

    // Turno 1 = 9am, turno 2 = 9:30am, ..., turno 18 = 5:30pm
    public String obtenerEtiquetaTurno(int turno) {
        int inicio = (turno - 1) * 30;
        int hora = 9 + inicio / 60;
        int minutos = inicio % 60;
        String sufijo = " a. m.";
        int hora12 = hora;
        if (hora >= 12) {
            sufijo = " p. m.";
        }
        if (hora > 12) {
            hora12 = hora - 12;
        }
        String textoMinutos = "00";
        if (minutos == 30) {
            textoMinutos = "30";
        }
        return hora12 + ":" + textoMinutos + sufijo;
    }

    // Canchas: reserva por cantidad de jugadores
    public boolean reservarEspacios(int cantidad) {
        if (esMesa() || cantidad < 1 || ocupacion + cantidad > capacidad) {
            return false;
        }
        ocupacion = ocupacion + cantidad;
        return true;
    }

    public boolean liberarEspacios(int cantidad) {
        if (esMesa() || cantidad < 1 || cantidad > ocupacion) {
            return false;
        }
        ocupacion = ocupacion - cantidad;
        return true;
    }

    public int getDisponibles() {
        return capacidad - ocupacion;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getOcupacion() {
        return ocupacion;
    }

    public int getNumero() {
        return numero;
    }

    public TipoRecreativo getTipo() {
        return tipo;
    }
    
}
