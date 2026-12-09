/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.Border;
/**
 *
 * @author fapis
 */
public class VentanaPrincipalJFrame extends JFrame {
    private SistemaEspacios sistema;
    private JTextArea areaSalida;

    // Paleta de colores del sistema
    private final Color COLOR_FONDO = new Color(244, 247, 252);
    private final Color COLOR_ENCABEZADO = new Color(29, 53, 87);
    private final Color COLOR_ACENTO = new Color(69, 123, 157);
    private final Color COLOR_BOTON = new Color(255, 255, 255);
    private final Color COLOR_BOTON_SALIR = new Color(198, 40, 40);
    private final Color COLOR_TEXTO_OSCURO = new Color(28, 37, 54);

    public VentanaPrincipalJFrame(SistemaEspacios sistema) {
        this.sistema = sistema;
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("Sistema de Administración de Espacios");
        setSize(900, 560);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(12, 12));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salirDelSistema();
            }
        });
    }

    private void inicializarComponentes() {
        // Encabezado superior
        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(COLOR_ENCABEZADO);
        panelEncabezado.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel lblTitulo = new JLabel("Sistema de Administración de Espacios");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 19));

        JLabel lblSubtitulo = new JLabel("Gestión de parqueo, salas, cubículos, auditorio, recreación y empleados");
        lblSubtitulo.setForeground(new Color(200, 220, 240));
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        panelEncabezado.add(lblTitulo, BorderLayout.NORTH);
        panelEncabezado.add(lblSubtitulo, BorderLayout.SOUTH);

        // Panel lateral izquierdo con botones
        JPanel panelModulos = new JPanel(new GridLayout(0, 1, 8, 8));
        panelModulos.setBackground(COLOR_FONDO);
        panelModulos.setPreferredSize(new Dimension(225, 0));
        panelModulos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 12, 12, 0),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(COLOR_ACENTO, 1, true),
                        "Módulos",
                        0,
                        0,
                        new Font("SansSerif", Font.BOLD, 12),
                        COLOR_ENCABEZADO
                )
        ));

        JButton btnParqueo = crearBoton("1. Parqueo", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnSalas = crearBoton("2. Salas de reuniones", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnCubiculos = crearBoton("3. Cubículos privados", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnAuditorio = crearBoton("4. Auditorio", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnRecreativos = crearBoton("5. Espacios recreativos", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnReservas = crearBoton("6. Reservas y liberar", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnEmpleados = crearBoton("7. Empleados", COLOR_BOTON, COLOR_TEXTO_OSCURO);
        JButton btnHistorial = crearBoton("8. Historial", new Color(225, 238, 248), COLOR_ENCABEZADO);
        JButton btnSalir = crearBoton("0. Salir", COLOR_BOTON_SALIR, Color.WHITE);

        panelModulos.add(btnParqueo);
        panelModulos.add(btnSalas);
        panelModulos.add(btnCubiculos);
        panelModulos.add(btnAuditorio);
        panelModulos.add(btnRecreativos);
        panelModulos.add(btnReservas);
        panelModulos.add(btnEmpleados);
        panelModulos.add(btnHistorial);
        panelModulos.add(btnSalir);

        // Área principal de resultados
        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setBackground(Color.WHITE);
        areaSalida.setForeground(COLOR_TEXTO_OSCURO);
        areaSalida.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaSalida.setMargin(new java.awt.Insets(12, 14, 12, 14));
        areaSalida.setText("¡Hola! Bienvenida al Sistema de Administración de Espacios.\n"
                + "-------------------------------------------------------------\n"
                + "Selecciona un módulo en el panel izquierdo para ver\n"
                + "la información, hacer reservas, liberar espacios o administrar.");

        JScrollPane scrollSalida = new JScrollPane(areaSalida);
        scrollSalida.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 0, 12, 12),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(COLOR_ACENTO, 1, true),
                        "Vista del sistema",
                        0,
                        0,
                        new Font("SansSerif", Font.BOLD, 12),
                        COLOR_ENCABEZADO
                )
        ));

        add(panelEncabezado, BorderLayout.NORTH);
        add(panelModulos, BorderLayout.WEST);
        add(scrollSalida, BorderLayout.CENTER);

        btnParqueo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesParqueo();
            }
        });

        btnSalas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesSalas();
            }
        });

        btnCubiculos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesCubiculos();
            }
        });

        btnAuditorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesAuditorio();
            }
        });

        btnRecreativos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesRecreativos();
            }
        });

        btnReservas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesReservas();
            }
        });

        btnEmpleados.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionesEmpleados();
            }
        });

        btnHistorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                areaSalida.setText(sistema.getHistorial().obtenerTodasLasAcciones());
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salirDelSistema();
            }
        });
    }

    private JButton crearBoton(String texto, Color fondo, Color textoColor) {
        JButton boton = new JButton(texto);
        boton.setBackground(fondo);
        boton.setForeground(textoColor);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        Border borde = BorderFactory.createLineBorder(new Color(185, 200, 220), 1, true);
        boton.setBorder(BorderFactory.createCompoundBorder(
                borde,
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        return boton;
    }

    private void salirDelSistema() {
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que desea salir del sistema?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            sistema.getHistorial().registrar("Salida del sistema");
            JOptionPane.showMessageDialog(this, "Saliendo del sistema. ¡Hasta pronto!");
            dispose();
            System.exit(0);
        }
    }

    private void mostrar(String texto) {
        JOptionPane.showMessageDialog(this, texto);
    }

    private int leerEntero(String mensaje) {
        String texto = JOptionPane.showInputDialog(this, mensaje);
        if (texto == null) {
            return 0;
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            mostrar("Debe digitar un número entero.");
            return -1;
        }
    }

    private String leerTexto(String mensaje) {
        return JOptionPane.showInputDialog(this, mensaje);
    }

    private void mostrarResultado(String error, String mensajeExito) {
        if (error == null) {
            mostrar(mensajeExito);
        } else {
            mostrar(error);
        }
    }

    private void accionesParqueo() {
        int op = leerEntero("--- PARQUEO ---\n"
                + "1. Ver Nivel S1 (4x5)\n"
                + "2. Ver Nivel S2 (5x5)\n"
                + "3. Ver Nivel S3 (6x5)\n"
                + "4. Asignar espacio\n"
                + "5. Liberar espacio\n"
                + "6. Consultar quién ocupa un espacio\n"
                + "Digite una opción:");

        if (op == 1 || op == 2 || op == 3) {
            areaSalida.setText(sistema.getParqueo().obtenerMatrizTexto(op));
        } else if (op == 4) {
            String id = leerTexto("ID del empleado:");
            if (id == null) {
                return;
            }
            int nivel = leerEntero("Nivel (1, 2 o 3):");
            if (nivel <= 0) {
                return;
            }
            areaSalida.setText(sistema.getParqueo().obtenerMatrizTexto(nivel));
            int fila = leerEntero("Fila (1 = A, 2 = B, 3 = C, ...):");
            if (fila <= 0) {
                return;
            }
            int col = leerEntero("Columna (1 a 5):");
            if (col <= 0) {
                return;
            }
            String error = sistema.reservarParqueo(id, nivel, fila, col);
            mostrarResultado(error, "Espacio asignado a " + sistema.obtenerNombre(id) + ": "
                    + sistema.getParqueo().obtenerNombreEspacio(nivel, fila, col));
            areaSalida.setText(sistema.getParqueo().obtenerMatrizTexto(nivel));
        } else if (op == 5) {
            int nivel = leerEntero("Nivel (1, 2 o 3):");
            if (nivel <= 0) {
                return;
            }
            areaSalida.setText(sistema.getParqueo().obtenerMatrizTexto(nivel));
            int fila = leerEntero("Fila (1 = A, 2 = B, 3 = C, ...):");
            if (fila <= 0) {
                return;
            }
            int col = leerEntero("Columna (1 a 5):");
            if (col <= 0) {
                return;
            }
            mostrarResultado(sistema.liberarParqueo(nivel, fila, col), "Espacio liberado.");
            areaSalida.setText(sistema.getParqueo().obtenerMatrizTexto(nivel));
        } else if (op == 6) {
            int nivel = leerEntero("Nivel (1, 2 o 3):");
            if (nivel <= 0) {
                return;
            }
            int fila = leerEntero("Fila (1 = A, 2 = B, 3 = C, ...):");
            if (fila <= 0) {
                return;
            }
            int col = leerEntero("Columna (1 a 5):");
            if (col <= 0) {
                return;
            }
            areaSalida.setText(sistema.consultarParqueo(nivel, fila, col));
        }
    }

    private void accionesSalas() {
        int op = leerEntero("--- SALAS DE REUNIONES ---\n"
                + "1. Ver salas\n"
                + "2. Reservar sala\n"
                + "3. Agregar sala\n"
                + "4. Eliminar sala\n"
                + "5. Modificar capacidad\n"
                + "Digite una opción:");

        if (op == 1) {
            areaSalida.setText(sistema.listarSalasTexto());
        } else if (op == 2) {
            String id = leerTexto("ID del empleado:");
            if (id == null) {
                return;
            }
            areaSalida.setText(sistema.listarSalasTexto());
            int num = leerEntero("Número de sala:");
            if (num <= 0) {
                return;
            }
            int cant = leerEntero("Cantidad de personas:");
            if (cant <= 0) {
                return;
            }
            mostrarResultado(sistema.reservarSala(id, num, cant),
                    "Sala reservada para " + sistema.obtenerNombre(id) + ".");
            areaSalida.setText(sistema.listarSalasTexto());
        } else if (op == 3) {
            int cap = leerEntero("Capacidad (5, 10, 15 o 20):");
            if (cap <= 0) {
                return;
            }
            mostrarResultado(sistema.agregarSala(cap), "Sala agregada.");
            areaSalida.setText(sistema.listarSalasTexto());
        } else if (op == 4) {
            areaSalida.setText(sistema.listarSalasTexto());
            int num = leerEntero("Número de sala a eliminar:");
            if (num <= 0) {
                return;
            }
            mostrarResultado(sistema.eliminarSala(num), "Sala eliminada.");
            areaSalida.setText(sistema.listarSalasTexto());
        } else if (op == 5) {
            areaSalida.setText(sistema.listarSalasTexto());
            int num = leerEntero("Número de sala a modificar:");
            if (num <= 0) {
                return;
            }
            int cap = leerEntero("Nueva capacidad (5, 10, 15 o 20):");
            if (cap <= 0) {
                return;
            }
            mostrarResultado(sistema.modificarCapacidadSala(num, cap), "Capacidad modificada.");
            areaSalida.setText(sistema.listarSalasTexto());
        }
    }

    private void accionesCubiculos() {
        int op = leerEntero("--- CUBÍCULOS PRIVADOS ---\n"
                + "1. Ver cubículos\n"
                + "2. Reservar hora\n"
                + "3. Agregar cubículo\n"
                + "4. Eliminar cubículo\n"
                + "Digite una opción:");

        if (op == 1) {
            areaSalida.setText(sistema.listarCubiculosTexto());
        } else if (op == 2) {
            String id = leerTexto("ID del empleado:");
            if (id == null) {
                return;
            }
            areaSalida.setText(sistema.listarCubiculosTexto());
            int num = leerEntero("Número de cubículo:");
            if (num <= 0) {
                return;
            }
            areaSalida.setText(sistema.obtenerHorasCubiculoTexto(num));
            int hora = leerEntero("Hora (9 a 17):");
            if (hora <= 0) {
                return;
            }
            mostrarResultado(sistema.reservarCubiculo(id, num, hora),
                    "Cubículo reservado para " + sistema.obtenerNombre(id) + ".");
            areaSalida.setText(sistema.obtenerHorasCubiculoTexto(num));
        } else if (op == 3) {
            mostrarResultado(sistema.agregarCubiculo(), "Cubículo agregado.");
            areaSalida.setText(sistema.listarCubiculosTexto());
        } else if (op == 4) {
            areaSalida.setText(sistema.listarCubiculosTexto());
            int num = leerEntero("Número de cubículo a eliminar:");
            if (num <= 0) {
                return;
            }
            mostrarResultado(sistema.eliminarCubiculo(num), "Cubículo eliminado.");
            areaSalida.setText(sistema.listarCubiculosTexto());
        }
    }

    private void accionesAuditorio() {
        int op = leerEntero("--- AUDITORIO ---\n"
                + "1. Ver ocupación de sesiones\n"
                + "2. Reservar lugares\n"
                + "Digite una opción:");

        if (op == 1) {
            areaSalida.setText(sistema.listarAuditorioTexto());
        } else if (op == 2) {
            String id = leerTexto("ID del empleado:");
            if (id == null) {
                return;
            }
            areaSalida.setText(sistema.listarAuditorioTexto());
            int sesion = leerEntero("Sesión (1 = 10:00 a. m., 2 = 3:00 p. m.):");
            if (sesion <= 0) {
                return;
            }
            int cant = leerEntero("Cantidad de asistentes:");
            if (cant <= 0) {
                return;
            }
            mostrarResultado(sistema.reservarAuditorio(id, sesion, cant), "Lugares reservados en el auditorio.");
            areaSalida.setText(sistema.listarAuditorioTexto());
        }
    }

    private void accionesRecreativos() {
        int op = leerEntero("--- ESPACIOS RECREATIVOS ---\n"
                + "1. Ver espacios recreativos\n"
                + "2. Reservar espacio recreativo\n"
                + "Digite una opción:");

        if (op == 1) {
            areaSalida.setText(sistema.listarRecreativosTexto());
        } else if (op == 2) {
            String id = leerTexto("ID del empleado:");
            if (id == null) {
                return;
            }
            areaSalida.setText(sistema.listarRecreativosTexto());
            int num = leerEntero("Número del espacio en la lista:");
            if (num <= 0) {
                return;
            }
            int turno = 0;
            int cant = 1;
            if (sistema.esMesa(num)) {
                areaSalida.setText(sistema.obtenerTurnosTexto(num));
                turno = leerEntero("Turno (1 a 18):");
                if (turno <= 0) {
                    return;
                }
            } else {
                cant = leerEntero("Cantidad de jugadores:");
                if (cant <= 0) {
                    return;
                }
            }
            mostrarResultado(sistema.reservarRecreativo(id, num, turno, cant),
                    "Reserva realizada para " + sistema.obtenerNombre(id) + ".");
            areaSalida.setText(sistema.listarRecreativosTexto());
        }
    }

    private void accionesReservas() {
        int op = leerEntero("--- RESERVAS ACTIVAS ---\n"
                + "1. Ver reservas activas\n"
                + "2. Liberar una reserva\n"
                + "Digite una opción:");

        if (op == 1) {
            areaSalida.setText(sistema.listarReservasTexto());
        } else if (op == 2) {
            if (sistema.getCantReservas() == 0) {
                mostrar("No hay reservas activas para liberar.");
                return;
            }
            areaSalida.setText(sistema.listarReservasTexto());
            int num = leerEntero("Número de reserva a liberar:");
            if (num <= 0) {
                return;
            }
            mostrarResultado(sistema.liberarReserva(num), "Reserva liberada.");
            areaSalida.setText(sistema.listarReservasTexto());
        }
    }

    private void accionesEmpleados() {
        int op = leerEntero("--- EMPLEADOS ---\n"
                + "1. Ver empleados\n"
                + "2. Agregar empleado\n"
                + "3. Modificar nombre\n"
                + "4. Eliminar empleado\n"
                + "Digite una opción:");

        if (op == 1) {
            areaSalida.setText(sistema.listarEmpleadosTexto());
        } else if (op == 2) {
            String id = leerTexto("ID del nuevo empleado:");
            if (id == null) {
                return;
            }
            String nombre = leerTexto("Nombre del empleado:");
            if (nombre == null) {
                return;
            }
            boolean director = JOptionPane.showConfirmDialog(this, "¿Es director?") == JOptionPane.YES_OPTION;
            boolean discapacidad = JOptionPane.showConfirmDialog(this,
                    "¿Requiere espacio de parqueo para personas con discapacidad?") == JOptionPane.YES_OPTION;
            mostrarResultado(sistema.agregarEmpleado(id, nombre, director, discapacidad), "Empleado agregado.");
            areaSalida.setText(sistema.listarEmpleadosTexto());
        } else if (op == 3) {
            areaSalida.setText(sistema.listarEmpleadosTexto());
            String id = leerTexto("ID del empleado a modificar:");
            if (id == null) {
                return;
            }
            String nombre = leerTexto("Nuevo nombre:");
            if (nombre == null) {
                return;
            }
            mostrarResultado(sistema.modificarNombreEmpleado(id, nombre), "Empleado modificado.");
            areaSalida.setText(sistema.listarEmpleadosTexto());
        } else if (op == 4) {
            areaSalida.setText(sistema.listarEmpleadosTexto());
            String id = leerTexto("ID del empleado a eliminar:");
            if (id == null) {
                return;
            }
            mostrarResultado(sistema.eliminarEmpleado(id), "Empleado eliminado.");
            areaSalida.setText(sistema.listarEmpleadosTexto());
        }
    }
}
