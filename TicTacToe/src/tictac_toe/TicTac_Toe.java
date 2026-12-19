/**
 * Descripción: Juego de Tic Tac Toe desarrollado para dos jugadores,
 * ejecutado desde la terminal mediante un tablero interactivo de 3x3
 * Funcionalidades: Control de turnos, validanción de movimientos,
 * detección de ganadores, empate, reinicio de partidas
 * 
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package tictac_toe;

import java.util.Scanner;

public class TicTac_Toe {

    // Controla el turno de cada jugador
    int turn = 2;

    // Registra las casillas ocupadas
    int usarboton[] = new int[9];

    // Almacena las posiciones de cada jugador
    int jugador1gano[] = new int[9];
    int jugador2gano[] = new int[9];

    // Inicializa el tablero con posiciones del 1 al 9
    String tablero[] = {
        "1", "2", "3",
        "4", "5", "6",
        "7", "8", "9"
    };

    // Indica si la partida ha terminado
    boolean juegoTerminado = false;

    // Constructor: muestra el título del juego
    public TicTac_Toe() {

        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<");
        System.out.println("       TIC TAC TOE        ");
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>");
    }

    // Muestra el estado actual del tablero
    void mostrarTablero() {

        System.out.println();

        System.out.println(" " + tablero[0] + " | "
                + tablero[1] + " | " + tablero[2]);

        System.out.println("---+---+---");

        System.out.println(" " + tablero[3] + " | "
                + tablero[4] + " | " + tablero[5]);

        System.out.println("---+---+---");

        System.out.println(" " + tablero[6] + " | "
                + tablero[7] + " | " + tablero[8]);

        System.out.println();
    }

    // Comprueba si ganó el jugador X
    int jugador1gano() {
        return verificarGanador(jugador1gano);
    }

    // Comprueba si ganó el jugador O
    int jugador2gano() {
        return verificarGanador(jugador2gano);
    }

    // Verifica las ocho combinaciones ganadoras
    int verificarGanador(int jugador[]) {

        // Combinaciones horizontales
        if (jugador[0] == 1 && jugador[1] == 1 && jugador[2] == 1)
            return 1;

        if (jugador[3] == 1 && jugador[4] == 1 && jugador[5] == 1)
            return 1;

        if (jugador[6] == 1 && jugador[7] == 1 && jugador[8] == 1)
            return 1;

        // Combinaciones verticales
        if (jugador[0] == 1 && jugador[3] == 1 && jugador[6] == 1)
            return 1;

        if (jugador[1] == 1 && jugador[4] == 1 && jugador[7] == 1)
            return 1;

        if (jugador[2] == 1 && jugador[5] == 1 && jugador[8] == 1)
            return 1;

        // Combinaciones diagonales
        if (jugador[0] == 1 && jugador[4] == 1 && jugador[8] == 1)
            return 1;

        if (jugador[2] == 1 && jugador[4] == 1 && jugador[6] == 1)
            return 1;

        // No existe una combinación ganadora
        return 0;
    }

    // Procesa el movimiento de cada jugador
    void jugar(int posicion) {

        // Evita movimientos después de finalizar
        if (juegoTerminado) {
            return;
        }

        // Comprueba si la casilla está ocupada
        if (usarboton[posicion] == 1) {

            System.out.println("Esta casilla ya esta ocupada.");
            return;
        }

        // Marca la casilla como utilizada
        usarboton[posicion] = 1;

        // Turnos pares: jugador X
        if (turn % 2 == 0) {

            tablero[posicion] = "X";
            jugador1gano[posicion] = 1;

        } else {

            // Turnos impares: jugador O
            tablero[posicion] = "O";
            jugador2gano[posicion] = 1;
        }

        // Actualiza el tablero en pantalla
        mostrarTablero();

        // Comprueba si ganó el jugador X
        if (jugador1gano() == 1) {

            System.out.println(
                "Felicidades!!! El jugador 1 (X) ha ganado."
            );

            juegoTerminado = true;
            return;
        }

        // Comprueba si ganó el jugador O
        if (jugador2gano() == 1) {

            System.out.println(
                "Felicidades!!! El jugador 2 (O) ha ganado."
            );

            juegoTerminado = true;
            return;
        }

        // Supone un empate hasta encontrar una casilla libre
        boolean empate = true;

        // Recorre las nueve posiciones
        for (int i = 0; i < 9; i++) {

            if (usarboton[i] == 0) {

                empate = false;
                break;
            }
        }

        // Finaliza si todas las casillas están ocupadas
        if (empate) {

            System.out.println(
                "Empate! Ningún jugador ha ganado."
            );

            juegoTerminado = true;
            return;
        }

        // Incrementa el turno
        turn++;
    }

    // Restablece los valores para una nueva partida
    void reiniciarJuego() {

        // Reinicia el turno y el estado del juego
        turn = 2;
        juegoTerminado = false;

        // Limpia los arreglos y las casillas
        for (int i = 0; i < 9; i++) {

            usarboton[i] = 0;
            jugador1gano[i] = 0;
            jugador2gano[i] = 0;

            tablero[i] = String.valueOf(i + 1);
        }

        System.out.println("\nNueva partida iniciada.");
    }

    // Punto de entrada del programa
    public static void main(String args[]) {

        // Permite leer datos desde el teclado
        Scanner entrada = new Scanner(System.in);

        // Crea una instancia del juego
        TicTac_Toe juego = new TicTac_Toe();

        // Controla si se inicia otra partida
        boolean continuar = true;

        // Mantiene el programa activo
        while (continuar) {

            juego.mostrarTablero();

            // Ejecuta los turnos hasta finalizar la partida
            while (!juego.juegoTerminado) {

                int jugador;

                // Identifica al jugador actual
                if (juego.turn % 2 == 0) {
                    jugador = 1;
                } else {
                    jugador = 2;
                }

                System.out.println(
                    "Turno del jugador " + jugador
                );

                System.out.print(
                    "Seleccione una casilla (1-9): "
                );

                // Valida que la entrada sea un número entero
                if (!entrada.hasNextInt()) {

                    System.out.println(
                        "Error: Introduce un número válido."
                    );

                    // Descarta la entrada incorrecta
                    entrada.next();
                    continue;
                }

                // Lee la posición seleccionada
                int posicion = entrada.nextInt();

                // Comprueba que esté entre 1 y 9
                if (posicion < 1 || posicion > 9) {

                    System.out.println(
                        "Error: Selecciona un número entre 1 y 9."
                    );

                    continue;
                }

                // Convierte la posición al índice del arreglo
                juego.jugar(posicion - 1);
            }

            // Pregunta si se desea iniciar otra partida
            System.out.print(
                "\nJugar otra vez? (S/N): "
            );

            String respuesta = entrada.next();

            // Reinicia si la respuesta es S
            if (respuesta.equalsIgnoreCase("S")) {

                juego.reiniciarJuego();

            } else {

                // Finaliza la ejecución
                continuar = false;

                System.out.println(
                    "\nFin de la partida Tic Tac Toe."
                );
            }
        }

        // Cierra el lector de datos
        entrada.close();
    }
}