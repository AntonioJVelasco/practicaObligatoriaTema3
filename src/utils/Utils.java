package utils;

public class Utils {

    //Metodo que limpia la pantalla
    public static void limpiaPantalla() {
        for (int i = 0; i < 100; i++) {
            IO.println();
        }
    }

    //Metodo que pide pulsar una tecla para continuar
    public static void pulseTeclaParaContinuar() {
        IO.readln("Pulse cualquier tecla para continuar.");
    }
}
