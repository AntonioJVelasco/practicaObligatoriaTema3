package modelos;

import java.time.LocalDate;

public class Usuario {

    //Atributos de clase
    private static int usuariosRegistrados = 0;

    //Atributos de instancia
    private int identificador;
    private String nombre;
    private String email;
    private String clave;
    private int telefono;
    private Reserva reserva1;
    private Reserva reserva2;

    //Constructor
    public Usuario(String nombre, String email, String clave, int telefono) {
        usuariosRegistrados++; //Actualizamos el contador de usuarios registrados
        identificador = usuariosRegistrados; //Asignamos como ID el numero de usuarios
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
        reserva1 = null;
        reserva2 = null;
    }

    //Getters y Setters
    public static int getUsuariosRegistrados() {
        return usuariosRegistrados;
    }

/*    public static void setUsuariosRegistrados(int usuariosRegistrados) {
        Usuario.usuariosRegistrados = usuariosRegistrados;
    }*/

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public Reserva getReserva1() {
        return reserva1;
    }

    public void setReserva1(Reserva reserva1) {
        this.reserva1 = reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    public void setReserva2(Reserva reserva2) {
        this.reserva2 = reserva2;
    }

    //Otros metodos

    //Metodo que cambia el nombre de un usuario
    public boolean cambiarNombre(String nuevoNombre) {
        if (nuevoNombre.trim().isEmpty()) return false;
        nombre = nuevoNombre;
        return true;
    }

    //Metodo que cambia el email de un usuario
    public boolean cambiarEmail(String nuevoEmail) {
        if (nuevoEmail.trim().isEmpty()) return false;
        email = nuevoEmail;
        return true;
    }

    //Metodo que cambia la clave de un usuario
    //TODO decidir como vamos a validar un cambio de clave, si debe ponerla 2 veces igual, puede repetir la anterior,etc
    public boolean cambiarClave(String nuevaClave) {
        if (nuevaClave.trim().isEmpty()) return false;
        clave = nuevaClave;
        return true;
    }

    //Metodo que cambia el telefono de un usuario
    public boolean cambiarTelefono(int nuevoTelefono) {
        if (nuevoTelefono < 100000000 || nuevoTelefono > 999999999) return false;
        telefono = nuevoTelefono;
        return true;
    }

    //Metodo que crea una reserva para el usuario y para una vivienda en concreto
    public boolean crearReserva(int noches, LocalDate fechaEntrada,int numeroHuespedes,Vivienda vivienda) {
        //TODO Lo que entra en este constructor está ya validado previamente?
        if (vivienda == null) return false; //Comprobamos que la vivienda no sea null
        if (reserva1 == null && vivienda.hayHuecoReserva()) {
            reserva1 = new Reserva(noches,fechaEntrada,numeroHuespedes,this,vivienda);
            vivienda.agregarReserva(reserva1);
            return true;
        }
        if (reserva2 == null && vivienda.hayHuecoReserva()) {
            reserva2 = new Reserva(noches,fechaEntrada,numeroHuespedes,this,vivienda);
            vivienda.agregarReserva(reserva2);
            return true;
        }
        return false; //El usuario o la vivienda ya tienen 2 reservas
    }

    //Metodo que cancela una reserva del usuario
    public boolean cancelarReserva(int id) {
        if (reserva1 != null && reserva1.getIdentificador() == id) {
            reserva1 = null;
            return true;
        }
        if (reserva2 != null && reserva2.getIdentificador() == id) {
            reserva2 = null;
            return true;
        }
        return false;
    }

    //Metodo que devuelve (pinta) las reservas que tiene el usuario
    //TODO Pendiente de cambiar el metodo cuando hagamos los toString bien de cada reserva.
    //TODO En función de como hagamos la presentación la estructura de este metodo puede cambiar.
    public String verReservas() {
        String pintaReservas = "";
        if (reserva1 != null) pintaReservas += "\n" + reserva1.pinta();
        if (reserva2 != null) pintaReservas += "\n" + reserva2.pinta();
        if (reserva1 == null && reserva2 == null) pintaReservas += "No tienes ninguna reserva activa";
        return pintaReservas;
    }

    //Metodo para encontrar una reserva pasando una id. Devuelve null si no encuentra ninguna
    public Reserva encontrarReservaPorId(int idReserva) {
        if (reserva1 != null && reserva1.getIdentificador() == idReserva) return reserva1;
        if (reserva2 != null && reserva2.getIdentificador() == idReserva) return reserva2;
        return null;
    }


    //Metodo que pinta un usuario
    public String pinta() {
        String titulo = "USUARIO #" + identificador;

        return """
            ┌────────────────────────────────────────────────────────────────┐
            │ %-62s │
            ├────────────────────┬───────────────────────────────────────────┤
            │ Nombre             │ %-41s │
            │ Email              │ %-41s │
            │ Teléfono           │ %-41d │
            └────────────────────┴───────────────────────────────────────────┘
            """.formatted(titulo, nombre, email, telefono);
    }
    public String pintaSimulacion(){
        String titulo = "USUARIO #" + identificador;

        return """
            ┌────────────────────────────────────────────────────────────────┐
            │ %-62s │
            ├────────────────────┬───────────────────────────────────────────┤
            │ Nombre             │ %-41s │
            │ Email              │ %-41s │
            │ Teléfono           │ %-41d │
            │ Clave              │ %-41s │
            └────────────────────┴───────────────────────────────────────────┘
            """.formatted(titulo, nombre, email, telefono,clave);
    }

    //Metodo toString
    @Override
    public String toString() {
        return "Usuario{" +
                "identificador=" + identificador +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", clave='" + clave + '\'' +
                ", telefono=" + telefono +
                '}';
        //TODO Pintar las reservas
    }
}
