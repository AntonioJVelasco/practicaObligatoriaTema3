package utils;

public class MenusPracticas {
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

    public static String mostrarMenuUsuario(String nombreUsuario) {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  Bienvenido/a %-40s,  ║
                ║  Busque un alojamiento para sus próximas vacaciones  ║
                ╠══════════════════════════════════════════════════════╣
                ║                    MENÚ PRINCIPAL                    ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Búsqueda de alojamientos                      ║
                ║   [2]  Ver mis reservas                              ║
                ║   [3]  Modificar mis reservas                        ║
                ║   [4]  Ver mi perfil                                 ║
                ║   [5]  Modificar mi perfil                           ║
                ║                                                      ║
                ╟──────────────────────────────────────────────────────╢
                ║   [6]  Cerrar sesión                                 ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opción:\s""".formatted(nombreUsuario);
    }

    public static String mostrarMenuPropietario(String nombrePropietario) {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  Bienvenido/a %-40s,  ║
                ║  Gestione sus viviendas en alquiler                  ║
                ╠══════════════════════════════════════════════════════╣
                ║                    MENÚ PRINCIPAL                    ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Ver mis viviendas en alquiler                 ║
                ║   [2]  Editar mis viviendas                          ║
                ║   [3]  Ver las reservas de mis viviendas             ║
                ║   [4]  Establecer un periodo de no disponibilidad    ║
                ║   [5]  Ver mi perfil                                 ║
                ║   [6]  Modificar mi perfil                           ║
                ║                                                      ║
                ╟──────────────────────────────────────────────────────╢
                ║   [7]  Cerrar sesión                                 ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opción:\s""".formatted(nombrePropietario);
    }

    public static String mostrarMenuAdministrador(String nombreAdministrador) {
        return """
                ╔══════════════════════════════════════════════════════╗
                ║  Bienvenido/a %-40s,  ║
                ║  Gestione su plataforma de reserva de alojamientos   ║
                ╠══════════════════════════════════════════════════════╣
                ║                    MENÚ PRINCIPAL                    ║
                ╟──────────────────────────────────────────────────────╢
                ║                                                      ║
                ║   [1]  Ver todas las viviendas en alquiler           ║
                ║   [2]  Ver todos los usuarios del sistema            ║
                ║   [3]  Ver todas las reservas de viviendas           ║
                ║   [4]  Cancelar una reserva                          ║
                ║   [5]  Ver mi perfil                                 ║
                ║   [6]  Modificar mi perfil                           ║
                ║   [7]  Apagar el programa                            ║
                ║                                                      ║
                ╟──────────────────────────────────────────────────────╢
                ║   [8]  Cerrar sesión                                 ║
                ╚══════════════════════════════════════════════════════╝
                Seleccione una opción:\s""".formatted(nombreAdministrador);
    }
}

