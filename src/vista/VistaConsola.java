package vista;

import modelo.Casilla;
import modelo.Tablero;

public class VistaConsola {

    public void mostrarTablero(Tablero tablero) {
        mostrarTablero(tablero, false);
    }

    public void mostrarTableroCompleto(Tablero tablero) {
        mostrarTablero(tablero, true);
    }

    private void mostrarTablero(Tablero tablero, boolean revelarMinas) {

        System.out.print("   ");

        for (int columna = 0; columna < tablero.getColumnas(); columna++) {
            System.out.print(columna + " ");
        }

        System.out.println();

        for (int fila = 0; fila < tablero.getFilas(); fila++) {

            System.out.print((char) ('A' + fila) + "  ");

            for (int columna = 0; columna < tablero.getColumnas(); columna++) {

                Casilla casilla = tablero.getCasilla(fila, columna);

                if (revelarMinas && casilla.tieneMina()) {
                    System.out.print("* ");
                } else if (casilla.estaMarcada()) {
                    System.out.print("F ");
                } else if (!casilla.estaDescubierta()) {
                    System.out.print("# ");
                } else if (casilla.getMinasAlrededor() == 0) {
                    System.out.print("- ");
                } else {
                    System.out.print(casilla.getMinasAlrededor() + " ");
                }
            }

            System.out.println();
        }
    }
}