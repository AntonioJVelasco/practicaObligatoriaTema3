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
    private boolean estaDisponible;

    //Constructor


    public Vivienda(String nombre, String localidad, String direccion, int numeroMaxHuespedes, double precioNoche) {
        viviendasCreadas++; //actualizamos el contador viviendasCradas
        identificador = viviendasCreadas; //Asignamos como ID el número de viviendas Creadas
        //Validamos que el nombre sea valido. Si no lo es lo ponemos como "NOMBRE NO VALIDO"
        if (esNombreValido(nombre)) this.nombre = nombre;
        else this.nombre = "NOMBRE NO VÁLIDO";
        this.localidad = localidad;
        this.direccion = direccion;
        this.numeroMaxHuespedes = numeroMaxHuespedes;
        this.precioNoche = precioNoche;
        estaDisponible = true;
    }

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

    public boolean isEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }

    //Otros metodos


    //PISO EN GRANADA
    //ATICO2HABITACONES
    //CASA EN PARALELO27
    //10-PISOPLAYA
    //5325325_
    //SOL23
    //""


    //Metodo para validad el nombre de una vivienda
    protected boolean esNombreValido(String nombre) {
        nombre = nombre.trim(); //Limpiamos los espacios antes de realizar las validaciones
        if (nombre.length() < 5 ) return false; //Comprobamos si el nombre tiene al menos 5 caracteres
        int contadorLetras = 0;
        for (int i = 0; i < nombre.length(); i++) {
            if (Character.isLetter(nombre.charAt(i))) contadorLetras++;
        }
        if (contadorLetras < 3) return false; //Comprobamos si el nombre tiene al menos 3 letras
        //Si todo es correcto devolvemos true
        return true;
    }
    //Metodo para cambiar el nombre a una vivienda
    protected boolean cambiarNombre(String nuevoNombre) {
        if (!esNombreValido(nuevoNombre)) return false;
        nombre = nuevoNombre;
        return true;
    }

    @Override
    public String toString() {
        return "Vivienda{" +
                "identificador=" + identificador +
                ", nombre='" + nombre + '\'' +
                ", localidad='" + localidad + '\'' +
                ", direccion='" + direccion + '\'' +
                ", numeroMaxHuespedes=" + numeroMaxHuespedes +
                ", precioNoche=" + precioNoche +
                ", estaDisponible=" + estaDisponible +
                '}';
    }
}
