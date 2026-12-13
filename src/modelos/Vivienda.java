package modelos;

public class Vivienda {
    //Atributos de clase
    private static int viviendasCreadas = 0;

    //Atributos de instancia
    private int identificador;
    private String nombre;
    private String localidad;
    private String direccion;
    private int numeroMaxHuespedes;
    private double precioNoche;
    private Reserva reserva1;
    private Reserva reserva2;

    //Constructor
    public Vivienda(String nombre, String localidad, String direccion, int numeroMaxHuespedes, double precioNoche) {
        viviendasCreadas++; //actualizamos el contador viviendasCradas
        identificador = viviendasCreadas; //Asignamos como ID el número de viviendas creadas
        this.nombre = nombre;
        this.localidad = localidad;
        this.direccion = direccion;
        this.numeroMaxHuespedes = numeroMaxHuespedes;
        this.precioNoche = precioNoche;
        reserva1 = null;
        reserva2 = null;
    }

    //Getters y Setters
    public static int getViviendasCreadas() {
        return viviendasCreadas;
    }

/*    public static void setViviendasCreadas(int viviendasCreadas) {
        Vivienda.viviendasCreadas = viviendasCreadas;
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

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumeroMaxHuespedes() {
        return numeroMaxHuespedes;
    }

    public void setNumeroMaxHuespedes(int numeroMaxHuespedes) {
        this.numeroMaxHuespedes = numeroMaxHuespedes;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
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

    //TODO decidir si al final vamos a validar ciertos aspectos en los distintos atributos o no se hace nada.
/*    //Metodo para validad el nombre de una vivienda
    protected boolean esNombreValido(String nombre) {
        nombre = nombre.trim(); //Limpiamos los espacios antes de realizar las validaciones
        if (nombre.length() < 5 ) return false; //Comprobamos si el nombre tiene al menos 5 caracteres
        int contadorLetras = 0;
        for (int i = 0; i < nombre.length(); i++) {
            if (Character.isLetter(nombre.charAt(i))) contadorLetras++;
        }
        if (contadorLetras < 3) return false; //Comprobamos si el nombre tiene al menos 3 letras
        //Si todos son correctos devolvemos true
        return true;
    }*/

    //Metodo para cambiar el nombre a una vivienda
    protected boolean cambiarNombre(String nuevoNombre) {
        //if (!esNombreValido(nuevoNombre)) return false; TODO decidir que hacemos con esto.
        if (nuevoNombre.trim().isEmpty()) return false; //De momento dejo esto unicamente de condicion
        nombre = nuevoNombre;
        return true;
    }

    //Metodo para cambiar la localidad a una vivienda
    protected boolean cambiarLocalidad(String nuevaLocalidad) {
        if (nuevaLocalidad.trim().isEmpty()) return false;
        localidad = nuevaLocalidad;
        return true;
    }

    //Metodo para cambiar la dirección a una vivienda
    protected boolean cambiarDireccion(String nuevaDireccion) {
        if (nuevaDireccion.trim().isEmpty()) return false;
        direccion = nuevaDireccion;
        return true;
    }

    //Metodo para cambiar el número máximo de huespedes a una vivienda
    protected boolean cambiarMaxHuespedes(int nuevoMaxHuespedes) {
        if (nuevoMaxHuespedes <= 0) return false;
        numeroMaxHuespedes = nuevoMaxHuespedes;
        return true;
    }

    //Metodo que permite cambiar el precio por noche a una vivienda
    protected boolean cambiarPrecioNoche(double nuevoPrecioNoche) {
        if (nuevoPrecioNoche <= 0) return false;
        precioNoche = nuevoPrecioNoche;
        return true;
    }

    //Metodo que permite agregar una reserva a una vivienda
    protected boolean agregarReserva(Reserva reserva) {
        if (reserva1 == null) {
            reserva1 = reserva;
            return true;
        }
        if (reserva2 == null) {
            reserva2 = reserva;
            return true;
        }
        return false;
        //Nunca deberia cumplirse esta condicion ya que se comprueba en el metodo crearVivienda de usuario
        //Aún así no está de más dejarlo puesto por si algun dia se llama a este metodo desde otro sitio.
    }

    //Metodo que permite cancelar una reserva de una vivienda
    public boolean cancelarReserva(Reserva reserva) {
        if (reserva1 == reserva) {
            reserva1 = null;
            return true;
        }
        if (reserva2 == reserva) {
            reserva2 = null;
            return true;
        }
        return false;
    }

    //Metodo que consulta si hay al menos un hueco de reserva en la vivienda
    protected boolean hayHuecoReserva() {
        if (reserva1 != null && reserva2 != null) return false;
        return true;
    }

    //Metodo que pinta una vivienda
    public String pinta() {
        String titulo = "ALOJAMIENTO #" + identificador;
        String capacidad = numeroMaxHuespedes + (numeroMaxHuespedes == 1 ? " huésped máx." : " huéspedes máx.");
        String precio = "%.2f € / noche".formatted(precioNoche);

        return """
            ┌────────────────────────────────────────────────────────────────┐
            │ %-62s │
            ├────────────────────┬───────────────────────────────────────────┤
            │ Vivienda           │ %-41s │
            │ Localidad          │ %-41s │
            │ Dirección          │ %-41s │
            ├────────────────────┼───────────────────────────────────────────┤
            │ Capacidad          │ %-41s │
            │ Tarifa             │ %-41s │
            └────────────────────┴───────────────────────────────────────────┘
            """.formatted(titulo, nombre, localidad, direccion, capacidad, precio);
    }

    //Metodo toString
    @Override
    public String toString() {
        return "Vivienda{" +
                "identificador=" + identificador +
                ", nombre='" + nombre + '\'' +
                ", localidad='" + localidad + '\'' +
                ", direccion='" + direccion + '\'' +
                ", numeroMaxHuespedes=" + numeroMaxHuespedes +
                ", precioNoche=" + precioNoche +
                '}';
        //TODO Pintar las reservas
    }
}
