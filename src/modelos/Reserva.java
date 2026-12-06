package modelos;

import java.time.LocalDate;

public class Reserva {

    //Atributos de clase
    private static int reservasCreadas = 0;

    //Atributos de instancia
    private int identificador;
    private Usuario usuario;
    private Vivienda vivienda;
    private int noches;
    private LocalDate fechaReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numeroHuespedes;
    private double precio;

    // TODO quizas sea necesario crear una variable booleana esPeriodoNoDisponibilidad para cuando lo asigna un propietario
    // TODO de esta manera podriamos controlar a la hora de pintar las reservas, si este tipo de resevas queremos pintarlas o no



    //Constructor
    public Reserva(int noches, LocalDate fechaEntrada, int numeroHuespedes, Usuario usuario, Vivienda vivienda) {
        reservasCreadas++; //Actualizamos el contador de reservas creadas
        identificador = reservasCreadas; //Asignamos como ID el numero de reservas creadas
        this.usuario = usuario;
        this.vivienda = vivienda;
        this.noches = noches;
        fechaReserva = LocalDate.now(); //Aisgnamos la fecha de reserva al dia actual en el que se crea la reserva.
        this.fechaEntrada = fechaEntrada;
        fechaSalida = fechaEntrada.plusDays(noches);
        this.numeroHuespedes = numeroHuespedes;
        precio = vivienda.getPrecioNoche() * noches;
    }

    //Getters y Setters
    public static int getReservasCreadas() {
        return reservasCreadas;
    }

/*    public static void setReservasCreadas(int reservasCreadas) {
        Reserva.reservasCreadas = reservasCreadas;
    }*/

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    public int getNoches() {
        return noches;
    }

    public void setNoches(int noches) {
        this.noches = noches;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public int getNumeroHuespedes() {
        return numeroHuespedes;
    }

    public void setNumeroHuespedes(int numeroHuespedes) {
        this.numeroHuespedes = numeroHuespedes;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    //Otros metodos

    //Metodo toString

    @Override
    public String toString() {
        return "Reserva{" +
                "identificador=" + identificador +
                ", usuario=" + usuario.getNombre() +
                ", vivienda=" + vivienda.getNombre() +
                ", noches=" + noches +
                ", fechaReserva=" + fechaReserva +
                ", fechaEntrada=" + fechaEntrada +
                ", fechaSalida=" + fechaSalida +
                ", numeroHuespedes=" + numeroHuespedes +
                ", precio=" + precio +
                '}';
    }
}
