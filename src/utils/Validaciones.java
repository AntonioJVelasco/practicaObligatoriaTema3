package utils;

import modelos.Propietario;
import modelos.Usuario;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;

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

    //Metodo que valida y transforma una fecha de entrada de tipo String y la pasa a LocalDate

    public static LocalDate validarFecha(String fecha) {
        //Comprobamos si la fecha es null y que tenga la longitud correcta
        if (fecha == null || fecha.length() != 10) return null;

        //Comprobamos que en la posicion 2 y 5 haya un '/'
        if (fecha.charAt(2) != '/' || fecha.charAt(5) != '/') return null;

        //Obtenemos el dia mes y año
        int dia = Integer.parseInt(fecha.substring(0,2));
        int mes = Integer.parseInt(fecha.substring(3,5));
        int anio = Integer.parseInt(fecha.substring(6,10));

        LocalDate fechaTransformada;
        try {
            fechaTransformada = LocalDate.of(anio,mes,dia);
            return fechaTransformada;
        } catch (DateTimeException e) {
            IO.println("Error de validación " + e.getMessage());
            return null;
        }


    }




}
