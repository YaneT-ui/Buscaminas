
package modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class JuegoTest {

    @Test
    public void tableroTieneDiezFilasYDiezColumnas() {
        Juego juego = new Juego();

        assertEquals(10, juego.getTablero().getFilas());
        assertEquals(10, juego.getTablero().getColumnas());
    }

    @Test
    public void casillaMarcadaPuedeDesmarcarse() {
        Juego juego = new Juego();

        juego.marcarCasilla(0, 0);

        assertTrue(juego.getTablero()
                .getCasilla(0, 0).estaMarcada());

        juego.marcarCasilla(0, 0);

        assertFalse(juego.getTablero()
                .getCasilla(0, 0).estaMarcada());
    }

    @Test
    public void descubrirCasillaMarcadaNoLaDescubre() {
        Juego juego = new Juego();

        juego.marcarCasilla(0, 0);
        juego.descubrirCasilla(0, 0);

        assertFalse(juego.getTablero()
                .getCasilla(0, 0).estaDescubierta());
    }
}
