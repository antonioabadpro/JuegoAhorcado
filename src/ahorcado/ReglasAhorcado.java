package ahorcado;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Práctica 9: Juego del Ahorcado (Versión Consola)
 * Requisitos: 2 Jugadores, 5 partidas, Lógica de turnos...
 * @author Antonio Abad
 */
public class ReglasAhorcado
{
    // Scanner global para leer entradas del teclado
    static Scanner sc = new Scanner(System.in);
    
    static int vidasTotales = 6;
    
    /**
     * Lógica de una partida individual.
     * @param pensador Jugador que se encarga de pensar la palabra que el otro jugador debe adivinar
     * @param adivinador Jugador que se encarga de adivinar la palabra que el otro jugador ha escrito
     * @return Devuelve 'true' si el adivinador gana y 'false' en caso contrario
     */
    public static boolean jugarPartida(String pensador, String adivinador)
    {
        String palabraSecreta = solicitarPalabraSecreta();
        
        // Convertimos la palabra secreta en un array de caracteres de la longitud de dicha palabra para gestionar el estado del juego
        char[] progreso = new char[palabraSecreta.length()];
        
        // Inicializamos con guiones 
        for (int i = 0; i < progreso.length; i++)
        {
            progreso[i] = '_'; // Usamos guión bajo para representar el hueco en el que debe ir una letra que aun NO hemos acertado
        }
        
        int fallos = 0; // Numero de fallos cometidos por el Jugador adivinador
        
        ArrayList<Character> letrasErroneas = new ArrayList<>();
        boolean palabraAdivinada = false;

        // Bucle del Juego (Termina si el jugador adivina la palabra o si gastamos todas las vidas)
        while (fallos < vidasTotales && palabraAdivinada==false)
        {
            mostrarProgresoJuego(fallos, progreso, letrasErroneas);

            System.out.print(adivinador + ", introduce una letra: ");
            String entradaTeclado = sc.nextLine().toUpperCase(); // Convertimos la letra a mayusculas para que NO haya problemas entre mayusculas y minusculas a la hora de adivinar la palabra

            // Verificamos que el caracter leido de teclado sea una letra
            if (entradaTeclado.length() != 1 || Character.isLetter(entradaTeclado.charAt(0))==false)
            {
                System.out.println(">> Error: Introduce una única letra válida.");
                continue;
            }

            char letra = entradaTeclado.charAt(0); // Si el Jugador introduce varias letras nos quedamos con la primera introducida

            // Comprobamos si la letra introducida ya habia sido introducida previamente
            if (letrasErroneas.contains(letra) || String.valueOf(progreso).indexOf(letra) >= 0)
            {
                System.out.println(">> Ya has dicho esa letra. Intenta otra.");
                continue;
            }

            if (palabraSecreta.indexOf(letra) >= 0) // Si la palabra contiene la letra introducida, se produce un acierto
            {
                System.out.println(">> ¡Correcto!");
                for (int i = 0; i < palabraSecreta.length(); i++)
                {
                    if (palabraSecreta.charAt(i) == letra)
                    {
                        progreso[i] = letra;
                    }
                }
            }
            else // Si la palabra NO contiene la letra introducida, se produce un fallo
            {
                System.out.println(">> ¡Fallo!");
                fallos++;
                letrasErroneas.add(letra);
            }

            // Comprobamos si el jugador ha ganado, es decir, si ha acertado todas las letras de la palabra
            if (String.valueOf(progreso).equals(palabraSecreta))
            {
                palabraAdivinada = true;
            }
        }

        // Mostramos el Resultado final de la partida
        mostrarProgresoJuego(fallos, progreso, letrasErroneas);
        
        if (palabraAdivinada==true) // Si hemos adivinado la palabra, el Jugador Adivinador es el que gana, y por tanto, devolvemos 'true'
        {
            System.out.println("\n¡ENHORABUENA! Adivinaste la palabra: " + palabraSecreta);
            return true;
        }
        else // Si NO hemos adivinado la palabra, el Jugador Adivinado pierde, y por tanto, devolvemos 'false'
        {
            System.out.println("\n¡AHORCADO! Te has quedado sin intentos");
            System.out.println("La palabra era: " + palabraSecreta);
            return false;
        }
    }

    /**
     * Solicita la palabra y "limpia" la pantalla para que el otro Jugador NO vea la palabra que tiene que adivinar
     * @return Devuelve la palabra que tenemos que el otro Jugador tiene que adivinar
     */
    public static String solicitarPalabraSecreta()
    {
        String palabra = "";
        
        while (palabra.isEmpty())
        {
            System.out.print("Introduce la palabra secreta (sin espacios): ");
            palabra = sc.nextLine().trim().toUpperCase();
            
            if (palabra.matches("[A-ZÑ]+")==false)
            {
                System.out.println("Introduce solo letras, por favor.");
                palabra = "";
            }
        }
        
        // Simulamos la limpieza de pantalla con espacios, ya que NO existe una funcion que limpie la consola
        for (int i = 0; i < 50; i++)
        {
            System.out.println();
        }
        System.out.println("******************************************");
        System.out.println("* PALABRA GUARDADA Y OCULTA CORRECTAMENTE *");
        System.out.println("******************************************");
        
        return palabra;
    }

    /**
     * Dibuja el estado actual del juego: Ahorcado y Palabra con guiones
     * @param fallos Numero de fallos cometidos en el juego
     * @param progreso Array de caracteres que contiene el numero de caracteres introducidos
     * @param letrasErroneas Array que contiene los caracteres erroneos que ya hemos introducido
     */
    public static void mostrarProgresoJuego(int fallos, char[] progreso, ArrayList<Character> letrasErroneas)
    {
        System.out.println("\n");
        dibujarAhorcado(fallos);
        System.out.println("\nPALABRA: ");
        
        // Mostramos la palabra con espacios entre letras para legibilidad 
        for (char c : progreso)
        {
            System.out.print(c + " ");
        }
        
        System.out.println("\n\nErrores (" + fallos + "/" + vidasTotales + "): " + letrasErroneas);
        System.out.println("-----------------------------------------");
    }

    /**
     * Dibuja el Ahorcado según el número de fallos y muestra el número de vidas restantes del jugador
     * Añade un elemento del muñeco por cada fallo 
     * @param fallos Numero de fallos cometidos en el juego
     */
    public static void dibujarAhorcado(int fallos)
    {
        switch (fallos)
        {
            case 0: // Cuerda
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
            
            case 1: // Cabeza
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println("      |");
                System.out.println("      |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
                
            case 2: // Cuerpo
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println("  |   |");
                System.out.println("      |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
                
            case 3: // Brazo Izquierdo
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println(" /|   |");
                System.out.println("      |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
            
            case 4: // Brazo Derecho
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println(" /|\\  |");
                System.out.println("      |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
            
            case 5: // // Pierna Izquierda
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println(" /|\\  |");
                System.out.println(" /    |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
                
                
            case 6: // Pierna Derecha (FIN)
            {
                System.out.println("  +---+");
                System.out.println("  |   |");
                System.out.println("  O   |");
                System.out.println(" /|\\  |");
                System.out.println(" / \\  |");
                System.out.println("=========");
                System.out.println("\n\nVIDAS: " + (vidasTotales - fallos));
            }break;
            
            default:
            {
                System.out.println("\nHa habido un problema en el conteo de errores.");
            }
        }
    }
};
