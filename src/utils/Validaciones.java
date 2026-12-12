package utils;

import modelos.Propietario;
import modelos.Usuario;

public class Validaciones {

    //Metodo que comprueba que un correo no esté ya registrado en el sistema
    public static boolean esCorreoNoRepetido(String correo, Usuario usuario1, Usuario usuario2,
                                             Propietario propietario1, Propietario propietario2) {

        if (usuario1 != null && correo.equalsIgnoreCase(usuario1.getEmail())) return false;
        if (usuario2 != null && correo.equalsIgnoreCase(usuario2.getEmail())) return false;
        if (propietario1 != null && correo.equalsIgnoreCase(propietario1.getEmail())) return false;
        if (propietario2 != null && correo.equalsIgnoreCase(propietario2.getEmail())) return false;

        return true;
    }

    //Metodo que valida un correo (usuario o propietario)
    public static boolean validarCorreo(String correo) {
        return correo != null && !correo.isBlank();
    }

    //Metodo que valida un nombre (usuario o propietario)
    public static boolean validarNombre(String nombre) {
        return nombre != null && !nombre.isBlank();
    }

    //Metodo que valida una clave (usuario o propietario)
    public static boolean validarClave(String clave) {
        return clave != null && !clave.isBlank();
    }

    //Metodo que valida un número de teléfono (usuario o propietario)
    public static boolean validarTelefono(int telefono) {
        return telefono >= 100000000 && telefono <= 999999999;
    }
    //Metodo que valida que un número de telefono no esté registrado en el sistema
    public static boolean esNumeroNoRepetido (int numTel, Usuario usuario1, Usuario usuario2, Propietario propietario1,
                                              Propietario propietario2){

       if ( usuario1 != null && numTel == usuario1.getTelefono()) return false;
       if ( usuario2 != null && numTel == usuario2.getTelefono()) return false;
       if ( propietario1 != null && numTel == propietario1.getTelefono()) return false;
       if ( propietario2 != null && numTel == propietario2.getTelefono()) return false;
       return true;
    }

    //Metodo que valida el nombre de una vivienda
    public static boolean validarNombreVivienda(String nombreVivienda) { return nombreVivienda != null && !nombreVivienda.isBlank(); }

    //Metodo que valida la localidad de una vivienda
    public static boolean validarLocalidadVivienda(String localidadVivienda) { return localidadVivienda != null && !localidadVivienda.isBlank(); }

    //Metodo que valida la direccion de una vivienda
    public static boolean validarDireccionVivienda(String direccionVivienda) { return direccionVivienda != null && !direccionVivienda.isBlank(); }

    //Metodo que valida el número máximo de huespedes de una vivienda
    public static boolean validarMaxHuespedes(int maxHuespedesVivienda) { return maxHuespedesVivienda > 0; }

    //Metodo que valida el precio por noche de una vivienda
    public static boolean validarPrecioNoche(double precioNocheVivienda) { return precioNocheVivienda > 0; }




}
