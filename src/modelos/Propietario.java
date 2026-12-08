package modelos;

public class Propietario {

    //Atributos de clase
    private static int propietariosRegistrados = 0;

    //Atributos de instancia
    private int identificador;
    private String nombre;
    private String email;
    private String clave;
    private int telefono;
    private Vivienda vivienda;

    //Constructor
    public Propietario(String nombre, String email, String clave, int telefono) {
        propietariosRegistrados++; //Actualizamos el contador de propietarios registrados
        identificador = propietariosRegistrados; //Asignamos como ID el numero de propietarios
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
        vivienda = null;
    }

    //Getters y Setters
    public static int getPropietariosRegistrados() {
        return propietariosRegistrados;
    }

/*    public static void setPropietariosRegistrados(int propietariosRegistrados) {
        Propietario.propietariosRegistrados = propietariosRegistrados;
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

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    //Otros metodos

    //Metodo que cambia el nombre de un propietario
    public boolean cambiarNombre(String nuevoNombre) {
        if (nuevoNombre.trim().isEmpty()) return false;
        nombre = nuevoNombre;
        return true;
    }

    //Metodo que cambia el email de un propietario
    public boolean cambiarEmail(String nuevoEmail) {
        if (nuevoEmail.trim().isEmpty()) return false;
        email = nuevoEmail;
        return true;
    }

    //Metodo que cambia la clave de un propietario
    //TODO decidir como vamos a validar un cambio de clave, si debe ponerla 2 veces igual, puede repetir la anterior,etc
    public boolean cambiarClave(String nuevaClave) {
        if (nuevaClave.trim().isEmpty()) return false;
        clave = nuevaClave;
        return true;
    }

    //Metodo que cambia el telefono de un propietario
    public boolean cambiarTelefono(int nuevoTelefono) {
        if (nuevoTelefono < 100000000 || nuevoTelefono > 999999999) return false;
        telefono = nuevoTelefono;
        return true;
    }

    //Metodo que pinta la vivienda de un propietario (en caso de que la haya creado)
    public String verVivienda() {
        if (vivienda == null) return "No hay viviendas creadas.";
        return vivienda.pinta();
    }

    //Metodo que crea la vivienda de un propietario
    public boolean crearVivienda(String nombre, String localidad, String direccion, int numeroMaxHuespedes, double precioNoche) {
        //TODO ver si queremos poner alguna condicion que devuelva false aqui o lo que viene del main ya está validado.
        if (vivienda != null) return false;
        vivienda = new Vivienda(nombre,localidad,direccion,numeroMaxHuespedes,precioNoche);
        return true;
    }

    //Metodo que cambia el nombre de la vivienda del propietario
    public boolean cambiarNombreVivienda(String nuevoNombre) {
        if (vivienda == null) return false;
        return vivienda.cambiarNombre(nuevoNombre);
    }

    //Metodo que cambia la localidad de la vivienda del propietario
    public boolean cambiarLocalidadVivienda(String nuevaLocalidad) {
        if (vivienda == null) return false;
        return vivienda.cambiarLocalidad(nuevaLocalidad);
    }

    //Metodo que cambia la direccion de la vivienda del propietario
    public boolean cambiarDireccionVivienda(String nuevaDireccion) {
        if (vivienda == null) return false;
        return vivienda.cambiarDireccion(nuevaDireccion);
    }

    //Metodo que cambia el numero máximo de huespedes de la vivienda del propietario
    public boolean cambiarMaxHuespedesVivienda(int nuevoMaxHuespedes) {
        if (vivienda == null) return false;
        return vivienda.cambiarMaxHuespedes(nuevoMaxHuespedes);
    }

    //Metodo que cambia el precio por noche de la vivienda del propietario
    public boolean cambiarPrecioNocheVivienda(double nuevoPrecioNoche) {
        if (vivienda == null) return false;
        return vivienda.cambiarPrecioNoche(nuevoPrecioNoche);
    }

    //Metodo que devuelve (pinta) las reservas que tiene la vivienda del propietario
    //TODO Pendiente de cambiar el metodo cuando hagamos los toString bien de cada reserva.
    //TODO En función de como hagamos la presentación la estructura de este metodo puede cambiar.
    public String verReservas() {
        String pintaReservas = "";
        if (vivienda != null && vivienda.getReserva1() != null) pintaReservas += "\n" + vivienda.getReserva1().pinta();
        if (vivienda != null && vivienda.getReserva2() != null) pintaReservas += "\n" + vivienda.getReserva2().pinta();
        if (vivienda != null && vivienda.getReserva1() == null && vivienda.getReserva2() == null)
            pintaReservas += "No tienes ninguna reserva activa";
        if (vivienda == null) pintaReservas += "No tienes ninguna vivienda registrada";
        return pintaReservas;
    }

    //Metodo que pinta un propietario
    public String pinta() {
        String titulo = "PROPIETARIO #" + identificador;
        String infoVivienda = (vivienda == null)
                ? "Sin vivienda asignada"
                : vivienda.getNombre() + " - " + vivienda.getLocalidad()
                + " (ID: " + vivienda.getIdentificador() + ")";

        return """
            ┌────────────────────────────────────────────────────────────────┐
            │ %-62s │
            ├────────────────────┬───────────────────────────────────────────┤
            │ Nombre             │ %-41s │
            │ Email              │ %-41s │
            │ Teléfono           │ %-41d │
            ├────────────────────┼───────────────────────────────────────────┤
            │ Vivienda asignada  │ %-41s │
            └────────────────────┴───────────────────────────────────────────┘
            """.formatted(titulo, nombre, email, telefono, infoVivienda);
    }

    //Metodo toString
    @Override

    public String toString() {
        return "Propietario{" +
                "identificador=" + identificador +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", clave='" + clave + '\'' +
                ", telefono=" + telefono +
                ", vivienda=" + vivienda +
                '}';
    }
}
