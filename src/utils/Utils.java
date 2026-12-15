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

    //Metodo que simula el cálculo de buscar alojamientos con tiempo de espera
    public static void mostrarBuscandoAlojamientos() {
        IO.println();

        IO.print("Buscando alojamientos");

        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            IO.print(".");
        }

        IO.println();
        IO.println();
    }
    public static void tiempoEsperaSimulacion (){

        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(500);
            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }
            IO.print(".");

        }
        IO.println();
    }

}
