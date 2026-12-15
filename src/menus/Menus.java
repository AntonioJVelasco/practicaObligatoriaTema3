package menus;

import modelos.Usuario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Menus {

    //Menu principal
    public static String mostrarMenuPrincipal() {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  BIENVENIDO A NOMBRE DE APLICACIÓN                   ║
                ║  Apartamentos y alojamientos vacacionales            ║
                ╠══════════════════════════════════════════════════════╣
                ║           +--------------------------------+         ║
                ║           |   [ ]     [ ]     [ ]     [ ]  |         ║
                ║           |--------------------------------|         ║
                ║           |   |_|     |_|     |_|     |_|  |         ║
                ║           |--------------------------------|         ║
                ║           |   [ ]     [ ]     [ ]     [ ]  |         ║
                ║           |       +-------+   [ ]     [ ]  |         ║
                ║      /\\   |       |  |||  |   [ ]     [ ]  |   /\\    ║
                ║  ___|__|__|_______+-------+________________|__|__|___║
                ╠══════════════════════════════════════════════════════╣
                ║                   ACCESO AL SISTEMA                  ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Login                                         ║
                ║   [2]  Registro                                      ║
                ║                                                      ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opcion:\s""";
    }

    //Menu Usuario
    public static String mostrarMenuUsuario(String nombreUsuario) {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  Bienvenido/a %-35s    ║
                ║  Busque un alojamiento para sus próximas vacaciones  ║
                ╠══════════════════════════════════════════════════════╣
                ║                     MENÚ USUARIO                     ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Búsqueda de alojamientos                      ║
                ║   [2]  Ver mis reservas                              ║
                ║   [3]  Cancelar una reserva                          ║
                ║   [4]  Ver mi perfil                                 ║
                ║   [5]  Modificar mi perfil                           ║
                ║                                                      ║
                ╟──────────────────────────────────────────────────────╢
                ║   [6]  Cerrar sesión                                 ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opción:\s""".formatted(nombreUsuario);
    }

    //Menu Propietario
    public static String mostrarMenuPropietario(String nombrePropietario) {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  Bienvenido/a %-35s    ║
                ║  Gestione sus viviendas en alquiler                  ║
                ╠══════════════════════════════════════════════════════╣
                ║                   MENÚ PROPIETARIO                   ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Ver mis viviendas en alquiler                 ║
                ║   [2]  Editar mis viviendas                          ║
                ║   [3]  Registrar una vivienda                        ║
                ║   [4]  Ver las reservas de mis viviendas             ║
                ║   [5]  Establecer un periodo de no disponibilidad    ║
                ║   [6]  Ver mi perfil                                 ║
                ║   [7]  Modificar mi perfil                           ║
                ║                                                      ║
                ╟──────────────────────────────────────────────────────╢
                ║   [8]  Cerrar sesión                                 ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opción:\s""".formatted(nombrePropietario);
    }

    //Menu Administrador
    public static String mostrarMenuAdministrador(String nombreAdministrador) {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  Bienvenido/a %-35s    ║
                ║  Gestione su plataforma de reserva de alojamientos   ║
                ╠══════════════════════════════════════════════════════╣
                ║                  MENÚ ADMINISTRADOR                  ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Ver todas las viviendas en alquiler           ║
                ║   [2]  Ver todos los usuarios del sistema            ║
                ║   [3]  Ver todas las reservas de viviendas           ║
                ║   [4]  Cancelar una reserva                          ║
                ║   [5]  Ver mi perfil                                 ║
                ║   [6]  Modificar mi perfil                           ║
                ║                                                      ║
                ╟──────────────────────────────────────────────────────╢
                ║   [7]  Cerrar sesión                                 ║
                ║   [8]  Apagar el programa                            ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opción:\s""".formatted(nombreAdministrador);
    }

    //Menu de registro
    public static String mostrarMenuRegistro() {
        return """
                ╔════════════════════════════════════════════╗
                ║               MENÚ REGISTRO                ║
                ╠════════════════════════════════════════════╣
                ║                                            ║
                ║    [1]  Registrar un usuario               ║
                ║    [2]  Registrar un propietario           ║
                ║                                            ║
                ║────────────────────────────────────────────║
                ║    [3]  Salir                              ║
                ╚════════════════════════════════════════════╝
                Seleccione una opción:\s""";
    }

    //Menu que muestra los usuarios/propietarios registrados.
    public static String mostrarUsuariosRegistrados() {
        return """
                ╔════════════════════════════════════════════╗
                ║             MENÚ ADMINISTRADOR             ║
                ╠════════════════════════════════════════════╣
                ║                                            ║
                ║    [1]  Ver usuarios Registrados.          ║
                ║    [2]  Ver propietarios registrados.      ║
                ║                                            ║
                ║────────────────────────────────────────────║
                ║    [3]  Salir                              ║
                ╚════════════════════════════════════════════╝
                Seleccione una opción:\s""";
    }

    public static String menuPerfilAdministrador() {
        return """
                ╔════════════════════════════════════════════╗
                ║           MENÚ ADMINISTRADOR               ║
                ╠════════════════════════════════════════════╣
                ║                                            ║
                ║    [1]  Modificar nombre.                  ║
                ║    [2]  Modificar correo.                  ║
                ║    [3]  Modificar teléfono.                ║
                ║    [4]  Modificar clave.                   ║
                ║────────────────────────────────────────────║
                ║    [5]  Salir                              ║
                ╚════════════════════════════════════════════╝
                Seleccione una opción:\s""";
    }

    //Menu que muestra las opciones para editar una vivienda de un propietario
    public static String menuEditarViviendas() {
        return """
                ╔═══════════════════════════════════════════════╗
                ║            EDITAR MIS VIVIENDAS               ║
                ╠═══════════════════════════════════════════════╣
                ║                                               ║
                ║    [1]  Cambiar nombre                        ║
                ║    [2]  Cambiar localidad                     ║
                ║    [3]  Cambiar dirección                     ║
                ║    [4]  Cambiar número máx de huespedes       ║
                ║    [5]  Cambiar precio por noche              ║
                ║                                               ║
                ║───────────────────────────────────────────────║
                ║    [6]  Salir                                 ║
                ╚═══════════════════════════════════════════════╝
                Seleccione una opción:\s""";
    }

    //Menu que muestra las opciones para editar una vivienda de un propietario
    public static String menuEditarPerfil() {
        return """
                ╔═══════════════════════════════════════════════╗
                ║              EDITAR MI PERFIL                 ║
                ╠═══════════════════════════════════════════════╣
                ║                                               ║
                ║    [1]  Cambiar nombre                        ║
                ║    [2]  Cambiar email                         ║
                ║    [3]  Cambiar clave                         ║
                ║    [4]  Cambiar teléfono                      ║
                ║                                               ║
                ║───────────────────────────────────────────────║
                ║    [5]  Salir                                 ║
                ╚═══════════════════════════════════════════════╝
                Seleccione una opción:\s""";
    }

    //Tabla que muestra la informacion del administrador
    public static String pintaAdministrador(String nombreAdmin, int telAdmin, String correoAdmin , String clave) {
        return """
            ┌────────────────────────────────────────────────────────────────┐
            │ %-62s │
            ├────────────────────┬───────────────────────────────────────────┤
            │ Nombre             │ %-41s │
            │ Email              │ %-41s │
            │ Teléfono           │ %-41d │
            │ Clave              │ %-41s │
            └────────────────────┴───────────────────────────────────────────┘
            """.formatted("INFORMACION ADMINISTRADOR",nombreAdmin, correoAdmin,  telAdmin, clave );
    }

    //Menu para mostrar al usuario una reserva para pedirle confirmacion antes de crearla
    public static String pintaReserva(String nombreUsuario, String nombreVivienda, int id, int noches, LocalDate fechaEntrada,
                                      LocalDate fechaSalida, int numeroHuespedes, double precio) {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String infoVivienda = nombreVivienda + " (ID: " + id + ")";

        //Pinta para cuando es una reserva 'normal'
        return """
            ┌────────────────────────────────────────────────────────────────┐
            │ CONFIRMACIÓN DE RESERVA                                        │
            ├────────────────────┬───────────────────────────────────────────┤
            │ Usuario            │ %-41s │
            │ Vivienda           │ %-41s │
            ├────────────────────┼───────────────────────────────────────────┤
            │ Noches             │ %-41d │
            │ Entrada            │ %-41s │
            │ Salida             │ %-41s │
            │ Huéspedes          │ %-41d │
            ├────────────────────┼───────────────────────────────────────────┤
            │ Precio total       │ %-41s │
            └────────────────────┴───────────────────────────────────────────┘
            
            Desea confirmar la reserva (si/no):\s
            """.formatted(nombreUsuario, infoVivienda, noches, fechaEntrada.format(formatoFecha),
                fechaSalida.format(formatoFecha), numeroHuespedes, String.format("%,.2f €",precio));
    }
}

