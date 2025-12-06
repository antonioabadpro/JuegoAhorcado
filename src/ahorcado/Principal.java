package ahorcado;

import static ahorcado.ReglasAhorcado.jugarPartida;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import static ahorcado.ReglasAhorcado.sc;

/**
 *
 * @author Antonio Abad
 */
public class Principal
{
    public static void main(String[] args)
    {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8)); // Mostramos los caracteres UTF-8 en la consola
        
        System.out.println("=========================================================================");
        System.out.println("   PRÁCTICA 9: EL JUEGO DEL AHORCADO (Antonio Abad Hernández Gálvez)    ");
        System.out.println("=========================================================================");

        // Variables para controlar el Juego
        int victoriasJugador1 = 0;
        int victoriasJugador2 = 0;
        int ronda = 1;
        boolean serieTerminada = false;
        
        System.out.println("\n---------------- ROUND " + ronda + " ----------------");

        // Pedimos por teclado el nombre de los jugadores
        System.out.println("Introduce el nombre del Jugador 1: ");
        String nomJugador1 = sc.nextLine();
        while(nomJugador1.equals(" ") || nomJugador1.isEmpty())
        {
            System.out.println("El nombre del Jugador 1 NO puede estar vacio, introduce el nombre del Jugador 1");
            nomJugador1 = sc.nextLine();
        }
        System.out.println("Introduce el nombre del Jugador 2: ");
        String nomJugador2 = sc.nextLine();
        while(nomJugador2.equals(" ") || nomJugador2.isEmpty())
        {
            System.out.println("El nombre del Jugador 2 NO puede estar vacio, introduce el nombre del Jugador 2");
            nomJugador2 = sc.nextLine();
        }

        // Bucle principal de la serie de partidas
        while (serieTerminada==false)
        {
            String nomJugadorPensador = "";
            String nomJugadorAdivinador = "";
            
            if(ronda % 2 == 0) // Si la ronda es par, el Jugador 2 es el que piensa la palabra le toca adivinar al Jugador 1
            {
                nomJugadorPensador = nomJugador2;
                nomJugadorAdivinador = nomJugador1;
            }
            else // Si la ronda es impar, el Jugador 1 es el que piensa la palabra le toca adivinar al Jugador 2
            {
                nomJugadorPensador = nomJugador1;
                nomJugadorAdivinador = nomJugador2;
            }

            System.out.println("Turno de " + nomJugadorPensador + ". Escribe la palabra oculta que " + nomJugadorAdivinador + " debe adivinar.");

            boolean ganaAdivinador = jugarPartida(nomJugadorPensador, nomJugadorAdivinador);

            if (ganaAdivinador) // Si gana el Jugador Adivinador
            {
                System.out.println("¡" + nomJugadorAdivinador + " GANA la ronda!");
                
                if (nomJugadorAdivinador.equals(nomJugador1)) // Si el Adivinador es el Jugador 1, le sumamos una victoria
                {
                    victoriasJugador1++;
                }
                else // Si el Adivinador es el Jugador 2, le sumamos una victoria
                {
                    victoriasJugador2++;
                }
            }
            else // Si gana el Jugador Pensador
            {
                System.out.println("¡" + nomJugadorAdivinador + " PIERDE la ronda! Punto para " + nomJugadorPensador);
                
                if (nomJugadorPensador.equals(nomJugador1))
                {
                    victoriasJugador1++;
                }
                else
                {
                    victoriasJugador2++;
                }
            }

            System.out.println("MARCADOR ACTUAL -> " + nomJugador1 + ": " + victoriasJugador1 + " | " + nomJugador2 + ": " + victoriasJugador2);

            // Comprobamos la condicion de victoria "Mejor de 5" (el primero que llegue a 3 rondas ganadas, es el ganador)
            if (victoriasJugador1 == 3 || victoriasJugador2 == 3)
            {
                serieTerminada = true;
                String ganadorPartida = "";
                
                if(victoriasJugador1 == 3) // Si el Jugador 1 gana 3 rondas, es el ganador de la partida
                {
                    ganadorPartida = nomJugador1;
                }
                else // Si el Jugador 1 NO gana 3 rondas, el ganador de la partida es el Jugador 2
                {
                    ganadorPartida = nomJugador2;
                }
                System.out.println("\n===================================================");
                System.out.println("   ¡FIN DE LA PARTIDA! EL GANADOR ES: " + ganadorPartida);
                System.out.println("===================================================");
            }
            ronda++;
        }
        sc.close();
    }
};
