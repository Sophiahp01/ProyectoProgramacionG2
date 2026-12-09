/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 *
 * @author fapis
 */
public class SistemaEspacios {
    private Empleado[] empleados = new Empleado[50];
    private int cantEmpleados = 0;

    private SalaReunion[] salas = new SalaReunion[20];
    private int cantSalas = 0;

    private Cubiculo[] cubiculos = new Cubiculo[20];
    private int cantCubiculos = 0;

    private EspacioRecreativo[] recreativos = new EspacioRecreativo[20];
    private int cantRecreativos = 0;

    private Reserva[] reservas = new Reserva[200];
    private int cantReservas = 0;

    private Auditorio auditorio = new Auditorio();
    private Parqueo parqueo = new Parqueo();
    private Historial historial = new Historial();

    // Modulo 3: informacion pre-cargada
    public SistemaEspacios() {
        empleados[0] = new Empleado("E001", "Carlos Jiménez", true, false);
        empleados[1] = new Empleado("E002", "Laura Vargas", true, false);
        empleados[2] = new Empleado("E003", "María Solano", false, true);
        empleados[3] = new Empleado("E004", "José Rojas");
        empleados[4] = new Empleado("E005", "Andrea Mora");
        empleados[5] = new Empleado("E006", "Luis Campos");
        empleados[6] = new Empleado("E007", "Daniela Quesada");
        empleados[7] = new Empleado("E008", "Esteban Araya");
        empleados[8] = new Empleado("E009", "Sofía Chaves");
        empleados[9] = new Empleado("E010", "Diego Salazar");
        cantEmpleados = 10;

        // Dos salas de cada tamano
        salas[0] = new SalaReunion(1, 5);
        salas[1] = new SalaReunion(2, 5);
        salas[2] = new SalaReunion(3, 10);
        salas[3] = new SalaReunion(4, 10);
        salas[4] = new SalaReunion(5, 15);
        salas[5] = new SalaReunion(6, 15);
        salas[6] = new SalaReunion(7, 20);
        salas[7] = new SalaReunion(8, 20);
        cantSalas = 8;

        for (int i = 1; i <= 5; i++) {
            cubiculos[i - 1] = new Cubiculo(i);
        }
        cantCubiculos = 5;

        recreativos[0] = new EspacioRecreativo(TipoRecreativo.PingPong, 1, 2);
        recreativos[1] = new EspacioRecreativo(TipoRecreativo.PingPong, 2, 2);
        recreativos[2] = new EspacioRecreativo(TipoRecreativo.Billar, 1, 4);
        recreativos[3] = new EspacioRecreativo(TipoRecreativo.Futbol, 1, 12);
        recreativos[4] = new EspacioRecreativo(TipoRecreativo.Futbol, 2, 12);
        recreativos[5] = new EspacioRecreativo(TipoRecreativo.Basket, 1, 10);
        recreativos[6] = new EspacioRecreativo(TipoRecreativo.Tenis, 1, 2);
        recreativos[7] = new EspacioRecreativo(TipoRecreativo.Tenis, 2, 2);
        cantRecreativos = 8;
    }

    public Parqueo getParqueo() {
        return parqueo;
    }

    public Historial getHistorial() {
        return historial;
    }

    public int getCantReservas() {
        return cantReservas;
    }

    public int getCantRecreativos() {
        return cantRecreativos;
    }

    //Empleados

    public Empleado buscarEmpleado(String id) {
        if (id == null) {
            return null;
        }
        for (int i = 0; i < cantEmpleados; i++) {
            if (empleados[i].getId().equals(id)) {
                return empleados[i];
            }
        }
        return null;
    }

    // Se guarda el id pero se muestra el nombre
    public String obtenerNombre(String id) {
        if (id == null) {
            return "-";
        }
        if (id.equals("PRECARGADO")) {
            return "Reserva pre-cargada";
        }
        Empleado e = buscarEmpleado(id);
        if (e == null) {
            return "Desconocido";
        }
        return e.getNombre();
    }

    public String agregarEmpleado(String id, String nombre, boolean esDirector, boolean tieneDiscapacidad) {
        if (cantEmpleados >= empleados.length) {
            return "Se alcanzó el máximo de empleados.";
        }
        Empleado nuevo = new Empleado(id, nombre, esDirector, tieneDiscapacidad);
        if (nuevo.getId() == null || nuevo.getNombre() == null) {
            return "El ID y el nombre no pueden estar vacíos.";
        }
        if (buscarEmpleado(id) != null) {
            return "Ya existe un empleado con ese ID.";
        }
        empleados[cantEmpleados] = nuevo;
        cantEmpleados++;
        historial.registrar("Empleado agregado: " + nombre + " (" + id + ")");
        return null;
    }

    public String modificarNombreEmpleado(String id, String nuevoNombre) {
        Empleado e = buscarEmpleado(id);
        if (e == null) {
            return "El empleado no existe.";
        }
        if (!e.setNombre(nuevoNombre)) {
            return "El nombre no puede estar vacío.";
        }
        historial.registrar("Empleado modificado: " + id + " ahora se llama " + nuevoNombre);
        return null;
    }

    public String eliminarEmpleado(String id) {
        int pos = -1;
        for (int i = 0; i < cantEmpleados; i++) {
            if (empleados[i].getId().equals(id)) {
                pos = i;
            }
        }
        if (pos == -1) {
            return "El empleado no existe.";
        }
        for (int i = 0; i < cantReservas; i++) {
            if (reservas[i].getIdEmpleado().equals(id)) {
                return "No se puede eliminar: el empleado tiene reservas activas.";
            }
        }
        String nombre = empleados[pos].getNombre();
        for (int i = pos; i < cantEmpleados - 1; i++) {
            empleados[i] = empleados[i + 1];
        }
        empleados[cantEmpleados - 1] = null;
        cantEmpleados--;
        historial.registrar("Empleado eliminado: " + nombre + " (" + id + ")");
        return null;
    }

    public String listarEmpleadosTexto() {
        String texto = "--- EMPLEADOS ---\n";
        for (int i = 0; i < cantEmpleados; i++) {
            texto = texto + empleados[i].obtenerInformacion() + "\n";
        }
        return texto;
    }

    //Busquedas

    public SalaReunion buscarSala(int numero) {
        for (int i = 0; i < cantSalas; i++) {
            if (salas[i].getNumero() == numero) {
                return salas[i];
            }
        }
        return null;
    }

    public Cubiculo buscarCubiculo(int numero) {
        for (int i = 0; i < cantCubiculos; i++) {
            if (cubiculos[i].getNumero() == numero) {
                return cubiculos[i];
            }
        }
        return null;
    }

    private boolean reservasLlenas() {
        return cantReservas >= reservas.length;
    }

    private void guardarReserva(Reserva r) {
        reservas[cantReservas] = r;
        cantReservas++;
    }

    private void quitarReserva(int pos) {
        for (int i = pos; i < cantReservas - 1; i++) {
            reservas[i] = reservas[i + 1];
        }
        reservas[cantReservas - 1] = null;
        cantReservas--;
    }

    //Crear Reservas

    public String reservarParqueo(String idEmpleado, int nivel, int fila, int columna) {
        if (reservasLlenas()) {
            return "Se alcanzó el máximo de reservas.";
        }
        Empleado e = buscarEmpleado(idEmpleado);
        if (e == null) {
            return "El empleado no existe.";
        }
        String error = parqueo.asignarEspacio(nivel, fila, columna, e);
        if (error != null) {
            return error;
        }
        String espacio = parqueo.obtenerNombreEspacio(nivel, fila, columna);
        guardarReserva(new Reserva(e.getId(), "Parqueo", espacio, "Todo el día", 1, nivel, fila, columna));
        historial.registrar("Parqueo asignado: " + espacio + " a " + e.getNombre());
        return null;
    }

    public String reservarSala(String idEmpleado, int numeroSala, int cantidad) {
        if (reservasLlenas()) {
            return "Se alcanzó el máximo de reservas.";
        }
        Empleado e = buscarEmpleado(idEmpleado);
        if (e == null) {
            return "El empleado no existe.";
        }
        SalaReunion s = buscarSala(numeroSala);
        if (s == null) {
            return "La sala no existe.";
        }
        if (s.estaOcupada()) {
            return "La sala ya está reservada.";
        }
        if (!s.reservar(e.getId(), cantidad)) {
            return "La cantidad de personas debe estar entre 1 y " + s.getCapacidad() + ".";
        }
        String espacio = "Sala " + s.getNumero() + " (capacidad " + s.getCapacidad() + ")";
        guardarReserva(new Reserva(e.getId(), "Sala de reuniones", espacio, "Todo el día", cantidad, numeroSala, 0, 0));
        historial.registrar("Sala reservada: " + espacio + " por " + e.getNombre());
        return null;
    }

    public String reservarCubiculo(String idEmpleado, int numeroCubiculo, int hora) {
        if (reservasLlenas()) {
            return "Se alcanzó el máximo de reservas.";
        }
        Empleado e = buscarEmpleado(idEmpleado);
        if (e == null) {
            return "El empleado no existe.";
        }
        Cubiculo c = buscarCubiculo(numeroCubiculo);
        if (c == null) {
            return "El cubículo no existe.";
        }
        if (!c.horaValida(hora)) {
            return "La hora debe estar entre 9 y 17 (turnos de una hora, de 9 a. m. a 6 p. m.).";
        }
        if (!c.reservarHora(hora, e.getId())) {
            return "Esa hora ya está reservada.";
        }
        String espacio = "Cubículo " + c.getNumero();
        String horario = c.obtenerEtiquetaHora(hora) + " (1 hora)";
        guardarReserva(new Reserva(e.getId(), "Cubículo", espacio, horario, 1, numeroCubiculo, hora, 0));
        historial.registrar("Cubículo reservado: " + espacio + " a las " + horario + " por " + e.getNombre());
        return null;
    }

    public String reservarAuditorio(String idEmpleado, int sesion, int cantidad) {
        if (reservasLlenas()) {
            return "Se alcanzó el máximo de reservas.";
        }
        Empleado e = buscarEmpleado(idEmpleado);
        if (e == null) {
            return "El empleado no existe.";
        }
        if (!auditorio.sesionValida(sesion)) {
            return "La sesión debe ser 1 (10:00 a. m.) o 2 (3:00 p. m.).";
        }
        if (cantidad < 1) {
            return "La cantidad de asistentes debe ser al menos 1.";
        }
        if (!auditorio.reservar(sesion, cantidad)) {
            return "No hay espacio suficiente: quedan " + auditorio.getDisponibles(sesion) + " lugares en esa sesión.";
        }
        String horario = auditorio.getNombreSesion(sesion);
        guardarReserva(new Reserva(e.getId(), "Auditorio", "Auditorio", horario, cantidad, 0, sesion, 0));
        historial.registrar("Auditorio reservado: " + cantidad + " personas a las " + horario + " por " + e.getNombre());
        return null;
    }

    // numeroLista es la posición mostrada en pantalla (1, 2, 3...). Para mesas se usa 'turno';
    // para canchas se usa 'cantidad' de jugadores
    public String reservarRecreativo(String idEmpleado, int numeroLista, int turno, int cantidad) {
        if (reservasLlenas()) {
            return "Se alcanzó el máximo de reservas.";
        }
        Empleado e = buscarEmpleado(idEmpleado);
        if (e == null) {
            return "El empleado no existe.";
        }
        if (numeroLista < 1 || numeroLista > cantRecreativos) {
            return "El espacio recreativo no existe.";
        }
        int pos = numeroLista - 1;
        EspacioRecreativo r = recreativos[pos];
        String horario;
        int personas;
        if (r.esMesa()) {
            if (!r.turnoValido(turno)) {
                return "El turno debe estar entre 1 y 18.";
            }
            if (!r.reservarTurno(turno, e.getId())) {
                return "Ese turno ya está reservado.";
            }
            horario = r.obtenerEtiquetaTurno(turno) + " (30 min)";
            personas = 1;
        } else {
            if (!r.reservarEspacios(cantidad)) {
                return "No hay suficientes espacios: quedan " + r.getDisponibles() + " de " + r.getCapacidad() + ".";
            }
            horario = "Todo el día";
            personas = cantidad;
        }
        guardarReserva(new Reserva(e.getId(), "Recreación", r.obtenerNombre(), horario, personas, pos, turno, 0));
        historial.registrar("Recreación reservada: " + r.obtenerNombre() + " (" + horario + ") por " + e.getNombre());
        return null;
    }

    //Liberar

    //Libera la reserva numero 'numero' de la lista de reservas activas
    public String liberarReserva(int numero) {
        int pos = numero - 1;
        if (pos < 0 || pos >= cantReservas) {
            return "El número de reserva no es válido.";
        }
        Reserva r = reservas[pos];
        String tipo = r.getTipoEspacio();

        if (tipo.equals("Parqueo")) {
            parqueo.liberarEspacio(r.getIndice(), r.getDetalleA(), r.getDetalleB());
        } else if (tipo.equals("Sala de reuniones")) {
            SalaReunion s = buscarSala(r.getIndice());
            if (s != null) {
                s.liberar();
            }
        } else if (tipo.equals("Cubículo")) {
            Cubiculo c = buscarCubiculo(r.getIndice());
            if (c != null) {
                c.liberarHora(r.getDetalleA());
            }
        } else if (tipo.equals("Auditorio")) {
            auditorio.liberar(r.getDetalleA(), r.getCantidadPersonas());
        } else if (tipo.equals("Recreación")) {
            EspacioRecreativo rec = recreativos[r.getIndice()];
            if (rec.esMesa()) {
                rec.liberarTurno(r.getDetalleA());
            } else {
                rec.liberarEspacios(r.getCantidadPersonas());
            }
        }
        historial.registrar("Reserva liberada: " + tipo + " - " + r.getEspacio() + " (" + r.getHorario() + ")");
        quitarReserva(pos);
        return null;
    }

    // Libera un espacio del parqueo por su posicion (sirve tambien para los P pre-cargados)
    public String liberarParqueo(int nivel, int fila, int columna) {
        String error = parqueo.liberarEspacio(nivel, fila, columna);
        if (error != null) {
            return error;
        }
        for (int i = 0; i < cantReservas; i++) {
            Reserva r = reservas[i];
            if (r.getTipoEspacio().equals("Parqueo") && r.getIndice() == nivel
                    && r.getDetalleA() == fila && r.getDetalleB() == columna) {
                quitarReserva(i);
                break;
            }
        }
        historial.registrar("Parqueo liberado: " + parqueo.obtenerNombreEspacio(nivel, fila, columna));
        return null;
    }

    // Catalogo: Salas y Cubiculos 

    public String agregarSala(int capacidad) {
        if (cantSalas >= salas.length) {
            return "Se alcanzó el máximo de salas.";
        }
        int numero = 1;
        if (cantSalas > 0) {
            numero = salas[cantSalas - 1].getNumero() + 1;
        }
        SalaReunion nueva = new SalaReunion(numero, capacidad);
        if (nueva.getCapacidad() == 0) {
            return "La capacidad debe ser 5, 10, 15 o 20.";
        }
        salas[cantSalas] = nueva;
        cantSalas++;
        historial.registrar("Sala agregada: Sala " + numero + " (capacidad " + capacidad + ")");
        return null;
    }

    public String eliminarSala(int numero) {
        int pos = -1;
        for (int i = 0; i < cantSalas; i++) {
            if (salas[i].getNumero() == numero) {
                pos = i;
            }
        }
        if (pos == -1) {
            return "La sala no existe.";
        }
        if (salas[pos].estaOcupada()) {
            return "No se puede eliminar una sala reservada. Libérela primero.";
        }
        for (int i = pos; i < cantSalas - 1; i++) {
            salas[i] = salas[i + 1];
        }
        salas[cantSalas - 1] = null;
        cantSalas--;
        historial.registrar("Sala eliminada: Sala " + numero);
        return null;
    }

    public String modificarCapacidadSala(int numero, int nuevaCapacidad) {
        SalaReunion s = buscarSala(numero);
        if (s == null) {
            return "La sala no existe.";
        }
        if (s.estaOcupada()) {
            return "No se puede modificar una sala reservada. Libérela primero.";
        }
        if (!s.setCapacidad(nuevaCapacidad)) {
            return "La capacidad debe ser 5, 10, 15 o 20.";
        }
        historial.registrar("Sala modificada: Sala " + numero + " ahora tiene capacidad " + nuevaCapacidad);
        return null;
    }

    public String agregarCubiculo() {
        if (cantCubiculos >= cubiculos.length) {
            return "Se alcanzó el máximo de cubículos.";
        }
        int numero = 1;
        if (cantCubiculos > 0) {
            numero = cubiculos[cantCubiculos - 1].getNumero() + 1;
        }
        cubiculos[cantCubiculos] = new Cubiculo(numero);
        cantCubiculos++;
        historial.registrar("Cubículo agregado: Cubículo " + numero);
        return null;
    }

    public String eliminarCubiculo(int numero) {
        int pos = -1;
        for (int i = 0; i < cantCubiculos; i++) {
            if (cubiculos[i].getNumero() == numero) {
                pos = i;
            }
        }
        if (pos == -1) {
            return "El cubículo no existe.";
        }
        if (cubiculos[pos].tieneReservas()) {
            return "No se puede eliminar un cubículo con reservas. Libérelas primero.";
        }
        for (int i = pos; i < cantCubiculos - 1; i++) {
            cubiculos[i] = cubiculos[i + 1];
        }
        cubiculos[cantCubiculos - 1] = null;
        cantCubiculos--;
        historial.registrar("Cubículo eliminado: Cubículo " + numero);
        return null;
    }

    //Consultas

    public String listarSalasTexto() {
        String texto = "--- SALAS DE REUNIONES ---\n";
        if (cantSalas == 0) {
            texto = texto + "No hay salas registradas.\n";
        }
        for (int i = 0; i < cantSalas; i++) {
            SalaReunion s = salas[i];
            texto = texto + "Sala " + s.getNumero() + " (capacidad " + s.getCapacidad() + "): ";
            if (s.estaOcupada()) {
                texto = texto + "Reservada por " + obtenerNombre(s.getIdEmpleado())
                        + " (" + s.getCantidadPersonas() + " personas)\n";
            } else {
                texto = texto + "Disponible\n";
            }
        }
        return texto;
    }

    public String listarCubiculosTexto() {
        String texto = "--- CUBÍCULOS PRIVADOS (turnos de 1 hora, 9 a. m. a 6 p. m.) ---\n";
        if (cantCubiculos == 0) {
            texto = texto + "No hay cubículos registrados.\n";
        }
        for (int i = 0; i < cantCubiculos; i++) {
            Cubiculo c = cubiculos[i];
            String ocupadas = "";
            for (int h = 9; h <= 17; h++) {
                if (!c.estaLibre(h)) {
                    ocupadas = ocupadas + c.obtenerEtiquetaHora(h) + " (" + obtenerNombre(c.getIdEn(h)) + "), ";
                }
            }
            texto = texto + "Cubículo " + c.getNumero() + ": ";
            if (ocupadas.length() == 0) {
                texto = texto + "libre todo el día\n";
            } else {
                texto = texto + "ocupado a las " + ocupadas + "\n";
            }
        }
        return texto;
    }

    // Horario de un cubiculo, hora por hora
    public String obtenerHorasCubiculoTexto(int numero) {
        Cubiculo c = buscarCubiculo(numero);
        if (c == null) {
            return "El cubículo no existe.";
        }
        String texto = "Horario del cubículo " + numero + ":\n";
        for (int h = 9; h <= 17; h++) {
            texto = texto + h + " -> " + c.obtenerEtiquetaHora(h) + ": ";
            if (c.estaLibre(h)) {
                texto = texto + "Libre\n";
            } else {
                texto = texto + obtenerNombre(c.getIdEn(h)) + "\n";
            }
        }
        return texto;
    }

    public String listarAuditorioTexto() {
        String texto = "--- AUDITORIO (capacidad " + auditorio.getCapacidad() + " personas) ---\n";
        for (int s = 1; s <= 2; s++) {
            texto = texto + "Sesión " + s + " (" + auditorio.getNombreSesion(s) + "): "
                    + auditorio.getOcupacion(s) + " inscritos, "
                    + auditorio.getDisponibles(s) + " lugares disponibles\n";
        }
        return texto;
    }

    public String listarRecreativosTexto() {
        String texto = "--- ESPACIOS RECREATIVOS ---\n";
        for (int i = 0; i < cantRecreativos; i++) {
            EspacioRecreativo r = recreativos[i];
            texto = texto + (i + 1) + ". " + r.obtenerNombre() + ": ";
            if (r.esMesa()) {
                texto = texto + r.contarTurnosLibres() + " de 18 turnos de 30 min libres\n";
            } else {
                texto = texto + r.getOcupacion() + " de " + r.getCapacidad() + " jugadores reservados\n";
            }
        }
        return texto;
    }

    // Turnos de una mesa, uno por uno
    public String obtenerTurnosTexto(int numeroLista) {
        if (numeroLista < 1 || numeroLista > cantRecreativos) {
            return "El espacio recreativo no existe.";
        }
        EspacioRecreativo r = recreativos[numeroLista - 1];
        if (!r.esMesa()) {
            return "Las canchas no se reservan por turnos.";
        }
        String texto = "Turnos de " + r.obtenerNombre() + " (30 min):\n";
        for (int t = 1; t <= 18; t++) {
            texto = texto + t + " -> " + r.obtenerEtiquetaTurno(t) + ": ";
            if (r.getIdTurno(t) == null) {
                texto = texto + "Libre\n";
            } else {
                texto = texto + obtenerNombre(r.getIdTurno(t)) + "\n";
            }
        }
        return texto;
    }

    // Return true si el espacio de la lista es una mesa
    public boolean esMesa(int numeroLista) {
        if (numeroLista < 1 || numeroLista > cantRecreativos) {
            return false;
        }
        return recreativos[numeroLista - 1].esMesa();
    }

    public String listarReservasTexto() {
        String texto = "--- RESERVAS ACTIVAS ---\n";
        if (cantReservas == 0) {
            texto = texto + "No hay reservas activas.\n";
        }
        for (int i = 0; i < cantReservas; i++) {
            Reserva r = reservas[i];
            texto = texto + (i + 1) + ". " + r.obtenerInformacion(obtenerNombre(r.getIdEmpleado())) + "\n";
        }
        return texto;
    }

    public String consultarParqueo(int nivel, int fila, int columna) {
        String id = parqueo.obtenerIdEn(nivel, fila, columna);
        if (id == null) {
            return "El espacio está libre (o la posición no es válida).";
        }
        return "Ocupado por: " + obtenerNombre(id) + " (ID: " + id + ")";
    }


    public int getCantEmpleados() {
        return cantEmpleados;
    }

    public Empleado getEmpleado(int posicion) {
        return empleados[posicion];
    }

    public int getCantSalas() {
        return cantSalas;
    }

    public SalaReunion getSala(int posicion) {
        return salas[posicion];
    }

    public int getCantCubiculos() {
        return cantCubiculos;
    }

    public Cubiculo getCubiculo(int posicion) {
        return cubiculos[posicion];
    }

    public EspacioRecreativo getRecreativo(int posicion) {
        return recreativos[posicion];
    }

    public Auditorio getAuditorio() {
        return auditorio;
    }

    // Número (empezando en 1) de la reserva que coincide con el tipo, el indice y el detalleA
    // Si detalleA es negativo, no se compara, devuelve 0 si no existe
    public int buscarNumeroReserva(String tipo, int indice, int detalleA) {
        for (int i = 0; i < cantReservas; i++) {
            Reserva r = reservas[i];
            if (r.getTipoEspacio().equals(tipo) && r.getIndice() == indice
                    && (detalleA < 0 || r.getDetalleA() == detalleA)) {
                return i + 1;
            }
        }
        return 0;
    }

    public int contarReservasTipo(String tipo) {
        int total = 0;
        for (int i = 0; i < cantReservas; i++) {
            if (reservas[i].getTipoEspacio().equals(tipo)) {
                total++;
            }
        }
        return total;
    }

    public int obtenerNumeroReservaTipo(String tipo, int k) {
        int contador = 0;
        for (int i = 0; i < cantReservas; i++) {
            if (reservas[i].getTipoEspacio().equals(tipo)) {
                if (contador == k) {
                    return i + 1;
                }
                contador++;
            }
        }
        return 0;
    }

    public String obtenerTextoReserva(int numero) {
        if (numero < 1 || numero > cantReservas) {
            return "";
        }
        Reserva r = reservas[numero - 1];
        return numero + ". " + r.obtenerInformacion(obtenerNombre(r.getIdEmpleado()));
    }

    public String[] obtenerReservasArreglo() {
        String[] textos = new String[cantReservas];
        for (int i = 0; i < cantReservas; i++) {
            textos[i] = obtenerTextoReserva(i + 1);
        }
        return textos;
    }

    public String[] obtenerEmpleadosArreglo() {
        String[] textos = new String[cantEmpleados];
        for (int i = 0; i < cantEmpleados; i++) {
            textos[i] = empleados[i].obtenerInformacion();
        }
        return textos;
    }
    
}
