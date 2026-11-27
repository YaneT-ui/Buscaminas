package modelo;

import java.io.Serializable;

public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final int FILAS = 10;
    private static final int COLUMNAS = 10;
    private static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;

    public Tablero() {
        casillas = new Casilla[FILAS][COLUMNAS];

        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                casillas[fila][columna] = new Casilla();
            }
        }

        colocarMinas();
        contarMinasAlrededor();
    }

    private void colocarMinas() {
        int minasColocadas = 0;

        while (minasColocadas < TOTAL_MINAS) {
            int fila = (int) (Math.random() * FILAS);
            int columna = (int) (Math.random() * COLUMNAS);

            if (!casillas[fila][columna].tieneMina()) {
                casillas[fila][columna].setTieneMina(true);
                minasColocadas++;
            }
        }
    }

    private void contarMinasAlrededor() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {

                if (!casillas[fila][columna].tieneMina()) {
                    int contador = 0;

                    for (int f = fila - 1; f <= fila + 1; f++) {
                        for (int c = columna - 1; c <= columna + 1; c++) {

                            if (f >= 0 && f < FILAS &&
                                c >= 0 && c < COLUMNAS) {

                                if (casillas[f][c].tieneMina()) {
                                    contador++;
                                }
                            }
                        }
                    }

                    casillas[fila][columna].setMinasAlrededor(contador);
                }
            }
        }
    }

    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }
}