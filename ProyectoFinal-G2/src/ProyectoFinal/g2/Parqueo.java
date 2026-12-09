/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoFinal.g2;

/**
 *
 * @author fapis
 */
public class Parqueo {
    /**
     * Tipos de Parqueo 
     * P = ocupado, L = libre, D = directores, E = discapacitados
     */
// Matrices para los niveles 4x5
    private char[][] nivelS1 = {
        {'D', 'P', 'L', 'L', 'P'},
        {'L', 'L', 'L', 'L', 'L'},
        {'L', 'P', 'L', 'L', 'L'},
        {'E', 'E', 'E', 'L', 'D'}
    };
    
// 5x5
    private char[][] nivelS2 = {
        {'P', 'P', 'L', 'L', 'P'},
        {'L', 'D', 'L', 'L', 'L'},
        {'L', 'P', 'L', 'L', 'L'},
        {'L', 'L', 'L', 'L', 'P'},
        {'E', 'E', 'E', 'P', 'P'}
    }; 

    //6x5
    private char[][] nivelS3 = {
        {'P', 'P', 'L', 'L', 'P'},
        {'L', 'L', 'L', 'L', 'L'},
        {'L', 'P', 'L', 'L', 'L'},
        {'L', 'L', 'L', 'L', 'P'},
        {'P', 'P', 'D', 'P', 'P'},
        {'E', 'E', 'E', 'L', 'D'}
    };
    
    private char[][] tipoS1;
    private char[][] tipoS2;
    private char[][] tipoS3;
    
    private String[][] idS1;
    private String[][] idS2;
    private String[][] idS3;

    public Parqueo(){
        tipoS1 = crearTipos(nivelS1);
        tipoS2 = crearTipos(nivelS2);
        tipoS3 = crearTipos(nivelS3);
        idS1 = crearIds(nivelS1);
        idS2 = crearIds(nivelS2);
        idS3 = crearIds(nivelS3);
    }

     private char[][] crearTipos(char[][] estado) {
        char[][] tipos = new char[estado.length][estado[0].length];
        for (int i = 0; i < estado.length; i++) {
            for (int j = 0; j < estado[i].length; j++) {
                if (estado[i][j] == 'P') {
                    tipos[i][j] = 'L';
                } else {
                    tipos[i][j] = estado[i][j];
                }
            }
        }
        return tipos;
    }
    
    private String[][] crearIds(char[][] estado) {
        String[][] ids = new String[estado.length][estado[0].length];
        for (int i = 0; i < estado.length; i++) {
            for (int j = 0; j < estado[i].length; j++) {
                if (estado[i][j] == 'P') {
                    ids[i][j] = "PRECARGADO";
                }
            }
        }
        return ids;
    } 
    
     private char[][] obtenerEstado(int nivel) {
        if (nivel == 1) {
            return nivelS1;
        } else if (nivel == 2) {
            return nivelS2;
        } else if (nivel == 3) {
            return nivelS3;
        }
        return null;
    }
    
    private char[][] obtenerTipos(int nivel) {
        if (nivel == 1) {
            return tipoS1;
        } else if (nivel == 2) {
            return tipoS2;
        } else if (nivel == 3) {
            return tipoS3;
        }
        return null;
    }

    private String[][] obtenerIds(int nivel) {
        if (nivel == 1) {
            return idS1;
        } else if (nivel == 2) {
            return idS2;
        } else if (nivel == 3) {
            return idS3;
        }
        return null;
    }
    
    
    
    public String obtenerMatrizTexto(int nivel) {
        char[][] matriz;
        String nombreNivel = "";
        
        if (nivel == 1) {
            matriz = nivelS1;
            nombreNivel = "Nivel S1 (4x5)\n";
        } else if (nivel == 2) {
            matriz = nivelS2;
            nombreNivel = "Nivel S2 (5x5)\n";
        } else if (nivel == 3) {
            matriz = nivelS3;
            nombreNivel = "Nivel S3 (6x5)\n";
        } else {
            return "Nivel no valido";
        }

        nombreNivel = nombreNivel + "  | 1 | 2 | 3 | 4 | 5 |\n";

        char letraFila = 'A';
        for (int i = 0; i < matriz.length; i++) {
            nombreNivel = nombreNivel + letraFila + " | ";
            for (int j = 0; j < matriz[i].length; j++) {
                nombreNivel = nombreNivel + matriz[i][j] + " | ";
            }
            nombreNivel = nombreNivel + "\n";
            letraFila++;
        }
        nombreNivel=nombreNivel+"(P= Ocupado, L= Libre, D= Directores, E= Discapacitados)";
        return nombreNivel;
    }
     public String asignarEspacio(int nivel, int fila, int columna, Empleado empleado) {
        char[][] estado = obtenerEstado(nivel);
        if (estado == null) {
            return "Nivel no válido.";
        }
        if (fila < 1 || fila > estado.length || columna < 1 || columna > estado[0].length) {
            return "La posición no existe en ese nivel.";
        }
        int f = fila - 1;
        int c = columna - 1;
        char[][] tipos = obtenerTipos(nivel);
        String[][] ids = obtenerIds(nivel);

        if (estado[f][c] == 'P') {
            return "El espacio ya está ocupado.";
        }
        if (tipos[f][c] == 'D' && !empleado.getEsDirector()) {
            return "Este espacio está reservado exclusivamente para directores.";
        }
        if (tipos[f][c] == 'E' && !empleado.getTieneDiscapacidad()) {
            return "Este espacio está reservado para personas con discapacidad.";
        }
        estado[f][c] = 'P';
        ids[f][c] = empleado.getId();
        return null;
    }

    // Devuelve null si se liberó, o el texto del error
    public String liberarEspacio(int nivel, int fila, int columna) {
        char[][] estado = obtenerEstado(nivel);
        if (estado == null) {
            return "Nivel no válido.";
        }
        if (fila < 1 || fila > estado.length || columna < 1 || columna > estado[0].length) {
            return "La posición no existe en ese nivel.";
        }
        int f = fila - 1;
        int c = columna - 1;
        if (estado[f][c] != 'P') {
            return "El espacio ya está libre.";
        }
        estado[f][c] = obtenerTipos(nivel)[f][c];
        obtenerIds(nivel)[f][c] = null;
        return null;
    }

    // ID del que ocupa el espacio; null si está libre o la posición no existe
    public String obtenerIdEn(int nivel, int fila, int columna) {
        char[][] estado = obtenerEstado(nivel);
        if (estado == null) {
            return null;
        }
        if (fila < 1 || fila > estado.length || columna < 1 || columna > estado[0].length) {
            return null;
        }
        return obtenerIds(nivel)[fila - 1][columna - 1];
    }

    // Por ejemplo: nivel 1, fila 2, columna 3 -> "S1-B3"
    public String obtenerNombreEspacio(int nivel, int fila, int columna) {
        char letra = 'A';
        for (int i = 1; i < fila; i++) {
            letra++;
        }
        return "S" + nivel + "-" + letra + columna;
    }

    // ---------- Consultas para dibujar el parqueo en la ventana ----------

    public int obtenerFilas(int nivel) {
        char[][] estado = obtenerEstado(nivel);
        if (estado == null) {
            return 0;
        }
        return estado.length;
    }

    public int obtenerColumnas(int nivel) {
        char[][] estado = obtenerEstado(nivel);
        if (estado == null) {
            return 0;
        }
        return estado[0].length;
    }

    // Letra que representa el espacio (P, O, D o E). Fila y columna empiezan en 1.
    // Devuelve un espacio en blanco si la posición no existe.
    public char obtenerEstadoEn(int nivel, int fila, int columna) {
        char[][] estado = obtenerEstado(nivel);
        if (estado == null) {
            return ' ';
        }
        if (fila < 1 || fila > estado.length || columna < 1 || columna > estado[0].length) {
            return ' ';
        }
        return estado[fila - 1][columna - 1];
    }
      
}
