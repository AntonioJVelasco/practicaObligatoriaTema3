package modelos;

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
