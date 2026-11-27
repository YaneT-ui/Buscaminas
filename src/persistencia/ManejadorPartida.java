package persistencia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

import modelo.Juego;

public class ManejadorPartida {

    private static final String ARCHIVO = "partida.dat";

    public static void guardar(Juego juego) {

        try (ObjectOutputStream salida =
                new ObjectOutputStream(
                    new FileOutputStream(ARCHIVO))) {

            salida.writeObject(juego);

            System.out.println("¡Partida guardada correctamente!");

        } catch (IOException e) {
            System.out.println("Error al guardar la partida: "
                    + e.getMessage());
        }
    }

    public static Juego cargar() {

        try (ObjectInputStream entrada =
                new ObjectInputStream(
                    new FileInputStream(ARCHIVO))) {

            Juego juego = (Juego) entrada.readObject();

            System.out.println("¡Partida cargada correctamente!");

            return juego;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No se pudo cargar la partida: "
                    + e.getMessage());

            return null;
        }
    }

}