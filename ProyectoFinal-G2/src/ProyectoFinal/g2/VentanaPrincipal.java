/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;  

import javax.swing.JOptionPane;

/**
 *
 * @author fapis
 */
public class VentanaPrincipal {
    private SistemaEspacios sistema = new SistemaEspacios();
    
    private void mostrar(String texto) {
        JOptionPane.showMessageDialog(null, texto);
    }

    // Devuelve el nimero digitado. Devuelve 0 si la persona cancela y -1 si lo digitado no es un numero
    private int leerEntero(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);
        if (texto == null) {
            return 0;
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            mostrar("Debe digitar un número entero.");
            return -1;
        }
    }

    // Devuelve null si la persona cancela
    private String leerTexto(String mensaje) {
        return JOptionPane.showInputDialog(null, mensaje);
    }

    // Muestra el resultado de una operacion: null significa que salio bien
    private void mostrarResultado(String error, String mensajeExito) {
        if (error == null) {
            mostrar(mensajeExito);
        } else {
            mostrar(error);
        }
    }

    public void mostrarMenu() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- SISTEMA DE ADMINISTRACION DE ESPACIOS ---\n"
                    + "1. Parqueo\n"
                    + "2. Salas de reuniones\n"
                    + "3. Cubículos privados\n"
                    + "4. Auditorio\n"
                    + "5. Espacios recreativos\n"
                    + "6. Reservas activas y disponibilidad\n"
                    + "7. Empleados\n"
                    + "8. Historial de acciones\n"
                    + "0. Salir\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    menuParqueo();
                    break;
                case 2:
                    menuSalas();
                    break;
                case 3:
                    menuCubiculos();
                    break;
                case 4:
                    menuAuditorio();
                    break;
                case 5:
                    menuRecreativos();
                    break;
                case 6:
                    menuReservas();
                    break;
                case 7:
                    menuEmpleados();
                    break;
                case 8:
                    mostrar(sistema.getHistorial().obtenerTexto(25));
                    break;
                case 0:
                    mostrar("Saliendo del sistema.");
                    break;
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void menuParqueo() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- PARQUEO ---\n"
                    + "1. Ver Nivel S1 (4x5)\n"
                    + "2. Ver Nivel S2 (5x5)\n"
                    + "3. Ver Nivel S3 (6x5)\n"
                    + "4. Asignar un espacio\n"
                    + "5. Liberar un espacio\n"
                    + "6. Consultar quién ocupa un espacio\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                case 2:
                case 3:
                    mostrar(sistema.getParqueo().obtenerMatrizTexto(opcion));
                    break;
                case 4:
                    asignarParqueo();
                    break;
                case 5:
                    liberarParqueo();
                    break;
                case 6:
                    consultarParqueo();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void asignarParqueo() {
        String id = leerTexto("ID del empleado:");
        if (id == null) {
            return;
        }
        int nivel = leerEntero("Nivel (1, 2 o 3):");
        if (nivel <= 0) {
            return;
        }
        mostrar(sistema.getParqueo().obtenerMatrizTexto(nivel));
        int fila = leerEntero("Fila (1 = A, 2 = B, 3 = C, ...):");
        if (fila <= 0) {
            return;
        }
        int columna = leerEntero("Columna (1 a 5):");
        if (columna <= 0) {
            return;
        }
        String error = sistema.reservarParqueo(id, nivel, fila, columna);
        mostrarResultado(error, "Espacio asignado a " + sistema.obtenerNombre(id) + ": "
                + sistema.getParqueo().obtenerNombreEspacio(nivel, fila, columna));
    }

    private void liberarParqueo() {
        int nivel = leerEntero("Nivel (1, 2 o 3):");
        if (nivel <= 0) {
            return;
        }
        mostrar(sistema.getParqueo().obtenerMatrizTexto(nivel));
        int fila = leerEntero("Fila (1 = A, 2 = B, 3 = C, ...):");
        if (fila <= 0) {
            return;
        }
        int columna = leerEntero("Columna (1 a 5):");
        if (columna <= 0) {
            return;
        }
        mostrarResultado(sistema.liberarParqueo(nivel, fila, columna), "Espacio liberado.");
    }

    private void consultarParqueo() {
        int nivel = leerEntero("Nivel (1, 2 o 3):");
        if (nivel <= 0) {
            return;
        }
        int fila = leerEntero("Fila (1 = A, 2 = B, 3 = C, ...):");
        if (fila <= 0) {
            return;
        }
        int columna = leerEntero("Columna (1 a 5):");
        if (columna <= 0) {
            return;
        }
        mostrar(sistema.consultarParqueo(nivel, fila, columna));
    }


    private void menuSalas() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- SALAS DE REUNIONES ---\n"
                    + "1. Ver salas disponibles y reservadas\n"
                    + "2. Reservar una sala\n"
                    + "3. Liberar una reserva\n"
                    + "4. Agregar una sala\n"
                    + "5. Eliminar una sala\n"
                    + "6. Modificar la capacidad de una sala\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    mostrar(sistema.listarSalasTexto());
                    break;
                case 2:
                    reservarSala();
                    break;
                case 3:
                    liberarReserva();
                    break;
                case 4:
                    agregarSala();
                    break;
                case 5:
                    eliminarSala();
                    break;
                case 6:
                    modificarSala();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void reservarSala() {
        String id = leerTexto("ID del empleado:");
        if (id == null) {
            return;
        }
        mostrar(sistema.listarSalasTexto());
        int numero = leerEntero("Número de sala:");
        if (numero <= 0) {
            return;
        }
        int cantidad = leerEntero("Cantidad de personas:");
        if (cantidad <= 0) {
            return;
        }
        mostrarResultado(sistema.reservarSala(id, numero, cantidad),
                "Sala reservada para " + sistema.obtenerNombre(id) + ".");
    }

    private void agregarSala() {
        int capacidad = leerEntero("Capacidad de la nueva sala (5, 10, 15 o 20):");
        if (capacidad <= 0) {
            return;
        }
        mostrarResultado(sistema.agregarSala(capacidad), "Sala agregada.");
    }

    private void eliminarSala() {
        mostrar(sistema.listarSalasTexto());
        int numero = leerEntero("Número de la sala a eliminar:");
        if (numero <= 0) {
            return;
        }
        mostrarResultado(sistema.eliminarSala(numero), "Sala eliminada.");
    }

    private void modificarSala() {
        mostrar(sistema.listarSalasTexto());
        int numero = leerEntero("Número de la sala a modificar:");
        if (numero <= 0) {
            return;
        }
        int capacidad = leerEntero("Nueva capacidad (5, 10, 15 o 20):");
        if (capacidad <= 0) {
            return;
        }
        mostrarResultado(sistema.modificarCapacidadSala(numero, capacidad), "Capacidad modificada.");
    }


    private void menuCubiculos() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- CUBÍCULOS PRIVADOS ---\n"
                    + "1. Ver cubículos y sus horas reservadas\n"
                    + "2. Reservar una hora\n"
                    + "3. Liberar una reserva\n"
                    + "4. Agregar un cubículo\n"
                    + "5. Eliminar un cubículo\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    mostrar(sistema.listarCubiculosTexto());
                    break;
                case 2:
                    reservarCubiculo();
                    break;
                case 3:
                    liberarReserva();
                    break;
                case 4:
                    mostrarResultado(sistema.agregarCubiculo(), "Cubículo agregado.");
                    break;
                case 5:
                    eliminarCubiculo();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void reservarCubiculo() {
        String id = leerTexto("ID del empleado:");
        if (id == null) {
            return;
        }
        mostrar(sistema.listarCubiculosTexto());
        int numero = leerEntero("Número de cubículo:");
        if (numero <= 0) {
            return;
        }
        mostrar(sistema.obtenerHorasCubiculoTexto(numero));
        int hora = leerEntero("Hora a reservar (9 a 17, es decir, 9 a. m. a 5 p. m.):");
        if (hora <= 0) {
            return;
        }
        mostrarResultado(sistema.reservarCubiculo(id, numero, hora),
                "Cubículo reservado para " + sistema.obtenerNombre(id) + ".");
    }

    private void eliminarCubiculo() {
        mostrar(sistema.listarCubiculosTexto());
        int numero = leerEntero("Número del cubículo a eliminar:");
        if (numero <= 0) {
            return;
        }
        mostrarResultado(sistema.eliminarCubiculo(numero), "Cubículo eliminado.");
    }


    private void menuAuditorio() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- AUDITORIO ---\n"
                    + "1. Ver ocupación de las sesiones\n"
                    + "2. Reservar lugares\n"
                    + "3. Liberar una reserva\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    mostrar(sistema.listarAuditorioTexto());
                    break;
                case 2:
                    reservarAuditorio();
                    break;
                case 3:
                    liberarReserva();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void reservarAuditorio() {
        String id = leerTexto("ID del empleado:");
        if (id == null) {
            return;
        }
        mostrar(sistema.listarAuditorioTexto());
        int sesion = leerEntero("Sesión (1 = 10:00 a. m., 2 = 3:00 p. m.):");
        if (sesion <= 0) {
            return;
        }
        int cantidad = leerEntero("Cantidad de asistentes:");
        if (cantidad <= 0) {
            return;
        }
        mostrarResultado(sistema.reservarAuditorio(id, sesion, cantidad), "Lugares reservados en el auditorio.");
    }


    private void menuRecreativos() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- ESPACIOS RECREATIVOS ---\n"
                    + "1. Ver espacios recreativos\n"
                    + "2. Reservar (mesa por turno de 30 min o cancha por jugadores)\n"
                    + "3. Liberar una reserva\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    mostrar(sistema.listarRecreativosTexto());
                    break;
                case 2:
                    reservarRecreativo();
                    break;
                case 3:
                    liberarReserva();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void reservarRecreativo() {
        String id = leerTexto("ID del empleado:");
        if (id == null) {
            return;
        }
        mostrar(sistema.listarRecreativosTexto());
        int numero = leerEntero("Número del espacio recreativo (de la lista):");
        if (numero <= 0) {
            return;
        }
        int turno = 0;
        int cantidad = 1;
        if (sistema.esMesa(numero)) {
            mostrar(sistema.obtenerTurnosTexto(numero));
            turno = leerEntero("Número de turno (1 a 18):");
            if (turno <= 0) {
                return;
            }
        } else {
            cantidad = leerEntero("Cantidad de jugadores:");
            if (cantidad <= 0) {
                return;
            }
        }
        mostrarResultado(sistema.reservarRecreativo(id, numero, turno, cantidad),
                "Reserva realizada para " + sistema.obtenerNombre(id) + ".");
    }


    private void menuReservas() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- RESERVAS Y DISPONIBILIDAD ---\n"
                    + "1. Ver todas las reservas activas\n"
                    + "2. Ver salas disponibles y reservas activas\n"
                    + "3. Liberar una reserva\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    mostrar(sistema.listarReservasTexto());
                    break;
                case 2:
                    mostrar(sistema.listarSalasTexto() + "\n" + sistema.listarReservasTexto());
                    break;
                case 3:
                    liberarReserva();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    // Sirve para liberar cualquier tipo de reserva (parqueo, sala, cubiculo, auditorio o recreacion)
    private void liberarReserva() {
        if (sistema.getCantReservas() == 0) {
            mostrar("No hay reservas activas para liberar.");
            return;
        }
        mostrar(sistema.listarReservasTexto());
        int numero = leerEntero("Número de la reserva a liberar:");
        if (numero <= 0) {
            return;
        }
        mostrarResultado(sistema.liberarReserva(numero), "Reserva liberada.");
    }


    private void menuEmpleados() {
        int opcion = -1;
        do {
            opcion = leerEntero("--- EMPLEADOS ---\n"
                    + "1. Ver empleados\n"
                    + "2. Agregar un empleado\n"
                    + "3. Modificar el nombre de un empleado\n"
                    + "4. Eliminar un empleado\n"
                    + "0. Volver\n"
                    + "Digite una opcion:");

            switch (opcion) {
                case 1:
                    mostrar(sistema.listarEmpleadosTexto());
                    break;
                case 2:
                    agregarEmpleado();
                    break;
                case 3:
                    modificarEmpleado();
                    break;
                case 4:
                    eliminarEmpleado();
                    break;
                case 0:
                case -1:
                    break;
                default:
                    mostrar("Opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void agregarEmpleado() {
        String id = leerTexto("ID del nuevo empleado:");
        if (id == null) {
            return;
        }
        String nombre = leerTexto("Nombre del empleado:");
        if (nombre == null) {
            return;
        }
        boolean director = JOptionPane.showConfirmDialog(null, "¿Es director?") == JOptionPane.YES_OPTION;
        boolean discapacidad = JOptionPane.showConfirmDialog(null,
                "¿Requiere espacio de parqueo para personas con discapacidad?") == JOptionPane.YES_OPTION;
        mostrarResultado(sistema.agregarEmpleado(id, nombre, director, discapacidad), "Empleado agregado.");
    }

    private void modificarEmpleado() {
        mostrar(sistema.listarEmpleadosTexto());
        String id = leerTexto("ID del empleado a modificar:");
        if (id == null) {
            return;
        }
        String nombre = leerTexto("Nuevo nombre:");
        if (nombre == null) {
            return;
        }
        mostrarResultado(sistema.modificarNombreEmpleado(id, nombre), "Empleado modificado.");
    }

    private void eliminarEmpleado() {
        mostrar(sistema.listarEmpleadosTexto());
        String id = leerTexto("ID del empleado a eliminar:");
        if (id == null) {
            return;
        }
        mostrarResultado(sistema.eliminarEmpleado(id), "Empleado eliminado.");
    }
}
