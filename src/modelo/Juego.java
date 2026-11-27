package modelo;

import java.io.Serializable;

public class Juego implements Serializable {

    private static final long serialVersionUID = 1L;

    private Tablero tablero;
    private boolean terminado;
    private boolean ganado;
    private int casillasDescubiertas;

    public Juego() {
        tablero = new Tablero();
        terminado = false;
        ganado = false;
        casillasDescubiertas = 0;
    }

    public void descubrirCasilla(int fila, int columna) {

        if (terminado) {
            return;
        }

        Casilla casilla = tablero.getCasilla(fila, columna);

        if (casilla.estaDescubierta()) {
            throw new CasillaYaDescubiertaException(
                "Esta casilla ya fue descubierta."
            );
        }

        if (casilla.estaMarcada()) {
            return;
        }

        casilla.setDescubierta(true);

        if (casilla.tieneMina()) {
            terminado = true;
            ganado = false;
            return;
        }

        casillasDescubiertas++;

        if (casilla.getMinasAlrededor() == 0) {
            descubrirVecinas(fila, columna);
        }

        if (casillasDescubiertas == 90) {
            terminado = true;
            ganado = true;
        }
    }

    private void descubrirVecinas(int fila, int columna) {

        for (int f = fila - 1; f <= fila + 1; f++) {
            for (int c = columna - 1; c <= columna + 1; c++) {

                if (f >= 0 && f < tablero.getFilas()
                        && c >= 0 && c < tablero.getColumnas()) {

                    Casilla vecina = tablero.getCasilla(f, c);

                    if (!vecina.estaDescubierta()
                            && !vecina.estaMarcada()) {
                        descubrirCasilla(f, c);
                    }
                }
            }
        }
    }

    public void marcarCasilla(int fila, int columna) {

        Casilla casilla = tablero.getCasilla(fila, columna);

        if (!casilla.estaDescubierta() && !terminado) {
            casilla.setMarcada(!casilla.estaMarcada());
        }
    }

    public Tablero getTablero() {
        return tablero;
    }

    public boolean estaTerminado() {
        return terminado;
    }

    public boolean haGanado() {
        return ganado;
    }
}