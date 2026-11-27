package controlador;

import java.util.InputMismatchException;
import java.util.Scanner;

import modelo.Juego;
import modelo.CasillaYaDescubiertaException;
import vista.VistaConsola;
import persistencia.ManejadorPartida;

public class ControladorJuego {

    private Juego juego;
    private VistaConsola vista;
    private Scanner teclado;

    public ControladorJuego() {
        juego = new Juego();
        vista = new VistaConsola();
        teclado = new Scanner(System.in);
    }

    public void iniciar() {

        System.out.println("¡BIENVENIDO A BUSCAMINAS!");

        while (!juego.estaTerminado()) {

            vista.mostrarTablero(juego.getTablero());

            try {
                System.out.println("\n1. Descubrir casilla");
                System.out.println("2. Marcar o desmarcar mina");
                System.out.println("3. Guardar partida");
                System.out.println("4. Cargar partida");
                System.out.println("5. Salir del juego");
                System.out.print("Elige una opcion: ");

                int opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 5) {
                    System.out.println("¡Hasta pronto!");
                    return;
                }

                if (opcion == 3) {
                    ManejadorPartida.guardar(juego);
                    continue;
                }

                if (opcion == 4) {
                    Juego partidaCargada = ManejadorPartida.cargar();

                    if (partidaCargada != null) {
                        juego = partidaCargada;
                    }

                    continue;
                }

                if (opcion != 1 && opcion != 2) {
                    System.out.println("Opcion no valida.");
                    continue;
                }

                System.out.print("Ingresa la coordenada (ejemplo A5): ");
                String coordenada = teclado.nextLine().toUpperCase();

                if (coordenada.length() != 2) {
                    System.out.println("Coordenada incorrecta.");
                    continue;
                }

                int fila = coordenada.charAt(0) - 'A';
                int columna = Character.getNumericValue(
                    coordenada.charAt(1));

                if (fila < 0 || fila >= 10 ||
                    columna < 0 || columna >= 10) {
                    System.out.println("Coordenada fuera del tablero.");
                    continue;
                }

                if (opcion == 1) {
                    juego.descubrirCasilla(fila, columna);
                } else {
                    juego.marcarCasilla(fila, columna);
                }

            } catch (CasillaYaDescubiertaException e) {
                System.out.println(e.getMessage());

            } catch (InputMismatchException e) {
                System.out.println("Debes ingresar un numero.");
                teclado.nextLine();

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Coordenada fuera del tablero.");
            }
        }

        if (juego.haGanado()) {
            vista.mostrarTablero(juego.getTablero());
            System.out.println("¡FELICIDADES! ¡HAS GANADO!");
        } else {
            vista.mostrarTableroCompleto(juego.getTablero());
            System.out.println("¡BOOM! Encontraste una mina.");
            System.out.println("Fin del juego.");
        }
    }
}