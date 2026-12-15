import menus.Menus;
import modelos.Propietario;
import modelos.Reserva;
import modelos.Usuario;
import modelos.Vivienda;
import utils.Utils;
import utils.Validaciones;

void main() {

   //Variables
   int opcionMenuPrincipal; //Variable que registra la opción escogida en el menú principal.
   int opcionMenuAdministrador; //Variable que registra la opcion escogida en el menu de administrador
   int opcionMenuUsuario; //Variable que registra la opcion escogida en el menu de usuario
   int opcionMenuPropietario; //Variable que registra la opcion escogida en el menu de propietario
   String emailUsuario = "", nombreUsuario = "", claveUsuario = ""; //Variables para pedir por teclado los datos al usuario
   int telefonoUsuario = 0; //Variables para pedir por teclado los datos al usuario
   String nombreAdmin = "root", claveAdmin = "root", correoAdmin = "root@gmail.com";//Datos para acceder como admin
   String respuestaUsuario = "", respuestaUsuarioSimulacion = "";
   int telAdmin = 600323456;
   int anioFecha, mesFecha, diaFecha, nochesFecha; //Variables para pedir al usuario que introduzca una fecha y una cantidad de noches
   int tipoDeLogin; //Variable que controla el tipo de usuario logeado. -1 login incorrecto. 0 ADMIN. 1 USUARIO. 2 PROPIETARIO
   int tipoDeRegistro; //Variable que recoge si se va a registrar un usuario o un propietario (o salir)
   boolean esRegistroPosible; //Variable que controla si hay usuarios o propietarios libres para poder hacer un registro.
   boolean cerrarPrograma = false; //Variable que controla el cierre del programa. Solo accesible para administrador.

   //Objetos de la clase Propietario y Usuario
   Propietario propietario1 = null, propietario2 = null, propietarioLogeado;
   Usuario usuario1 = null, usuario2 = null, usuarioLogeado;
   //Preguntamos al usuario si quiere utilizar  los datos con datos de prueba.

   respuestaUsuarioSimulacion = IO.readln("Quieres usar datos de prueba? (si/no) ");

   if (respuestaUsuarioSimulacion.equalsIgnoreCase("si") || respuestaUsuarioSimulacion.equalsIgnoreCase("s")) {
      IO.println("Creando los datos de prueba...");
      usuario1 = new Usuario("Antonio Velasco", "antonio@gmail.com", "1234", 666555444);
      propietario1 = new Propietario("Carlos Barroso", "carlos@gmail.com", "1234", 666777888);
      propietario1.crearVivienda("Piso", "Martos", "Av Europa", 5, 150);
      usuario1.crearReserva(4, LocalDate.now(), 4, propietario1.getVivienda());
      propietario2 = new Propietario("Antonio Toranzo", "toranzo@gmail.com", "1234", 661771881);
      propietario2.crearVivienda("Casa", "Martos", "Av Moris", 7, 320);

      IO.println("Datos de prueba: ");
      IO.println(usuario1.pintaSimulacion());
      IO.println(propietario1.pintaSimulacion());
      IO.println(propietario1.verVivienda());
      IO.println(propietario2.pintaSimulacion());
      IO.println(propietario2.verVivienda());
      IO.println(propietario1.verReservas());

      IO.println("""
              ╔════════════════════════════════════════════╗
              ║          INFORMACION ADMINISTRADOR         ║   
              ╠════════════════════════════════════════════╣
              ║                                            ║
              ║    Nombre: %s.                           ║
              ║    Correo: %s.                 ║
              ║    Clave: %s.                            ║
              ╚════════════════════════════════════════════╝
              """.formatted(nombreAdmin, correoAdmin, claveAdmin));

   }
   Utils.pulseTeclaParaContinuar();


   //Bucle principal que encierra el programa completo.
   do {
      Utils.limpiaPantalla();
      opcionMenuPrincipal = Integer.parseInt(IO.readln(Menus.mostrarMenuPrincipal()));
      Utils.limpiaPantalla();

      //Reinicializamos alguna variables
      tipoDeLogin = -1;
      usuarioLogeado = null;
      propietarioLogeado = null;
      esRegistroPosible = true;

      switch (opcionMenuPrincipal) {

         case 1: //Login

            IO.println(" ==== BIENVENIDO AL LOGIN ====");
            IO.println();

            //Pedimos los datos del login por teclado
            emailUsuario = IO.readln("Introduce tu emaiL: ");
            claveUsuario = IO.readln("Introduce tu clave: ");

            //Comprobamos los datos del login y asignamos a variable

            //Comprobamos si es el administrador
            if (emailUsuario.equalsIgnoreCase(nombreAdmin) && claveUsuario.equals(claveAdmin)) {
               tipoDeLogin = 0; //tipoDeLogin asignado para el ADMIN
            }
            //Comprobamos si es el usuario1
            if (usuario1 != null && emailUsuario.equalsIgnoreCase(usuario1.getEmail()) && claveUsuario.equals(usuario1.getClave())) {
               tipoDeLogin = 1; //tipoDeLogin asignado para un USUARIO
               usuarioLogeado = usuario1;
            }
            //Comprobamos si es el usuario2
            if (usuario2 != null && emailUsuario.equalsIgnoreCase(usuario2.getEmail()) && claveUsuario.equals(usuario2.getClave())) {
               tipoDeLogin = 1; //tipoDeLogin asignado para un USUARIO
               usuarioLogeado = usuario2;
            }
            //Comprobamos si es el propietario1
            if (propietario1 != null && emailUsuario.equalsIgnoreCase(propietario1.getEmail()) && claveUsuario.equals(propietario1.getClave())) {
               tipoDeLogin = 2; //tipoDeLogin asignado para un PROPIETARIO
               propietarioLogeado = propietario1;
            }
            //Comprobamos si es el propietario2
            if (propietario2 != null && emailUsuario.equalsIgnoreCase(propietario2.getEmail()) && claveUsuario.equals(propietario2.getClave())) {
               tipoDeLogin = 2; //tipoDeLogin asignado para un PROPIETARIO
               propietarioLogeado = propietario2;
            }

            //Comprobamos si el login no ha sido valido
            if (tipoDeLogin == -1) IO.println("Los datos no son correctos. Volviendo al menú principal.");

            //Una vez logeados, tenemos guardado el tipo de login, y en caso de ser un usuario o un propietario
            //Tenemos asignado en usuarioLogeado y propietarioLogeado el usuario/propietario correspondiente.
            //Los menus de administrados, usuario y propietario como tal, los sacamos fuera del switch principal.

            break;
         case 2: //Registro

            //En primer lugar pedimos al usuario que tipo de registro quiere realizar
            do {
               Utils.limpiaPantalla();
               tipoDeRegistro = Integer.parseInt(IO.readln(Menus.mostrarMenuRegistro()));

               if (tipoDeRegistro != 1 && tipoDeRegistro != 2 && tipoDeRegistro != 3) {
                  IO.println("La opción introducida no es correcta.\n");
                  Utils.pulseTeclaParaContinuar();
               }

            } while (tipoDeRegistro != 1 && tipoDeRegistro != 2 && tipoDeRegistro != 3);

            //A continuación comprobamos si hay usuarios o propietarios disponibles
            //En caso de haberlos, asignamos a que usuario o propietario vamos a asignar el registro (1 o 2)

            //Comprobamos primero los usuarios
            if (tipoDeRegistro == 1 && usuario1 != null && usuario2 != null) {
               IO.println();
               IO.println("Se ha alcanzado el límite de usuarios registrados en el sistema.");
               IO.println("No puedes registrar un nuevo usuario. Lo sentimos.");
               esRegistroPosible = false;
            }

            //Comprobamos ahora los propietarios
            if (tipoDeRegistro == 2 && propietario1 != null && propietario2 != null) {
               IO.println();
               IO.println("Se ha alcanzado el límite de propietarios registrados en el sistema.");
               IO.println("No puedes registrar un nuevo propietario. Lo sentimos.");
               esRegistroPosible = false;
            }

            //Si venimos de la opcion 3 (salir) tambien asignamos esRegistroPosible como false, para simplificar logica.
            if (tipoDeRegistro == 3) {
               IO.println("Volviendo al menú principal.");
               esRegistroPosible = false;
            }

            //Ahora comenzamos con la toma de datos. Iremos validando cada dato antes de llamar al constructor correspondiente.
            //Cuando llamemos al constructor los 4 datos (que son comunes para usuario y propietario) estarán validados.
            if (esRegistroPosible) {
               Utils.limpiaPantalla();

               if (tipoDeRegistro == 1) IO.println("Bienvenido al formulario para registrar un usuario.");
               if (tipoDeRegistro == 2) IO.println("Bienvenido al formulario para registrar un propietario");
               IO.println("________________________________________________________");
               IO.println();

               //Pedimos un correo y lo validamos
               boolean emailValido = false;
               do {
                  emailUsuario = IO.readln("Introduce tu email o 'salir': ");

                  //Comprobamos si ha introducido salir
                  if (emailUsuario.equalsIgnoreCase("Salir")) {
                     IO.println("Abandonando el proceso de registro");
                     esRegistroPosible = false;
                     emailValido = true;
                     //Comprobamos si el correo introducido es válido
                  } else if (!Validaciones.validarCorreo(emailUsuario)) {
                     IO.println("El email introducido no es un email de registro válido. Pruebe con otro distino");

                  } //Comprobamos si el correo ya está registrado por otra persona
                  else {
                     emailValido = true;
                     if (usuario1 != null && emailUsuario.equalsIgnoreCase(usuario1.getEmail())) emailValido = false;
                     if (usuario2 != null && emailUsuario.equalsIgnoreCase(usuario2.getEmail())) emailValido = false;
                     if (propietario1 != null && emailUsuario.equalsIgnoreCase(propietario1.getEmail())) emailValido = false;
                     if (propietario2 != null && emailUsuario.equalsIgnoreCase(propietario2.getEmail())) emailValido = false;

                     //Si está repetido se lo indicamos al usuario
                     if (!emailValido) {
                        IO.println();
                        IO.println("El correo indicado ya está registrado en el sistema");
                        IO.println("Revisa si el correo es correcto o ya se había registrado anteriormente");
                     }
                  }

               } while (!emailValido);
            }

            //Vuelvo a repetir la misma condición para que a partir de aqui, solo entre si se cumplen los requisitos
            //Anteriores y además el correo no es un correo ya existente en el programa
            if (esRegistroPosible) {
               boolean nombreListo = false;
               //Pedimos un nombre y lo validamos
               do {
                  nombreUsuario = IO.readln("Introduce un nombre o 'salir': ");

                  if (nombreUsuario.equalsIgnoreCase("Salir")) {
                     nombreListo = true;
                     esRegistroPosible = false;
                  } else if (!Validaciones.validarNombre(nombreUsuario)) {
                     IO.println("El nombre introducido no es valido. Pruebe con otro");
                  } else {
                     nombreListo = true;
                  }

               } while (!nombreListo);
            }
            //Pedimos una clave y la validamos
            if (esRegistroPosible) {
               boolean claveLista = false;
               String comprobacionClave = "";
               do {
                  claveUsuario = IO.readln("Introduce tu clave o 'salir': ");
                  if (claveUsuario.equalsIgnoreCase("Salir")) {
                     IO.println("Abandonando el proceso");
                     esRegistroPosible = false;
                     claveLista = true;
                  } else if (!Validaciones.validarClave(claveUsuario)) {
                     IO.println("La clave introducida no es valida. Prueba con otra distina");
                  } else {
                     comprobacionClave = IO.readln("Introduce de nuevo la clave o 'salir': ");
                     if (comprobacionClave.equalsIgnoreCase("Salir")) {
                        IO.println("Abandonado el proceso de registro");
                        esRegistroPosible = false;
                        claveLista = true;
                     } else if (!claveUsuario.equals(comprobacionClave)) {
                        IO.println("Las claves no coinciden. Vuelve a intentarlo");
                     } else {
                        claveLista = true;
                     }
                  }
               } while (!claveLista);
            }
            //Pedimos el teléfono y lo validamos.
            if (esRegistroPosible) {
               boolean telefonoListo = false;
               do {
                  String stringTelefono = IO.readln("Introduce tu número de teléfono o 'salir': ");
                  if (stringTelefono.equals("Salir")) {
                     IO.println("Abandonando el proceso de registro");
                     telefonoListo = true;
                     esRegistroPosible = false;
                  } else {

                     telefonoUsuario = Integer.parseInt(stringTelefono);
                     if (!Validaciones.validarTelefono(telefonoUsuario)) {
                        IO.println("El teléfono introducido no es valido. Pruebe con otro distinto.");
                     } else {
                        telefonoListo = true;
                     }
                  }
               } while (!telefonoListo);
            }
            //Ahora procedemos a crear el usuario o el propietario
            if (esRegistroPosible) {
               if (tipoDeRegistro == 1) {
                  if (usuario1 == null)
                     usuario1 = new Usuario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                  else usuario2 = new Usuario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                  IO.println("\nUsuario registrado correctamente.");
               }
               if (tipoDeRegistro == 2) {
                  if (propietario1 == null)
                     propietario1 = new Propietario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                  else propietario2 = new Propietario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                  IO.println("\nPropietario registrado correctamente");
               }

            }


            break;
         default: //Opción incorrecta
            IO.println("La opción introducida no es correcta.");
            break;
      }

      //Una vez salimos del switch del main principal, comprobamos que menu mostrar al usuario en funcion del tipo
      //de login que se haya realizado

      //Comprobamos si ha logeado un administrador
      if (tipoDeLogin == 0) {

         //Bucle del menu de administrador
         do {
            Utils.limpiaPantalla();
            opcionMenuAdministrador = Integer.parseInt(IO.readln(Menus.mostrarMenuAdministrador(nombreAdmin)));
            Utils.limpiaPantalla();

            switch (opcionMenuAdministrador) {
               case 1: //Ver todas las viviendas de alquiler
                  //Creamos una variable para ver si hay viviendas.
                  boolean hayVivienda = false;
                  boolean existePropietario = false;
                  //Comprobamos que existen los propietarios.

                  if (propietario1 != null) {
                     existePropietario = true;
                     if (propietario1.getVivienda() != null) {
                        hayVivienda = true;
                        IO.println(propietario1.verVivienda());
                     }
                  }
                  if (propietario2 != null) {

                     existePropietario = true;
                     if (propietario2.getVivienda() != null) {
                        hayVivienda = true;
                        IO.println(propietario2.verVivienda());
                     }
                  }
                  if (!existePropietario) IO.println("No hay propietarios registrados");
                  if (!hayVivienda) IO.println("No hay viviendas en alquiler");
                  break;
               case 2: //Ver todos los usuarios del sistema
                  int op = 0;

                  do {
                     op = Integer.parseInt(IO.readln(Menus.mostrarUsuariosRegistrados()));

                     switch (op) {

                        case 1:
                           //Comprobamos que existen usuarios registrados si es que sí los mostramos.
                           if (usuario1 == null && usuario2 == null)
                              IO.println("No hay ningún usuario registrado");
                           if (usuario1 != null) {
                              IO.println();
                              IO.println(usuario1.pinta());
                           }
                           if (usuario2 != null) {
                              IO.println();
                              IO.println(usuario2.pinta());
                           }
                           break;
                        case 2:
                           //Comprobamos que existen propietarios registrados si es que sí los mostramos.
                           if (propietario1 == null && propietario2 == null)
                              IO.println("No hay ningún propietario registrado");
                           if (propietario1 != null) {
                              IO.println();
                              IO.println(propietario1.pinta());
                           }
                           if (propietario2 != null) {
                              IO.println();
                              IO.println(propietario2.pinta());
                           }
                           break;
                        case 3:
                           break;
                        default:
                           IO.println("Opción no valida");
                           break;
                     }
                     if (op != 3) Utils.pulseTeclaParaContinuar();

                  } while (op != 3);
                  break;
               case 3: //Ver todas las reservas de viviendas
                  if (propietario1 == null && propietario2 == null) IO.println("No existen propietarios");

                  if (propietario1 != null && propietario1.getVivienda() != null) {
                     IO.println("Propietario %d %s:".formatted(propietario1.getIdentificador(),propietario1.getNombre()));
                     IO.println(propietario1.verReservas());
                  }

                  IO.println();

                  if (propietario2 != null && propietario2.getVivienda() != null) {
                     IO.println("Propietario %d %s:".formatted(propietario2.getIdentificador(),propietario2.getNombre()));
                     IO.println(propietario2.verReservas());
                  }

                  break;
               case 4: //Cancelar una reserva

                  int idReserva = 0;
                  int idUsario = 0;
                  Usuario usuarioEncontrado = null;
                  Reserva reservaEncontrada = null;
                  //Comprobamos que existe al menos un usuario encontraro
                  if (usuario1 == null && usuario2 == null) {
                     IO.println("No hay usuarios registrados en el sistema.");
                     break;
                  }

                  if (usuario1 != null) {
                     IO.println();
                     IO.println(usuario1.pinta());
                  }
                  if (usuario2 != null) {
                     IO.println();
                     IO.println(usuario2.pinta());
                  }

                  //Pedimos el ID del usuario.

                  idUsario = Integer.parseInt(IO.readln("Introduce el ID del usuario: "));

                  if (usuario1 != null && usuario1.getIdentificador() == idUsario) {
                     usuarioEncontrado = usuario1;
                  } else if (usuario2 != null && usuario2.getIdentificador() == idUsario) {
                     usuarioEncontrado = usuario2;
                  }

                  //Informamos si no encontramos ningún usuario que coincida con ese ID

                  if (usuarioEncontrado == null) {
                     IO.println("No exite Usuarios con el ID: %d".formatted(idUsario));
                     break;
                  }

                  //Comprobamos que el usuario tiene reservas

                  if (usuarioEncontrado.getReserva1() == null && usuarioEncontrado.getReserva2() == null) {
                     IO.println("El usuario: %s no tiene reservas.".formatted(usuarioEncontrado.getNombre()));
                     break;
                  }

                  //Mostramos las reservas que tiene el usuario encontrado.

                  IO.println(usuarioEncontrado.verReservas());

                  idReserva = Integer.parseInt(IO.readln("Introduce el ID de la reserva: "));
                  //Vamos a buscar esa reserva y guardarla en un objeto tipo reserva para trabajar con ella
                  reservaEncontrada = usuarioEncontrado.encontrarReservaPorId(idReserva);
                  //Si no encontramos ninguna reserva informamos.
                  if (reservaEncontrada == null) {
                     IO.println("No se ha encontrado ninguna reserva con el ID: %d.".formatted(idReserva));
                     break;
                  }

                  //Una vez encontrada la reserva confirmamos al usuario si quiere cancelarla y la cancelamos tanto del usuario como de la reserva.

                  String respuestaCancelacion = IO.readln("¿Estás seguro que quieres cancelar la reserva? (Si/No): ");

                  if (respuestaCancelacion.equalsIgnoreCase("si") || respuestaCancelacion.equalsIgnoreCase("s")) {
                     // Almacenamos la Vivienda que está asociada a esa reserva.

                     Vivienda viviendaEncontrada = reservaEncontrada.getVivienda();
                     //Si Existe esa vivienda...
                     if (viviendaEncontrada != null && viviendaEncontrada.cancelarReserva(reservaEncontrada)) {

                        //Comprobamos si se puede cancelar o no la reserva.
                        if (usuarioEncontrado.cancelarReserva(idReserva))
                           IO.println("Cancelación de la reserva realizada correctamente");
                        else IO.println("No se ha podido cancelar la reserva");
                     } else
                        IO.println("No se ha podido cancelar la reserva");
                  } else {
                     IO.println("Cancelación abortada");
                  }
                  break;
               case 5: //Ver mi perfil
                  //

                  IO.println("""
                          ╔════════════════════════════════════════════╗
                          ║          INFORMACION ADMINISTRADOR         ║
                          ╠════════════════════════════════════════════╣
                          ║                                            ║
                          ║   Nombre: %-20s             ║
                          ║   Teléfono: %9d                      ║
                          ║   Correo: %-20s             ║
                          ║                                            ║
                          ╚════════════════════════════════════════════╝
                          """.formatted(nombreAdmin, telAdmin, correoAdmin));
                  break;
               case 6: //Modificar mi perfil
                  int opModificarPerfil = 0;
                  //todo Decidir si creamos un flujo infinito hasta que el usuario ponga bien los datos.
                  do {
                     opModificarPerfil = Integer.parseInt(IO.readln(Menus.menuPerfilAdministrador()));
                     switch (opModificarPerfil) {
                        case 1:
                           //Opción para modificar el nombre del administrador
                           String nombreAdministrador, nuevoNombreAdministrador, repeticionNuevoNombreAdministrador;
                           //Primero pedimos el nombre actual
                           nombreAdministrador = IO.readln("Introduce el nombre actual: ");
                           //Comparamos si el nombre introducido es el nombre que tiene el administrador
                           if (nombreAdministrador.equalsIgnoreCase(nombreAdmin)) {
                              //Si coincide le pedimos que ingrese el nuevo nombre
                              nuevoNombreAdministrador = IO.readln("Introduce el nuevo nombre: ");
                              repeticionNuevoNombreAdministrador = IO.readln("Vuelve a introducir el nuevo nombre: ");
                              //Si coincide las dos peticiones
                              if (nuevoNombreAdministrador.equalsIgnoreCase(repeticionNuevoNombreAdministrador)) {
                                 nombreAdmin = nuevoNombreAdministrador;
                                 IO.println("Nombre modificado correctamente.");
                                 IO.println("Nombre del administrador: " + nombreAdmin);
                              } else IO.println("Error al introducir el nombre nuevo");
                           } else {
                              IO.println("Error al introducir el nombre actual.");
                           }
                           break;
                        case 2:
                           //Opción para modificar el correo del administrador.
                           String correoAdministrador, correoNuevoAdministrador, repCorreoNuevoAdministrador;
                           correoAdministrador = IO.readln("Introduce tu correo actual: ");

                           //Primero comprobamos que el correo que introducimos por pantalla es del admin actual
                           if (!correoAdministrador.equalsIgnoreCase(correoAdmin)) {
                              IO.println("El correo actual no coincide con el del administrador");

                           } else {
                              correoNuevoAdministrador = IO.readln("Introduce el correo electrónico nuevo: ");
                              //Ahora validamos el nuevo correo electrónico.

                              if (Validaciones.validarCorreo(correoNuevoAdministrador)) {
                                 //Ahora comprobamos que el nuevo correo no esté registrado en nuestro sistema.
                                 boolean emailValido = true;
                                 if (usuario1 != null && emailUsuario.equalsIgnoreCase(usuario1.getEmail())) emailValido = false;
                                 if (usuario2 != null && emailUsuario.equalsIgnoreCase(usuario2.getEmail())) emailValido = false;
                                 if (propietario1 != null && emailUsuario.equalsIgnoreCase(propietario1.getEmail())) emailValido = false;
                                 if (propietario2 != null && emailUsuario.equalsIgnoreCase(propietario2.getEmail())) emailValido = false;

                                 if (emailValido) {
                                    //Si no está pedimos al usuario que repita el correo para confirmar.
                                    repCorreoNuevoAdministrador = IO.readln("Introduce de nuevo el correo: ");
                                    if (correoNuevoAdministrador.equalsIgnoreCase(repCorreoNuevoAdministrador)) {
                                       //Si coincide los dos correos , realizamos la modificación
                                       correoAdmin = correoNuevoAdministrador;
                                       IO.println("Correo modificado correctamente");
                                    } else
                                       //En caso de que no coincida informamos.
                                       IO.println("No se ha podido modificar el correo, los correos nuevos no coinciden");
                                 } else
                                    //Si el correo nuevo ya está registrado, informamos.
                                    IO.println("El correo introducido ya está registrado en nuestro sistemas.");

                              } else {
                                 // Si no cumple la validación del correo informamos.
                                 IO.println("Error al introducir el nuevo correo.");
                              }
                           }
                           break;
                        case 3:
                           //Opción para modificar el teléfono del administrador.
                           int telAdministrador, telNuevoAdmin, repTelNuevoAdmin;
                           //Pedimos el telefono actual del administrador.
                           telAdministrador = Integer.parseInt(IO.readln("Introduce tu telefono actual: "));
                           if (telAdministrador != telAdmin) {
                              IO.println("El telefono introducido no coincide con el actual");
                           } else {
                              //Pedimos el nuevo número de telefono.
                              telNuevoAdmin = Integer.parseInt(IO.readln("Introduce el nuevo número de teléfono"));

                              if (Validaciones.validarTelefono(telNuevoAdmin)) {
                                 //Si pasa la validación del número, comprobamos que él número no esté en nuestro sistema.

                                 if (Validaciones.esNumeroNoRepetido(telNuevoAdmin, usuario1, usuario2, propietario1, propietario2)) {
                                    //Le pedimos que repita el número de teléfono.
                                    repTelNuevoAdmin = Integer.parseInt(IO.readln("Introduce de nuevo el número de teléfono"));
                                    if (telNuevoAdmin == repTelNuevoAdmin) {
                                       telAdmin = telNuevoAdmin;
                                       IO.println("Número de telefono modificado Correctamente.");
                                    } else IO.println("Error, los números de telefono no coinciden");
                                 } else
                                    IO.println("El número de telefono introducido se encuentra registrado en nuestro sistema.");
                              } else {
                                 IO.println("Error al introducir el número de telefono");
                              }
                           }
                           break;
                        case 4:
                           //Opción para modificar la clave del administrador.
                           String claveAdministrador, nuevaClaveAdministrador, repClaveAdministrador;

                           claveAdministrador = IO.readln("Introduce la clave actual: ");

                           //Comprobamos que la clave es la misma que la del administrador.

                           if (claveAdministrador.equals(claveAdmin)) {
                              //Le pedimos la clave nueva
                              nuevaClaveAdministrador = IO.readln("Introduce la clave nueva: ");
                              //Comprobamos que la clave nueva no es la misma que la actual.
                              if (claveAdministrador.equals(nuevaClaveAdministrador)) {
                                 IO.println("La clave actual coincide con la nueva.");
                              } else {
                                 //Validamos esa clave
                                 if (Validaciones.validarClave(nuevaClaveAdministrador)) {
                                    //Si pasa la validación le pedimos que la repita

                                    repClaveAdministrador = IO.readln("Introduce de nuevo la clave: ");
                                    if (nuevaClaveAdministrador.equals(repClaveAdministrador)) {
                                       claveAdmin = nuevaClaveAdministrador;
                                       IO.println("Clave modificada correctamente.");
                                       opcionMenuAdministrador = 7;
                                       opModificarPerfil = 5;
                                    } else IO.println("Las claves no coindicen");
                                 } else IO.println("Error al introducir la clave.");
                              }
                           } else IO.println("La clave no coincide con la del administrador.");
                           break;
                        case 5:
                           IO.println("Saliendo del menu Administrador.");
                           break;
                        default:
                           IO.println("Opción no valida");
                           break;
                     }
                     if (opModificarPerfil != 5) {
                        IO.println();
                        Utils.pulseTeclaParaContinuar();
                        Utils.limpiaPantalla();
                     }
                  } while (opModificarPerfil != 5);
                  break;
               case 7: //Cerrar sesión (volver al menú principal)
                  IO.println("Sesión cerrada. Volviendo al menú principal.");
                  break;
               case 8: //Apagar el programa
                  cerrarPrograma = true;
                  IO.println("Apagando el programa. Gracias por utilizarlo");
                  break;
               default: //Opción incorrecta
                  IO.println("La opción introducida no es correcta.");
                  break;
            }

            //Cuando sea un cierre de sesión o apagar programa, no mostramos el pulse tecla para continuar.
            if (opcionMenuAdministrador != 7 && opcionMenuAdministrador != 8) {
               IO.println();
               Utils.pulseTeclaParaContinuar();
            }


         } while (opcionMenuAdministrador != 7 && opcionMenuAdministrador != 8);

      }

      //Comprobamos si ha logeado un usuario
      if (tipoDeLogin == 1) {

         //Bucle del menu de usuario
         do {

            Utils.limpiaPantalla();
            opcionMenuUsuario = Integer.parseInt(IO.readln(Menus.mostrarMenuUsuario(usuarioLogeado.getNombre())));
            Utils.limpiaPantalla();

            switch (opcionMenuUsuario) {
               case 1: //Busqueda de alojamientos

                  String localidadBuscar;
                  LocalDate fechaEntrada;
                  LocalDate fechaSalida;
                  int nochesEstancia = 0;
                  int numeroHuespedes = 0;

                  //Comprobamos si tiene hueco para realizar una nueva reserva.
                  if (usuarioLogeado.getReserva1() != null && usuarioLogeado.getReserva2() != null) {
                     IO.println("No puedes realizar nuevas reservas. Has superado el límite de reservas registradas.");
                     break;
                  }

                  //Pedimos la localidad sobre la que buscar el alojamiento
                  localidadBuscar = IO.readln("Introduzca una ciudad para buscar: ");

                  //Pedimos la fecha de entrada al alojamiento y lo validamos
                  do {
                     String fechaString = IO.readln("Introduzca la fecha de entrada (dd/mm/yyyy): ");
                     fechaEntrada = Validaciones.validarFecha(fechaString);

                     if (fechaEntrada == null)
                        IO.println("Fecha no válida. Escribe una fecha real en formato dd/mm/yyyy");
                     else if (LocalDate.now().isAfter(fechaEntrada))
                        IO.println("La fecha introducida no puede ser anterior al día de hoy.");

                  } while (fechaEntrada == null || LocalDate.now().isAfter(fechaEntrada));

                  //Pedimos la fecha de salida del alojamiento y lo validamos
                  do {
                     String fechaString = IO.readln("Introduzca la fecha de salida (dd/mm/yyyy): ");
                     fechaSalida = Validaciones.validarFecha(fechaString);

                     if (fechaSalida == null)
                        IO.println("Fecha no válida. Escribe una fecha real en formato dd/mm/yyyy");
                     else {
                        nochesEstancia = (int) ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
                        if (nochesEstancia <= 0)
                           IO.println("La fecha de salida tiene que ser al menos un día después de la de entrada.");
                     }

                  } while (fechaEntrada == null || nochesEstancia <= 0);

                  //Pedimos el número de huespedes que van a alojarse
                  do {
                     numeroHuespedes = Integer.parseInt(IO.readln("Introduce el número de huespedes que se van a alojar: "));

                     if (numeroHuespedes <= 0) IO.println("El número de huespedes ha de ser mayor o igual que 1.");
                  } while (numeroHuespedes <= 0);

                  Utils.mostrarBuscandoAlojamientos();

                  //Ahora preparamos algunas variables para la busqueda de alojamientos
                  int alojamientosDisponibilidadEncontrados = 0;
                  //Controlamos que alojamientos van a ser reservables por el usuario (cumplan todos los requisitos)
                  boolean alojamiento1Reservable = false;
                  boolean alojamiento2Reservable = false;
                  //Controlamos si hay alojamientos en la zona, pero que no estan disponibles en esas fechas
                  boolean alojamiento1NoDisponible = false;
                  boolean alojamiento2NoDisponible = false;
                  //Controlamos si hay alojamientos en la zona, pero que tienen un max de huespedes menor
                  boolean alojamiento1MenosHuespedes = false;
                  boolean alojamiento2MenosHuespedes = false;
                  Reserva reservaConsulta;

                  //Buscamos en primera instancia las reservas disponibles para facilitar luego la busqueda.
                  //Comprobamos que existe propietario, existe la vivienda registrada, coincide la localidad
                  //y que las distintas reservas de esa vivienda estan libres. Si falla cualquier cosa, es false.
                  boolean reserva1Disponible = propietario1 != null && propietario1.getVivienda() != null &&
                          propietario1.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                          propietario1.getVivienda().getReserva1() == null;
                  boolean reserva2Disponible = propietario1 != null && propietario1.getVivienda() != null &&
                          propietario1.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                          propietario1.getVivienda().getReserva2() == null;
                  boolean reserva3Disponible = propietario2 != null && propietario2.getVivienda() != null &&
                          propietario2.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                          propietario2.getVivienda().getReserva1() == null;
                  boolean reserva4Disponible = propietario2 != null && propietario2.getVivienda() != null &&
                          propietario2.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                          propietario2.getVivienda().getReserva2() == null;

                  //Pintamos alojamientos con disponibilidad

                  IO.println("Alojamientos con disponibilidad:");
                  //Comprobamos la vivienda del propietario 1
                  //Con numeroHuespedes dentro de rango
                  if (propietario1 != null && propietario1.getVivienda() != null &&
                          numeroHuespedes <= propietario1.getVivienda().getNumeroMaxHuespedes()) {
                     if (reserva1Disponible && reserva2Disponible) {
                        alojamiento1Reservable = true;
                        IO.println(propietario1.verVivienda());
                        alojamientosDisponibilidadEncontrados++;
                     } else if (reserva1Disponible && !propietario1.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento1Reservable = true;
                        IO.println(propietario1.verVivienda());
                        alojamientosDisponibilidadEncontrados++;
                     } else if (reserva2Disponible && !propietario1.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento1Reservable = true;
                        IO.println(propietario1.verVivienda());
                        alojamientosDisponibilidadEncontrados++;
                     }
                     else if (propietario1 != null && propietario1.getVivienda() != null && (reserva1Disponible || reserva2Disponible))
                        alojamiento1NoDisponible = true;
                  }
                  else if ((propietario1 != null && propietario1.getVivienda() != null)) {  //Con menor numeroHuespedes (guardamos para pintar despues)
                     if (reserva1Disponible && reserva2Disponible) {
                        alojamiento1MenosHuespedes = true;
                     } else if (reserva1Disponible && !propietario1.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento1MenosHuespedes = true;
                     } else if (reserva2Disponible && !propietario1.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento1MenosHuespedes = true;
                     }
                  }

                  //Comprobamos la vivienda del propietario 2
                  //Con numeroHuespedes dentro de rango
                  if (propietario2 != null && propietario2.getVivienda() != null &&
                          numeroHuespedes <= propietario2.getVivienda().getNumeroMaxHuespedes()) {
                     if (reserva3Disponible && reserva4Disponible) {
                        alojamiento2Reservable = true;
                        IO.println(propietario2.verVivienda());
                        alojamientosDisponibilidadEncontrados++;
                     } else if (reserva3Disponible && !propietario2.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento2Reservable = true;
                        IO.println(propietario2.verVivienda());
                        alojamientosDisponibilidadEncontrados++;
                     } else if (reserva4Disponible && !propietario2.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento2Reservable = true;
                        IO.println(propietario2.verVivienda());
                        alojamientosDisponibilidadEncontrados++;
                     }
                     else if (propietario2 != null && propietario2.getVivienda() != null && (reserva1Disponible || reserva2Disponible))
                        alojamiento2NoDisponible = true;
                  }
                  else if (propietario2 != null && propietario2.getVivienda() != null) { //Con menor numeroHuespedes (guardamos para pintar despues)
                     if (reserva3Disponible && reserva4Disponible) {
                        alojamiento2MenosHuespedes = true;
                     } else if (reserva3Disponible && !propietario2.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento2MenosHuespedes = true;
                     } else if (reserva4Disponible && !propietario2.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                        alojamiento2MenosHuespedes = true;
                     }
                  }

                  //Comprobamos si no ha encontrado ningun alojamiento
                  if (alojamientosDisponibilidadEncontrados == 0)
                     IO.println("No hay alojamientos con disponibilidad en esas fechas.");

                  //Pintamos alojamientos con sin disponibilidad para esas fechas
                  if (alojamiento1NoDisponible || alojamiento2NoDisponible) {
                     IO.println();
                     IO.println("Alojamientos sin disponibilidad para esas fechas: ");
                     if (alojamiento1NoDisponible) IO.println(propietario1.verVivienda());
                     if (alojamiento2NoDisponible) IO.println(propietario2.verVivienda());
                  }

                  //Pintamos alojamientos con disponibilidad para menor número de huespedes
                  if (alojamiento1MenosHuespedes || alojamiento2MenosHuespedes) {
                     IO.println();
                     IO.println("Alojamientos para menos huespedes de los que buscas: ");
                     if (alojamiento1MenosHuespedes) IO.println(propietario1.verVivienda());
                     if (alojamiento2MenosHuespedes) IO.println(propietario2.verVivienda());
                  }

                  //Ahora le pedimos al usuario que vivienda quiere reservar entre las que hay disponibles
                  if (alojamientosDisponibilidadEncontrados == 0) {
                     IO.println("No puedes realizar una reserva al no haber alojamientos disponibles");
                     IO.println("Pruebe de nuevo con otros datos de busqueda");
                  }
                  else {

                     int idAlojamientoReserva;
                     boolean finOperacionReservar = false;
                     int reservaElegida;
                     do {

                        reservaElegida = 0;
                        respuestaUsuario = IO.readln("Introduce la ID del alojamiento que desea reservar" +
                                "o 'salir' para cancelar: ");
                        if (respuestaUsuario.equalsIgnoreCase("salir")) {
                           IO.println("Operación abortada. Volviendo al menú");
                           finOperacionReservar = true;
                        }
                        else {
                           idAlojamientoReserva = Integer.parseInt(respuestaUsuario);
                           //Comprobamos si coincide con una id de alojamiento disponible
                           if (alojamiento1Reservable && idAlojamientoReserva == propietario1.getVivienda().getIdentificador()) reservaElegida = 1;
                           else if (alojamiento2Reservable && idAlojamientoReserva == propietario2.getVivienda().getIdentificador()) reservaElegida = 2;
                           else IO.println("El ID introducido no coincide con ninguna propiedad disponible.");
                        }

                     } while (!finOperacionReservar && reservaElegida == 0);

                     if (!finOperacionReservar) {
                        Vivienda viviendaReserva = null;
                        if (reservaElegida == 1) viviendaReserva = propietario1.getVivienda();
                        if (reservaElegida == 2) viviendaReserva = propietario2.getVivienda();
                        String confirmarReserva = IO.readln(Menus.pintaReserva(usuarioLogeado.getNombre(),viviendaReserva.getNombre(),
                                viviendaReserva.getIdentificador(),nochesEstancia,fechaEntrada,fechaSalida,numeroHuespedes,
                                nochesEstancia * viviendaReserva.getPrecioNoche()));
                        if (confirmarReserva.equalsIgnoreCase("s") || confirmarReserva.equalsIgnoreCase("si")) {
                           usuarioLogeado.crearReserva(nochesEstancia,fechaEntrada,numeroHuespedes,viviendaReserva);
                           IO.println("La reserva se ha realizado correctamente.");
                        }


                        else
                           IO.println("Se ha abortado la reserva. Volviendo al menú principal");
                     }
                  }




                  break;
               case 2: //Ver mis reservas

                  IO.println(usuarioLogeado.verReservas());

                  break;
               case 3: //Cancelar una reserva

                  //Variables para la busqueda de la reserva
                  int idReserva = 0;
                  Reserva reservaEncontrada = null;

                  //Comprobamos que el usuario tiene reservas

                  if (usuarioLogeado.getReserva1() == null && usuarioLogeado.getReserva2() == null) {
                     IO.println("No tiene ninguna reserva activa.");
                     break;
                  }

                  //Mostramos las reservas que tiene el usuario encontrado.

                  IO.println(usuarioLogeado.verReservas());

                  idReserva = Integer.parseInt(IO.readln("Introduce el ID de la reserva: "));
                  //Vamos a buscar esa reserva y guardarla en un objeto tipo reserva para trabajar con ella
                  reservaEncontrada = usuarioLogeado.encontrarReservaPorId(idReserva);
                  //Si no encontramos ninguna reserva informamos.
                  if (reservaEncontrada == null) {
                     IO.println("No se ha encontrado ninguna reserva con el ID: %d.".formatted(idReserva));
                     break;
                  }

                  //Una vez encontrada la reserva confirmamos al usuario si quiere cancelarla y la cancelamos tanto del usuario como de la reserva.

                  String respuestaCancelacion = IO.readln("¿Estás seguro que quieres cancelar la reserva? (Si/No): ");

                  if (respuestaCancelacion.equalsIgnoreCase("si") || respuestaCancelacion.equalsIgnoreCase("s")) {
                     // Almacenamos la Vivienda que está asociada a esa reserva.

                     Vivienda viviendaEncontrada = reservaEncontrada.getVivienda();
                     //Si Existe esa vivienda...
                     if (viviendaEncontrada != null && viviendaEncontrada.cancelarReserva(reservaEncontrada)) {

                        //Comprobamos si se puede cancelar o no la reserva.
                        if (usuarioLogeado.cancelarReserva(idReserva))
                           IO.println("Cancelación de la reserva realizada correctamente");
                        else IO.println("No se ha podido cancelar la reserva");
                     } else
                        IO.println("No se ha podido cancelar la reserva");
                  } else {
                     IO.println("Cancelación abortada");
                  }

                  break;
               case 4: //Ver mi perfil

                  IO.println(usuarioLogeado.pinta());

                  break;
               case 5: //Modificar mi perfil

                  int op = 0;

                  do {

                     Utils.limpiaPantalla();
                     op = Integer.parseInt(IO.readln(Menus.menuEditarPerfil()));
                     Utils.limpiaPantalla();

                     //Reiniciamos variable que controla cuando un dato se ha cambiado o se ha escrito "salir"
                     boolean finCambioDato = false;
                     respuestaUsuario = "";

                     switch (op) { //Opciones del menú para editar los datos del usuario
                        case 1: //Cambiar nombre

                           String nombreNuevo;

                           do {
                              nombreNuevo = IO.readln("Introduce el nombre nuevo: ");
                              if (nombreNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                              if (!finCambioDato && !usuarioLogeado.cambiarNombre(nombreNuevo))
                                 IO.println("El nombre introducido no es válido. " +
                                         "Prueba de nuevo o escribe 'salir' para volver atrás.");
                              else if (!finCambioDato && usuarioLogeado.cambiarNombre(nombreNuevo)) {
                                 IO.println("Se ha cambiado el nombre con exito.");
                                 finCambioDato = true;
                              }

                           } while (!finCambioDato);
                           break;

                        case 2: //Cambiar email

                           String emailNuevo;

                           do {
                              emailNuevo = IO.readln("Introduce el email nuevo: ");
                              if (emailNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                              if (!finCambioDato && !usuarioLogeado.cambiarEmail(emailNuevo))
                                 IO.println("El email introducido no es válido. " +
                                         "Prueba de nuevo o escribe 'salir' para volver atrás.");
                              else if (!finCambioDato && usuarioLogeado.cambiarEmail(emailNuevo)) {
                                 IO.println("Se ha cambiado el email con exito.");
                                 finCambioDato = true;
                              }

                           } while (!finCambioDato);
                           break;

                        case 3: //Cambiar clave

                           String claveNueva;
                           String claveComprobacion;

                           do {
                              claveUsuario = IO.readln("Introduce tu clave actual o 'salir' para cancelar: ");

                              //Comprobamos si introduce salir, para poner la bandera a true y no hacer el resto del bloque
                              if (claveUsuario.equalsIgnoreCase("salir"))
                                 finCambioDato = true;
                              else {
                                 //Comprobamos si la clave coincide con la actual.
                                 if (!claveUsuario.equals(usuarioLogeado.getClave()))
                                    IO.println("La clave introducida no coincide con tu clave.");

                                 else {
                                    claveNueva = IO.readln("Introduce la clave nueva: ");
                                    claveComprobacion = IO.readln("Repite la clave nueva: ");

                                    //Comprobamos si ambas claves son coincidentes
                                    if (!claveNueva.equals(claveComprobacion))
                                       IO.println("Las claves no coinciden. No se ha podido cambiar la contraseña.");

                                       //Comprobamos si la clave es válida
                                    else if (!usuarioLogeado.cambiarClave(claveNueva))
                                       IO.println("La clave introducida no es válida. No se ha podido cambir la contraseña");

                                    else
                                       IO.println("La clave se ha cambiado con éxito");

                                    finCambioDato = true;

                                 }

                              }

                           } while (!finCambioDato);

                           break;
                        case 4: //Cambiar el numero de teléfono

                           int telefonoNuevo = 0;

                           do {
                              //Lo recojo primero en una variable respuestaUsuario ya que no puedo guardar
                              //En un int el que el usuario escriba "salir"
                              respuestaUsuario = IO.readln("Introduce el teléfono nuevo: ");
    //Variables
    int opcionMenuPrincipal; //Variable que registra la opción escogida en el menú principal.
    int opcionMenuAdministrador; //Variable que registra la opcion escogida en el menu de administrador
    int opcionMenuUsuario; //Variable que registra la opcion escogida en el menu de usuario
    int opcionMenuPropietario; //Variable que registra la opcion escogida en el menu de propietario
    String emailUsuario = "", nombreUsuario = "", claveUsuario = ""; //Variables para pedir por teclado los datos al usuario
    int telefonoUsuario = 0; //Variables para pedir por teclado los datos al usuario
    String nombreAdmin = "root", claveAdmin = "root", correoAdmin = "root@gmail.com";//Datos para acceder como admin
    String respuestaUsuario = "", respuestaUsuarioSimulacion = "";
    int telAdmin = 600323456;
    int anioFecha, mesFecha, diaFecha, nochesFecha; //Variables para pedir al usuario que introduzca una fecha y una cantidad de noches
    int tipoDeLogin; //Variable que controla el tipo de usuario logeado. -1 login incorrecto. 0 ADMIN. 1 USUARIO. 2 PROPIETARIO
    int tipoDeRegistro; //Variable que recoge si se va a registrar un usuario o un propietario (o salir)
    boolean esRegistroPosible; //Variable que controla si hay usuarios o propietarios libres para poder hacer un registro.
    boolean cerrarPrograma = false; //Variable que controla el cierre del programa. Solo accesible para administrador.

    //Objetos de la clase Propietario y Usuario
    Propietario propietario1 = null, propietario2 = null, propietarioLogeado;
    Usuario usuario1 = null, usuario2 = null, usuarioLogeado;
    //Preguntamos al usuario si quiere utilizar  los datos con datos de prueba.

    respuestaUsuarioSimulacion = IO.readln("Quieres usar datos de prueba? (si/no) ");

    if (respuestaUsuarioSimulacion.equalsIgnoreCase("si") || respuestaUsuarioSimulacion.equalsIgnoreCase("s")) {

        IO.print("Creando los datos de prueba");
        Utils.tiempoEsperaSimulacion();
        usuario1 = new Usuario("Antonio Velasco", "antonio@gmail.com", "1234", 666555444);
        propietario1 = new Propietario("Carlos Barroso", "carlos@gmail.com", "1234", 666777888);
        propietario1.crearVivienda("Casa", "Martos", "Calle sin nombre", 5, 40);
        usuario1.crearReserva(4, LocalDate.now(), 4, propietario1.getVivienda());
        IO.println("Datos de prueba: ");
        IO.println(usuario1.pintaSimulacion());
        IO.println(propietario1.pintaSimulacion());
        IO.println(propietario1.verVivienda());
        IO.println(propietario1.verReservas());
        IO.println(Menus.pintaAdministrador(nombreAdmin, telAdmin, correoAdmin, claveAdmin));
    }
    Utils.pulseTeclaParaContinuar();


    //Bucle principal que encierra el programa completo.
    do {
        Utils.limpiaPantalla();
        opcionMenuPrincipal = Integer.parseInt(IO.readln(Menus.mostrarMenuPrincipal()));
        Utils.limpiaPantalla();

        //Reinicializamos alguna variables
        tipoDeLogin = -1;
        usuarioLogeado = null;
        propietarioLogeado = null;
        esRegistroPosible = true;

        switch (opcionMenuPrincipal) {

            case 1: //Login

                IO.println(" ==== BIENVENIDO AL LOGIN ====");
                IO.println();

                //Pedimos los datos del login por teclado
                emailUsuario = IO.readln("Introduce tu emaiL: ");
                claveUsuario = IO.readln("Introduce tu clave: ");

                //Comprobamos los datos del login y asignamos a variable

                //Comprobamos si es el administrador
                if (emailUsuario.equalsIgnoreCase(nombreAdmin) && claveUsuario.equals(claveAdmin)) {
                    tipoDeLogin = 0; //tipoDeLogin asignado para el ADMIN
                }
                //Comprobamos si es el usuario1
                if (usuario1 != null && emailUsuario.equalsIgnoreCase(usuario1.getEmail()) && claveUsuario.equals(usuario1.getClave())) {
                    tipoDeLogin = 1; //tipoDeLogin asignado para un USUARIO
                    usuarioLogeado = usuario1;
                }
                //Comprobamos si es el usuario2
                if (usuario2 != null && emailUsuario.equalsIgnoreCase(usuario2.getEmail()) && claveUsuario.equals(usuario2.getClave())) {
                    tipoDeLogin = 1; //tipoDeLogin asignado para un USUARIO
                    usuarioLogeado = usuario2;
                }
                //Comprobamos si es el propietario1
                if (propietario1 != null && emailUsuario.equalsIgnoreCase(propietario1.getEmail()) && claveUsuario.equals(propietario1.getClave())) {
                    tipoDeLogin = 2; //tipoDeLogin asignado para un PROPIETARIO
                    propietarioLogeado = propietario1;
                }
                //Comprobamos si es el propietario2
                if (propietario2 != null && emailUsuario.equalsIgnoreCase(propietario2.getEmail()) && claveUsuario.equals(propietario2.getClave())) {
                    tipoDeLogin = 2; //tipoDeLogin asignado para un PROPIETARIO
                    propietarioLogeado = propietario2;
                }

                //Comprobamos si el login no ha sido valido
                if (tipoDeLogin == -1) IO.println("Los datos no son correctos. Volviendo al menú principal.");

                //Una vez logeados, tenemos guardado el tipo de login, y en caso de ser un usuario o un propietario
                //Tenemos asignado en usuarioLogeado y propietarioLogeado el usuario/propietario correspondiente.
                //Los menus de administrados, usuario y propietario como tal, los sacamos fuera del switch principal.

                break;
            case 2: //Registro

                //En primer lugar pedimos al usuario que tipo de registro quiere realizar
                do {
                    Utils.limpiaPantalla();
                    tipoDeRegistro = Integer.parseInt(IO.readln(Menus.mostrarMenuRegistro()));

                    if (tipoDeRegistro != 1 && tipoDeRegistro != 2 && tipoDeRegistro != 3) {
                        IO.println("La opción introducida no es correcta.\n");
                        Utils.pulseTeclaParaContinuar();
                    }

                } while (tipoDeRegistro != 1 && tipoDeRegistro != 2 && tipoDeRegistro != 3);

                //A continuación comprobamos si hay usuarios o propietarios disponibles
                //En caso de haberlos, asignamos a que usuario o propietario vamos a asignar el registro (1 o 2)

                //Comprobamos primero los usuarios
                if (tipoDeRegistro == 1 && usuario1 != null && usuario2 != null) {
                    IO.println();
                    IO.println("Se ha alcanzado el límite de usuarios registrados en el sistema.");
                    IO.println("No puedes registrar un nuevo usuario. Lo sentimos.");
                    esRegistroPosible = false;
                }

                //Comprobamos ahora los propietarios
                if (tipoDeRegistro == 2 && propietario1 != null && propietario2 != null) {
                    IO.println();
                    IO.println("Se ha alcanzado el límite de propietarios registrados en el sistema.");
                    IO.println("No puedes registrar un nuevo propietario. Lo sentimos.");
                    esRegistroPosible = false;
                }

                //Si venimos de la opcion 3 (salir) tambien asignamos esRegistroPosible como false, para simplificar logica.
                if (tipoDeRegistro == 3) {
                    IO.println("Volviendo al menú principal.");
                    esRegistroPosible = false;
                }

                //Ahora comenzamos con la toma de datos. Iremos validando cada dato antes de llamar al constructor correspondiente.
                //Cuando llamemos al constructor los 4 datos (que son comunes para usuario y propietario) estarán validados.
                if (esRegistroPosible) {
                    Utils.limpiaPantalla();

                    if (tipoDeRegistro == 1) IO.println("Bienvenido al formulario para registrar un usuario.");
                    if (tipoDeRegistro == 2) IO.println("Bienvenido al formulario para registrar un propietario");
                    IO.println("________________________________________________________");
                    IO.println();

                    //Pedimos un correo y lo validamos
                    boolean emailValido = false;
                    do {
                        emailUsuario = IO.readln("Introduce tu email o 'salir': ");

                        //Comprobamos si ha introducido salir
                        if (emailUsuario.equalsIgnoreCase("Salir")) {
                            IO.println("Abandonando el proceso de registro");
                            esRegistroPosible = false;
                            emailValido = true;
                            //Comprobamos si el correo introducido es válido
                        } else if (!Validaciones.validarCorreo(emailUsuario)) {
                            IO.println("El email introducido no es un email de registro válido. Pruebe con otro distino");

                        } //Comprobamos si el correo ya está registrado por otra persona
                        else {
                            emailValido = true;
                            if (usuario1 != null && emailUsuario.equalsIgnoreCase(usuario1.getEmail()))
                                emailValido = false;
                            if (usuario2 != null && emailUsuario.equalsIgnoreCase(usuario2.getEmail()))
                                emailValido = false;
                            if (propietario1 != null && emailUsuario.equalsIgnoreCase(propietario1.getEmail()))
                                emailValido = false;
                            if (propietario2 != null && emailUsuario.equalsIgnoreCase(propietario2.getEmail()))
                                emailValido = false;

                            //Si está repetido se lo indicamos al usuario
                            if (!emailValido) {
                                IO.println();
                                IO.println("El correo indicado ya está registrado en el sistema");
                                IO.println("Revisa si el correo es correcto o ya se había registrado anteriormente");
                            }
                        }

                    } while (!emailValido);
                }

                //Vuelvo a repetir la misma condición para que a partir de aqui, solo entre si se cumplen los requisitos
                //Anteriores y además el correo no es un correo ya existente en el programa
                if (esRegistroPosible) {
                    boolean nombreListo = false;
                    //Pedimos un nombre y lo validamos
                    do {
                        nombreUsuario = IO.readln("Introduce un nombre o 'salir': ");

                        if (nombreUsuario.equalsIgnoreCase("Salir")) {
                            nombreListo = true;
                            esRegistroPosible = false;
                        } else if (!Validaciones.validarNombre(nombreUsuario)) {
                            IO.println("El nombre introducido no es valido. Pruebe con otro");
                        } else {
                            nombreListo = true;
                        }

                    } while (!nombreListo);
                }
                //Pedimos una clave y la validamos
                if (esRegistroPosible) {
                    boolean claveLista = false;
                    String comprobacionClave = "";
                    do {
                        claveUsuario = IO.readln("Introduce tu clave o 'salir': ");
                        if (claveUsuario.equalsIgnoreCase("Salir")) {
                            IO.println("Abandonando el proceso");
                            esRegistroPosible = false;
                            claveLista = true;
                        } else if (!Validaciones.validarClave(claveUsuario)) {
                            IO.println("La clave introducida no es valida. Prueba con otra distina");
                        } else {
                            comprobacionClave = IO.readln("Introduce de nuevo la clave o 'salir': ");
                            if (comprobacionClave.equalsIgnoreCase("Salir")) {
                                IO.println("Abandonado el proceso de registro");
                                esRegistroPosible = false;
                                claveLista = true;
                            } else if (!claveUsuario.equals(comprobacionClave)) {
                                IO.println("Las claves no coinciden. Vuelve a intentarlo");
                            } else {
                                claveLista = true;
                            }
                        }
                    } while (!claveLista);
                }
                //Pedimos el teléfono y lo validamos.
                if (esRegistroPosible) {
                    boolean telefonoListo = false;
                    do {
                        String stringTelefono = IO.readln("Introduce tu número de teléfono o 'salir': ");
                        if (stringTelefono.equals("Salir")) {
                            IO.println("Abandonando el proceso de registro");
                            telefonoListo = true;
                            esRegistroPosible = false;
                        } else {

                            telefonoUsuario = Integer.parseInt(stringTelefono);
                            if (!Validaciones.validarTelefono(telefonoUsuario)) {
                                IO.println("El teléfono introducido no es valido. Pruebe con otro distinto.");
                            } else {
                                telefonoListo = true;
                            }
                        }
                    } while (!telefonoListo);
                }
                //Ahora procedemos a crear el usuario o el propietario
                if (esRegistroPosible) {
                    if (tipoDeRegistro == 1) {
                        if (usuario1 == null)
                            usuario1 = new Usuario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                        else usuario2 = new Usuario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                        IO.println("\nUsuario registrado correctamente.");
                    }
                    if (tipoDeRegistro == 2) {
                        if (propietario1 == null)
                            propietario1 = new Propietario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                        else propietario2 = new Propietario(nombreUsuario, emailUsuario, claveUsuario, telefonoUsuario);
                        IO.println("\nPropietario registrado correctamente");
                    }

                }


                break;
            default: //Opción incorrecta
                IO.println("La opción introducida no es correcta.");
                break;
        }

        //Una vez salimos del switch del main principal, comprobamos que menu mostrar al usuario en funcion del tipo
        //de login que se haya realizado

        //Comprobamos si ha logeado un administrador
        if (tipoDeLogin == 0) {

            //Bucle del menu de administrador
            do {
                Utils.limpiaPantalla();
                opcionMenuAdministrador = Integer.parseInt(IO.readln(Menus.mostrarMenuAdministrador(nombreAdmin)));
                Utils.limpiaPantalla();

                switch (opcionMenuAdministrador) {
                    case 1: //Ver todas las viviendas de alquiler
                        //Creamos una variable para ver si hay viviendas.
                        boolean hayVivienda = false;
                        boolean existePropietario = false;
                        //Comprobamos que existen los propietarios.

                        if (propietario1 != null) {
                            existePropietario = true;
                            if (propietario1.getVivienda() != null) {
                                hayVivienda = true;
                                IO.println(propietario1.verVivienda());
                            }
                        }
                        if (propietario2 != null) {

                            existePropietario = true;
                            if (propietario2.getVivienda() != null) {
                                hayVivienda = true;
                                IO.println(propietario2.verVivienda());
                            }
                        }
                        if (!existePropietario) IO.println("No hay propietarios registrados");
                        if (!hayVivienda) IO.println("No hay viviendas en alquiler");
                        break;
                    case 2: //Ver todos los usuarios del sistema
                        int op = 0;

                        do {
                            op = Integer.parseInt(IO.readln(Menus.mostrarUsuariosRegistrados()));

                            switch (op) {

                                case 1:
                                    //Comprobamos que existen usuarios registrados si es que sí los mostramos.
                                    if (usuario1 == null && usuario2 == null)
                                        IO.println("No hay ningún usuario registrado");
                                    if (usuario1 != null) {
                                        IO.println();
                                        IO.println(usuario1.pinta());
                                    }
                                    if (usuario2 != null) {
                                        IO.println();
                                        IO.println(usuario2.pinta());
                                    }
                                    break;
                                case 2:
                                    //Comprobamos que existen propietarios registrados si es que sí los mostramos.
                                    if (propietario1 == null && propietario2 == null)
                                        IO.println("No hay ningún propietario registrado");
                                    if (propietario1 != null) {
                                        IO.println();
                                        IO.println(propietario1.pinta());
                                    }
                                    if (propietario2 != null) {
                                        IO.println();
                                        IO.println(propietario2.pinta());
                                    }
                                    break;
                                case 3:
                                    break;
                                default:
                                    IO.println("Opción no valida");
                                    break;
                            }
                            if (op != 3) Utils.pulseTeclaParaContinuar();

                        } while (op != 3);
                        break;
                    case 3: //Ver todas las reservas de viviendas
                        boolean hayReservas = false;
                        if (propietario1 == null && propietario2 == null) IO.println("No existen propietarios");
                        if (propietario1 != null && propietario1.getVivienda() != null) {
                            IO.println();
                            IO.println(propietario1.verReservas());
                            hayReservas = true;
                        }

                        if (propietario2 != null && propietario2.getVivienda() != null) {
                            IO.println();
                            IO.println(propietario2.verReservas());
                            hayReservas = true;
                        }

                        if (!hayReservas) IO.println("No hay reserva registrada");
                        break;
                    case 4: //Cancelar una reserva

                        int idReserva = 0;
                        int idUsario = 0;
                        Usuario usuarioEncontrado = null;
                        Reserva reservaEncontrada = null;
                        //Comprobamos que existe al menos un usuario encontraro
                        if (usuario1 == null && usuario2 == null) {
                            IO.println("No hay usuarios registrados en el sistema.");
                            break;
                        }

                        //Pedimos el ID del usuario.

                        idUsario = Integer.parseInt(IO.readln("Introduce el ID del usuario: "));

                        if (usuario1 != null && usuario1.getIdentificador() == idUsario) {
                            usuarioEncontrado = usuario1;
                        } else if (usuario2 != null && usuario2.getIdentificador() == idUsario) {
                            usuarioEncontrado = usuario2;
                        }

                        //Informamos si no encontramos ningún usuario que coincida con ese ID

                        if (usuarioEncontrado == null) {
                            IO.println("No exite Usuarios con el ID: %d".formatted(idUsario));
                            break;
                        }

                        //Comprobamos que el usuario tiene reservas

                        if (usuarioEncontrado.getReserva1() == null && usuarioEncontrado.getReserva2() == null) {
                            IO.println("El usuario: %s no tiene reservas.".formatted(usuarioEncontrado.getNombre()));
                            break;
                        }

                        //Mostramos las reservas que tiene el usuario encontrado.

                        IO.println(usuarioEncontrado.verReservas());

                        idReserva = Integer.parseInt(IO.readln("Introduce el ID de la reserva: "));
                        //Vamos a buscar esa reserva y guardarla en un objeto tipo reserva para trabajar con ella
                        reservaEncontrada = usuarioEncontrado.encontrarReservaPorId(idReserva);
                        //Si no encontramos ninguna reserva informamos.
                        if (reservaEncontrada == null) {
                            IO.println("No se ha encontrado ninguna reserva con el ID: %d.".formatted(idReserva));
                            break;
                        }

                        //Una vez encontrada la reserva confirmamos al usuario si quiere cancelarla y la cancelamos tanto del usuario como de la reserva.

                        String respuestaCancelacion = IO.readln("¿Estás seguro que quieres cancelar la reserva? (Si/No): ");

                        if (respuestaCancelacion.equalsIgnoreCase("si") || respuestaCancelacion.equalsIgnoreCase("s")) {
                            // Almacenamos la Vivienda que está asociada a esa reserva.

                            Vivienda viviendaEncontrada = reservaEncontrada.getVivienda();
                            //Si Existe esa vivienda...
                            if (viviendaEncontrada != null && viviendaEncontrada.cancelarReserva(reservaEncontrada)) {

                                //Comprobamos si se puede cancelar o no la reserva.
                                if (usuarioEncontrado.cancelarReserva(idReserva))
                                    IO.println("Cancelación de la reserva realizada correctamente");
                                else IO.println("No se ha podido cancelar la reserva");
                            } else
                                IO.println("No se ha podido cancelar la reserva");
                        } else {
                            IO.println("Cancelación abortada");
                        }
                        break;
                    case 5: //Ver mi perfil
                        //

                        IO.println(Menus.pintaAdministrador(nombreAdmin,telAdmin,correoAdmin,claveAdmin));
                        break;
                    case 6: //Modificar mi perfil
                        int opModificarPerfil = 0;
                        //todo Decidir si creamos un flujo infinito hasta que el usuario ponga bien los datos.
                        do {
                            opModificarPerfil = Integer.parseInt(IO.readln(Menus.menuPerfilAdministrador()));
                            switch (opModificarPerfil) {
                                case 1:
                                    //Opción para modificar el nombre del administrador
                                    String nombreAdministrador, nuevoNombreAdministrador, repeticionNuevoNombreAdministrador;
                                    //Primero pedimos el nombre actual
                                    nombreAdministrador = IO.readln("Introduce el nombre actual: ");
                                    //Comparamos si el nombre introducido es el nombre que tiene el administrador
                                    if (nombreAdministrador.equalsIgnoreCase(nombreAdmin)) {
                                        //Si coincide le pedimos que ingrese el nuevo nombre
                                        nuevoNombreAdministrador = IO.readln("Introduce el nuevo nombre: ");
                                        repeticionNuevoNombreAdministrador = IO.readln("Vuelve a introducir el nuevo nombre: ");
                                        //Si coincide las dos peticiones
                                        if (nuevoNombreAdministrador.equalsIgnoreCase(repeticionNuevoNombreAdministrador)) {
                                            nombreAdmin = nuevoNombreAdministrador;
                                            IO.println("Nombre modificado correctamente.");
                                            IO.println("Nombre del administrador: " + nombreAdmin);
                                        } else IO.println("Error al introducir el nombre nuevo");
                                    } else {
                                        IO.println("Error al introducir el nombre actual.");
                                    }
                                    break;
                                case 2:
                                    //Opción para modificar el correo del administrador.
                                    String correoAdministrador, correoNuevoAdministrador, repCorreoNuevoAdministrador;
                                    correoAdministrador = IO.readln("Introduce tu correo actual: ");

                                    //Primero comprobamos que el correo que introducimos por pantalla es del admin actual
                                    if (!correoAdministrador.equalsIgnoreCase(correoAdmin)) {
                                        IO.println("El correo actual no coincide con el del administrador");

                                    } else {
                                        correoNuevoAdministrador = IO.readln("Introduce el correo electrónico nuevo: ");
                                        //Ahora validamos el nuevo correo electrónico.

                                        if (Validaciones.validarCorreo(correoNuevoAdministrador)) {
                                            //Ahora comprobamos que el nuevo correo no esté registrado en nuestro sistema.
                                            boolean emailValido = true;
                                            if (usuario1 != null && correoNuevoAdministrador.equalsIgnoreCase(usuario1.getEmail()))
                                                emailValido = false;
                                            if (usuario2 != null && correoNuevoAdministrador.equalsIgnoreCase(usuario2.getEmail()))
                                                emailValido = false;
                                            if (propietario1 != null && correoNuevoAdministrador.equalsIgnoreCase(propietario1.getEmail()))
                                                emailValido = false;
                                            if (propietario2 != null && correoNuevoAdministrador.equalsIgnoreCase(propietario2.getEmail()))
                                                emailValido = false;

                                            if (emailValido) {
                                                //Si no está pedimos al usuario que repita el correo para confirmar.
                                                repCorreoNuevoAdministrador = IO.readln("Introduce de nuevo el correo: ");
                                                if (correoNuevoAdministrador.equalsIgnoreCase(repCorreoNuevoAdministrador)) {
                                                    //Si coincide los dos correos , realizamos la modificación
                                                    correoAdmin = correoNuevoAdministrador;
                                                    IO.println("Correo modificado correctamente");
                                                } else
                                                    //En caso de que no coincida informamos.
                                                    IO.println("No se ha podido modificar el correo, los correos nuevos no coinciden");
                                            } else
                                                //Si el correo nuevo ya está registrado, informamos.
                                                IO.println("El correo introducido ya está registrado en nuestro sistemas.");

                                        } else {
                                            // Si no cumple la validación del correo informamos.
                                            IO.println("Error al introducir el nuevo correo.");
                                        }
                                    }
                                    break;
                                case 3:
                                    //Opción para modificar el teléfono del administrador.
                                    int telAdministrador, telNuevoAdmin, repTelNuevoAdmin;
                                    //Pedimos el telefono actual del administrador.
                                    telAdministrador = Integer.parseInt(IO.readln("Introduce tu telefono actual: "));
                                    if (telAdministrador != telAdmin) {
                                        IO.println("El telefono introducido no coincide con el actual");
                                    } else {
                                        //Pedimos el nuevo número de telefono.
                                        telNuevoAdmin = Integer.parseInt(IO.readln("Introduce el nuevo número de teléfono: "));

                                        if (Validaciones.validarTelefono(telNuevoAdmin)) {
                                            //Si pasa la validación del número, comprobamos que él número no esté en nuestro sistema.
                                            boolean telNoRepetido = true;

                                            if (usuario1 != null && telNuevoAdmin == usuario1.getTelefono())
                                                telNoRepetido = false;
                                            if (usuario2 != null && telNuevoAdmin == usuario2.getTelefono())
                                                telNoRepetido = false;
                                            if (propietario1 != null && telNuevoAdmin == propietario1.getTelefono())
                                                telNoRepetido = false;
                                            if (propietario2 != null && telNuevoAdmin == propietario2.getTelefono())
                                                telNoRepetido = false;

                                            if (telNoRepetido) {
                                                //Le pedimos que repita el número de teléfono.
                                                repTelNuevoAdmin = Integer.parseInt(IO.readln("Introduce de nuevo el número de teléfono: "));
                                                if (telNuevoAdmin == repTelNuevoAdmin) {
                                                    telAdmin = telNuevoAdmin;
                                                    IO.println("Número de telefono modificado Correctamente.");

                                                } else
                                                    IO.println("Error, los números de telefono no coinciden");

                                            } else {
                                                IO.println("El número de telefono introducido se encuentra registrado en nuestro sistema.");
                                            }
                                        } else IO.println("Error al introducir el número de telefono");
                                    }
                                    break;
                                case 4:
                                    //Opción para modificar la clave del administrador.
                                    String claveAdministrador, nuevaClaveAdministrador, repClaveAdministrador;

                                    claveAdministrador = IO.readln("Introduce la clave actual: ");

                                    //Comprobamos que la clave es la misma que la del administrador.

                                    if (claveAdministrador.equals(claveAdmin)) {
                                        //Le pedimos la clave nueva
                                        nuevaClaveAdministrador = IO.readln("Introduce la clave nueva: ");
                                        //Comprobamos que la clave nueva no es la misma que la actual.
                                        if (claveAdministrador.equals(nuevaClaveAdministrador)) {
                                            IO.println("La clave actual coincide con la nueva.");
                                        } else {
                                            //Validamos esa clave
                                            if (Validaciones.validarClave(nuevaClaveAdministrador)) {
                                                //Si pasa la validación le pedimos que la repita

                                                repClaveAdministrador = IO.readln("Introduce de nuevo la clave: ");
                                                if (nuevaClaveAdministrador.equals(repClaveAdministrador)) {
                                                    claveAdmin = nuevaClaveAdministrador;
                                                    IO.println("Clave modificada correctamente.");
                                                    opcionMenuAdministrador = 7;
                                                    opModificarPerfil = 5;
                                                } else IO.println("Las claves no coindicen");
                                            } else IO.println("Error al introducir la clave.");
                                        }
                                    } else IO.println("La clave no coincide con la del administrador.");
                                    break;
                                case 5:
                                    IO.println("Saliendo del menu Administrador.");
                                    break;
                                default:
                                    IO.println("Opción no valida");
                                    break;
                            }
                            if (opModificarPerfil != 5) {
                                IO.println();
                                Utils.pulseTeclaParaContinuar();
                                Utils.limpiaPantalla();
                            }
                        } while (opModificarPerfil != 5);
                        break;
                    case 7: //Cerrar sesión (volver al menú principal)
                        IO.println("Sesión cerrada. Volviendo al menú principal.");
                        break;
                    case 8: //Apagar el programa
                        cerrarPrograma = true;
                        IO.println("Apagando el programa. Gracias por utilizarlo");
                        break;
                    default: //Opción incorrecta
                        IO.println("La opción introducida no es correcta.");
                        break;
                }

                //Cuando sea un cierre de sesión o apagar programa, no mostramos el pulse tecla para continuar.
                if (opcionMenuAdministrador != 7 && opcionMenuAdministrador != 8) {
                    IO.println();
                    Utils.pulseTeclaParaContinuar();
                }


            } while (opcionMenuAdministrador != 7 && opcionMenuAdministrador != 8);

        }

        //Comprobamos si ha logeado un usuario
        if (tipoDeLogin == 1) {

            //Bucle del menu de usuario
            do {

                Utils.limpiaPantalla();
                opcionMenuUsuario = Integer.parseInt(IO.readln(Menus.mostrarMenuUsuario(usuarioLogeado.getNombre())));
                Utils.limpiaPantalla();

                switch (opcionMenuUsuario) {
                    case 1: //Busqueda de alojamientos

                        String localidadBuscar;
                        LocalDate fechaEntrada;
                        LocalDate fechaSalida;
                        int nochesEstancia = 0;
                        int numeroHuespedes = 0;

                        //Comprobamos si tiene hueco para realizar una nueva reserva.
                        if (usuarioLogeado.getReserva1() != null && usuarioLogeado.getReserva2() != null) {
                            IO.println("No puedes realizar nuevas reservas. Has superado el límite de reservas registradas.");
                            break;
                        }

                        //Pedimos la localidad sobre la que buscar el alojamiento
                        localidadBuscar = IO.readln("Introduzca una ciudad para buscar: ");

                        //Pedimos la fecha de entrada al alojamiento y lo validamos
                        do {
                            String fechaString = IO.readln("Introduzca la fecha de entrada (dd/mm/yyyy): ");
                            fechaEntrada = Validaciones.validarFecha(fechaString);

                            if (fechaEntrada == null)
                                IO.println("Fecha no válida. Escribe una fecha real en formato dd/mm/yyyy");
                            else if (LocalDate.now().isAfter(fechaEntrada))
                                IO.println("La fecha introducida no puede ser anterior al día de hoy.");

                        } while (fechaEntrada == null || LocalDate.now().isAfter(fechaEntrada));

                        //Pedimos la fecha de salida del alojamiento y lo validamos
                        do {
                            String fechaString = IO.readln("Introduzca la fecha de salida (dd/mm/yyyy): ");
                            fechaSalida = Validaciones.validarFecha(fechaString);

                            if (fechaSalida == null)
                                IO.println("Fecha no válida. Escribe una fecha real en formato dd/mm/yyyy");
                            else {
                                nochesEstancia = (int) ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
                                if (nochesEstancia <= 0)
                                    IO.println("La fecha de salida tiene que ser al menos un día después de la de entrada.");
                            }

                        } while (fechaEntrada == null || nochesEstancia <= 0);

                        //Pedimos el número de huespedes que van a alojarse
                        do {
                            numeroHuespedes = Integer.parseInt(IO.readln("Introduce el número de huespedes que se van a alojar: "));

                            if (numeroHuespedes <= 0)
                                IO.println("El número de huespedes ha de ser mayor o igual que 1.");
                        } while (numeroHuespedes <= 0);

                        Utils.mostrarBuscandoAlojamientos();

                        //Ahora preparamos algunas variables para la busqueda de alojamientos
                        int alojamientosDisponibilidadEncontrados = 0;
                        boolean alojamiento1NoDisponible = false;
                        boolean alojamiento2NoDisponible = false;
                        boolean alojamiento1MenosHuespedes = false;
                        boolean alojamiento2MenosHuespedes = false;
                        Reserva reservaConsulta;

                        //Buscamos en primera instancia las reservas disponibles para facilitar luego la busqueda.
                        //Comprobamos que existe propietario, existe la vivienda registrada, coincide la localidad
                        //y que las distintas reservas de esa vivienda estan libres. Si falla cualquier cosa, es false.
                        boolean reserva1Disponible = propietario1 != null && propietario1.getVivienda() != null &&
                                propietario1.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                                propietario1.getVivienda().getReserva1() == null;
                        boolean reserva2Disponible = propietario1 != null && propietario1.getVivienda() != null &&
                                propietario1.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                                propietario1.getVivienda().getReserva2() == null;
                        boolean reserva3Disponible = propietario2 != null && propietario2.getVivienda() != null &&
                                propietario2.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                                propietario2.getVivienda().getReserva1() == null;
                        boolean reserva4Disponible = propietario2 != null && propietario2.getVivienda() != null &&
                                propietario2.getVivienda().getLocalidad().equalsIgnoreCase(localidadBuscar) &&
                                propietario2.getVivienda().getReserva2() == null;

                        //Pintamos alojamientos con disponibilidad

                        //Comprobamos la vivienda del propietario 1
                        //Con numeroHuespedes dentro de rango
                        if (propietario1 != null && propietario1.getVivienda() != null &&
                                numeroHuespedes <= propietario1.getVivienda().getNumeroMaxHuespedes()) {
                            if (reserva1Disponible && reserva2Disponible) {
                                IO.println(propietario1.verVivienda());
                                alojamientosDisponibilidadEncontrados++;
                            } else if (reserva1Disponible && !propietario1.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                IO.println(propietario1.verVivienda());
                                alojamientosDisponibilidadEncontrados++;
                            } else if (reserva2Disponible && !propietario1.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                IO.println(propietario1.verVivienda());
                                alojamientosDisponibilidadEncontrados++;
                            } else if (propietario1 != null && propietario1.getVivienda() != null)
                                alojamiento1NoDisponible = true;
                        } else if ((propietario1 != null && propietario1.getVivienda() != null)) {  //Con menor numeroHuespedes (guardamos para pintar despues)
                            if (reserva1Disponible && reserva2Disponible) {
                                alojamiento1MenosHuespedes = true;
                            } else if (reserva1Disponible && !propietario1.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                alojamiento1MenosHuespedes = true;
                            } else if (reserva2Disponible && !propietario1.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                alojamiento1MenosHuespedes = true;
                            }
                        }

                        //Comprobamos la vivienda del propietario 2
                        //Con numeroHuespedes dentro de rango
                        if (propietario2 != null && propietario2.getVivienda() != null &&
                                numeroHuespedes <= propietario2.getVivienda().getNumeroMaxHuespedes()) {
                            if (reserva3Disponible && reserva4Disponible) {
                                IO.println(propietario2.verVivienda());
                                alojamientosDisponibilidadEncontrados++;
                            } else if (reserva3Disponible && !propietario2.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                IO.println(propietario2.verVivienda());
                                alojamientosDisponibilidadEncontrados++;
                            } else if (reserva4Disponible && !propietario2.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                IO.println(propietario2.verVivienda());
                                alojamientosDisponibilidadEncontrados++;
                            } else if (propietario2 != null && propietario2.getVivienda() != null)
                                alojamiento2NoDisponible = true;
                        } else if (propietario2 != null && propietario2.getVivienda() != null) { //Con menor numeroHuespedes (guardamos para pintar despues)
                            if (reserva3Disponible && reserva4Disponible) {
                                alojamiento2MenosHuespedes = true;
                            } else if (reserva3Disponible && !propietario2.getVivienda().getReserva2().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                alojamiento2MenosHuespedes = true;
                            } else if (reserva4Disponible && !propietario2.getVivienda().getReserva1().seSolapanReservas(fechaEntrada, nochesEstancia)) {
                                alojamiento2MenosHuespedes = true;
                            }
                        }

                        //Comprobamos si no ha encontrado ningun alojamiento
                        if (alojamientosDisponibilidadEncontrados == 0)
                            IO.println("No hay alojamientos con disponibilidad en esas fechas.");

                        //Pintamos alojamientos con sin disponibilidad para esas fechas
                        if (alojamiento1NoDisponible || alojamiento2NoDisponible) {
                            IO.println();
                            IO.println("Alojamientos sin disponibilidad para esas fechas: ");
                            if (alojamiento1NoDisponible) IO.println(propietario1.verVivienda());
                            if (alojamiento2NoDisponible) IO.println(propietario2.verVivienda());
                        }

                        //Pintamos alojamientos con disponibilidad para menor número de huespedes
                        if (alojamiento1MenosHuespedes || alojamiento2MenosHuespedes) {
                            IO.println();
                            IO.println("Alojamientos para menos huespedes de los que buscas: ");
                            if (alojamiento1MenosHuespedes) IO.println(propietario1.verVivienda());
                            if (alojamiento2MenosHuespedes) IO.println(propietario2.verVivienda());
                        }


                        break;
                    case 2: //Ver mis reservas

                        IO.println(usuarioLogeado.verReservas());

                        break;
                    case 3: //Cancelar una reserva

                        //Variables para la busqueda de la reserva
                        int idReserva = 0;
                        Reserva reservaEncontrada = null;

                        //Comprobamos que el usuario tiene reservas

                        if (usuarioLogeado.getReserva1() == null && usuarioLogeado.getReserva2() == null) {
                            IO.println("No tiene ninguna reserva activa.");
                            break;
                        }

                        //Mostramos las reservas que tiene el usuario encontrado.

                        IO.println(usuarioLogeado.verReservas());

                        idReserva = Integer.parseInt(IO.readln("Introduce el ID de la reserva: "));
                        //Vamos a buscar esa reserva y guardarla en un objeto tipo reserva para trabajar con ella
                        reservaEncontrada = usuarioLogeado.encontrarReservaPorId(idReserva);
                        //Si no encontramos ninguna reserva informamos.
                        if (reservaEncontrada == null) {
                            IO.println("No se ha encontrado ninguna reserva con el ID: %d.".formatted(idReserva));
                            break;
                        }

                        //Una vez encontrada la reserva confirmamos al usuario si quiere cancelarla y la cancelamos tanto del usuario como de la reserva.

                        String respuestaCancelacion = IO.readln("¿Estás seguro que quieres cancelar la reserva? (Si/No): ");

                        if (respuestaCancelacion.equalsIgnoreCase("si") || respuestaCancelacion.equalsIgnoreCase("s")) {
                            // Almacenamos la Vivienda que está asociada a esa reserva.

                            Vivienda viviendaEncontrada = reservaEncontrada.getVivienda();
                            //Si Existe esa vivienda...
                            if (viviendaEncontrada != null && viviendaEncontrada.cancelarReserva(reservaEncontrada)) {

                                //Comprobamos si se puede cancelar o no la reserva.
                                if (usuarioLogeado.cancelarReserva(idReserva))
                                    IO.println("Cancelación de la reserva realizada correctamente");
                                else IO.println("No se ha podido cancelar la reserva");
                            } else
                                IO.println("No se ha podido cancelar la reserva");
                        } else {
                            IO.println("Cancelación abortada");
                        }

                        break;
                    case 4: //Ver mi perfil

                        IO.println(usuarioLogeado.pinta());

                        break;
                    case 5: //Modificar mi perfil

                        int op = 0;

                        do {

                            Utils.limpiaPantalla();
                            op = Integer.parseInt(IO.readln(Menus.menuEditarPerfil()));
                            Utils.limpiaPantalla();

                            //Reiniciamos variable que controla cuando un dato se ha cambiado o se ha escrito "salir"
                            boolean finCambioDato = false;
                            respuestaUsuario = "";

                            switch (op) { //Opciones del menú para editar los datos del usuario
                                case 1: //Cambiar nombre

                                    String nombreNuevo;

                                    do {
                                        nombreNuevo = IO.readln("Introduce el nombre nuevo: ");
                                        if (nombreNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                                        if (!finCambioDato && !usuarioLogeado.cambiarNombre(nombreNuevo))
                                            IO.println("El nombre introducido no es válido. " +
                                                    "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                        else if (!finCambioDato && usuarioLogeado.cambiarNombre(nombreNuevo)) {
                                            IO.println("Se ha cambiado el nombre con exito.");
                                            finCambioDato = true;
                                        }

                                    } while (!finCambioDato);
                                    break;

                                case 2: //Cambiar email

                                    String emailNuevo, emailActual , repEmailActual;
                                    IO.println("Si quieres salir del proceso de registro escribe Salir");
                                    emailActual = IO.readln("Introduce el email actual: ");
                                    if(emailActual.equalsIgnoreCase("Salir")){
                                        IO.println("Saliendo....");
                                        break;
                                    }
                                    if (Validaciones.validarCorreo(emailActual)) {

                                        if (emailActual.equals(usuarioLogeado.getEmail())) {
                                            do {
                                                boolean emailValido = true;
                                                emailNuevo = IO.readln("Introduce el email nuevo: ");
                                                if (emailNuevo.equalsIgnoreCase("salir")){
                                                    finCambioDato = true;
                                                }
                                                if (!finCambioDato && Validaciones.validarCorreo(emailActual)){
                                                    //Una vez pasado la validacion comprobamos que el Email no está registrado

                                                    if (usuario1 != null && emailNuevo.equalsIgnoreCase(usuario1.getEmail())) {
                                                        emailValido = false;
                                                    }
                                                    if (usuario2 != null && emailNuevo.equalsIgnoreCase(usuario2.getEmail())) {
                                                        emailValido = false;
                                                    }
                                                    if (propietario1 != null && emailNuevo.equalsIgnoreCase(propietario1.getEmail())) {
                                                        emailValido = false;
                                                    }
                                                    if (propietario2 != null && emailNuevo.equalsIgnoreCase(propietario2.getEmail())) {
                                                        emailValido = false;
                                                    }

                                                    if (emailValido){
                                                        repEmailActual = IO.readln("Introduce de nuevo el email: ");
                                                        if(repEmailActual.equalsIgnoreCase("salir")){
                                                            finCambioDato = true;
                                                        }

                                                        if (emailNuevo.equalsIgnoreCase(repEmailActual)){
                                                           usuarioLogeado.cambiarEmail(emailNuevo);
                                                            IO.println("Email modificado correctamente.");
                                                            finCambioDato = true;
                                                        }else{
                                                            IO.println("Los emails no coinciden");
                                                        }
                                                    }else IO.println("El correo ya se encuentra registrado en el sistema");

                                                }else{
                                                    IO.println("Error al introducir el Email nuevo");
                                                }
                                            } while (!finCambioDato);
                                        } else IO.println("El correo introducido no coincide con el actual");


                                    } else IO.println("Error al introducir el correo actual");
                                    break;

                                case 3: //Cambiar clave

                                    String claveNueva;
                                    String claveComprobacion;

                                    do {
                                        claveUsuario = IO.readln("Introduce tu clave actual o 'salir' para cancelar: ");

                                        //Comprobamos si introduce salir, para poner la bandera a true y no hacer el resto del bloque
                                        if (claveUsuario.equalsIgnoreCase("salir"))
                                            finCambioDato = true;
                                        else {
                                            //Comprobamos si la clave coincide con la actual.
                                            if (!claveUsuario.equals(usuarioLogeado.getClave()))
                                                IO.println("La clave introducida no coincide con tu clave.");

                                            else {
                                                claveNueva = IO.readln("Introduce la clave nueva: ");
                                                claveComprobacion = IO.readln("Repite la clave nueva: ");

                                                //Comprobamos si ambas claves son coincidentes
                                                if (!claveNueva.equals(claveComprobacion))
                                                    IO.println("Las claves no coinciden. No se ha podido cambiar la contraseña.");

                                                    //Comprobamos si la clave es válida
                                                else if (!usuarioLogeado.cambiarClave(claveNueva))
                                                    IO.println("La clave introducida no es válida. No se ha podido cambir la contraseña");

                                                else
                                                    IO.println("La clave se ha cambiado con éxito");

                                                finCambioDato = true;

                                            }

                                        }

                                    } while (!finCambioDato);

                                    break;
                                case 4: //Cambiar el numero de teléfono


                                    int telNuevo = 0, telActual = 0 , repTelActual = 0;
                                    IO.println("Si quieres salir del proceso de registro escribe Salir");
                                    respuestaUsuario = IO.readln("Introduce el telefono actual: ");

                                    if(respuestaUsuario.equalsIgnoreCase("Salir")){
                                        IO.println("Saliendo....");
                                        break;
                                    }else{
                                        telActual = Integer.parseInt(respuestaUsuario);
                                    }
                                    if (Validaciones.validarTelefono(telActual)) {

                                        if (telActual == usuarioLogeado.getTelefono() ) {
                                            do {
                                                boolean telValido = true;
                                                respuestaUsuario = IO.readln("Introduce el telefono nuevo: ");
                                                if (respuestaUsuario.equalsIgnoreCase("salir")){
                                                    finCambioDato = true;
                                                }else{
                                                    telNuevo = Integer.parseInt(respuestaUsuario);
                                                }
                                                if (!finCambioDato && Validaciones.validarTelefono(telNuevo)){
                                                    //Una vez pasado la validacion comprobamos que el Telefono no está registrado

                                                    if (usuario1 != null && telNuevo == usuario1.getTelefono()) {
                                                        telValido = false;
                                                    }
                                                    if (usuario2 != null && telNuevo == usuario2.getTelefono()) {
                                                        telValido = false;
                                                    }
                                                    if (propietario1 != null && telNuevo == propietario1.getTelefono()) {
                                                        telValido = false;
                                                    }
                                                    if (propietario2 != null &&  telNuevo == propietario2.getTelefono()) {
                                                        telValido = false;
                                                    }

                                                    if (telValido){
                                                        respuestaUsuario = IO.readln("Introduce de nuevo el telefono: ");
                                                        if(respuestaUsuario.equalsIgnoreCase("salir")){
                                                            finCambioDato = true;
                                                        }else{
                                                            repTelActual = Integer.parseInt(respuestaUsuario);
                                                        }
                                                        if (telNuevo == repTelActual){
                                                            usuarioLogeado.cambiarTelefono(telNuevo);
                                                            IO.println("Telefono modificado correctamente.");
                                                            finCambioDato = true;
                                                        }else{
                                                            IO.println("Los telefonos no coinciden no coinciden");
                                                        }
                                                    }else IO.println("El telefono ya se encuentra registrado en el sistema");

                                                }else{
                                                    IO.println("Error al introducir el Telefono nuevo");
                                                }
                                            } while (!finCambioDato);
                                        } else IO.println("El telefono introducido no coincide con el actual");


                                    } else IO.println("Error al introducir el telefono actual");
                                    break;
                                case 5: //Salir
                                    break;
                                default: //Opción no válida
                                    IO.println("La opción introducida no es correcta.");
                                    break;
                            }

                            IO.println();
                            if (op != 5) Utils.pulseTeclaParaContinuar();

                        } while (op != 5);

                        break;
                    case 6: //Cerrar sesión (volver al menú principal)
                        IO.println("Sesión cerrada. Volviendo al menú principal.");
                        break;
                    default: //Opción incorrecta
                        IO.println("La opción introducida no es correcta.");
                        break;
                }

                //Cuando sea un cierre de sesión, no mostramos el pulse tecla para continuar.
                if (opcionMenuUsuario != 6) {
                    IO.println();
                    Utils.pulseTeclaParaContinuar();
                }

            } while (opcionMenuUsuario != 6);
        }

        //Comprobamos si ha logeado un propietario
        if (tipoDeLogin == 2) {

            //Bucle del menu de propietario.
            do {

                Utils.limpiaPantalla();
                opcionMenuPropietario = Integer.parseInt(IO.readln(Menus.mostrarMenuPropietario(propietarioLogeado.getNombre())));
                Utils.limpiaPantalla();

                int op = 0;

                switch (opcionMenuPropietario) {
                    case 1: //Ver mis viviendas en alquiler

                        IO.println(propietarioLogeado.verVivienda());

                        break;
                    case 2: //Editar mis viviendas

                        if (propietarioLogeado.getVivienda() == null) {
                            IO.println("No tienes ninguna vivienda registrada. No puedes editar ningún dato.");
                        } else {

                            do {

                                Utils.limpiaPantalla();
                                op = Integer.parseInt(IO.readln(Menus.menuEditarViviendas()));
                                Utils.limpiaPantalla();

                                //Reiniciamos variable que controla cuando un dato se ha cambiado o se ha escrito "salir"
                                boolean finCambioDato = false;
                                respuestaUsuario = "";

                                switch (op) { //Opciones del menú para editar los datos de una vivienda
                                    case 1: //Cambiar nombre

                                        String nombreViviendaNuevo;

                                        do {
                                            nombreViviendaNuevo = IO.readln("Introduce el nombre nuevo de la vivienda: ");
                                            if (nombreViviendaNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                                            if (!finCambioDato && !propietarioLogeado.cambiarNombreVivienda(nombreViviendaNuevo))
                                                IO.println("El nombre introducido no es válido. " +
                                                        "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                            else if (!finCambioDato && propietarioLogeado.cambiarNombreVivienda(nombreViviendaNuevo)) {
                                                IO.println("Se ha cambiado el nombre con exito.");
                                                finCambioDato = true;
                                            }

                                        } while (!finCambioDato);
                                        break;

                                    case 2: //Cambiar localidad

                                        String localidadViviendaNuevo;

                                        do {
                                            localidadViviendaNuevo = IO.readln("Introduce la localidad nueva de la vivienda: ");
                                            if (localidadViviendaNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                                            if (!finCambioDato && !propietarioLogeado.cambiarLocalidadVivienda(localidadViviendaNuevo))
                                                IO.println("La localidad introducida no es válida. " +
                                                        "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                            else if (!finCambioDato && propietarioLogeado.cambiarLocalidadVivienda(localidadViviendaNuevo)) {
                                                IO.println("Se ha cambiado la localidad con exito.");
                                                finCambioDato = true;
                                            }

                                        } while (!finCambioDato);
                                        break;

                                    case 3: //Cambiar direccion

                                        String direccionViviendaNuevo;

                                        do {
                                            direccionViviendaNuevo = IO.readln("Introduce la dirección nueva de la vivienda: ");
                                            if (direccionViviendaNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                                            if (!finCambioDato && !propietarioLogeado.cambiarDireccionVivienda(direccionViviendaNuevo))
                                                IO.println("La dirección introducida no es válida. " +
                                                        "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                            else if (!finCambioDato && propietarioLogeado.cambiarDireccionVivienda(direccionViviendaNuevo)) {
                                                IO.println("Se ha cambiado la dirección con exito.");
                                                finCambioDato = true;
                                            }

                                        } while (!finCambioDato);

                                        break;
                                    case 4: //Cambiar numero max de huespedes

                                        int maxHuespedesNuevo = 0;

                                        do {
                                            //Lo recojo primero en una variable respuestaUsuario ya que no puedo guardar
                                            //En un int el que el usuario escriba "salir"
                                            respuestaUsuario = IO.readln("Introduce el maximo de huespedes nuevo de la vivienda: ");

                                            if (respuestaUsuario.equalsIgnoreCase("salir")) finCambioDato = true;
                                            else maxHuespedesNuevo = Integer.parseInt(respuestaUsuario);

                                            if (!finCambioDato && !propietarioLogeado.cambiarMaxHuespedesVivienda(maxHuespedesNuevo))
                                                IO.println("El máximo de huespedes introducido no es válido. " +
                                                        "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                            else if (!finCambioDato && propietarioLogeado.cambiarMaxHuespedesVivienda(maxHuespedesNuevo)) {
                                                IO.println("Se ha cambiado el máximo de huespedes con exito.");
                                                finCambioDato = true;
                                            }

                                        } while (!finCambioDato);

                                        break;
                                    case 5: //Cambiar precio por noche

                                        double precioNocheNuevo = 0;

                                        do {
                                            //Lo recojo primero en una variable respuestaUsuario ya que no puedo guardar
                                            //En un double el que el usuario escriba "salir"
                                            respuestaUsuario = IO.readln("Introduce el precio por noche nuevo de la vivienda: ");

                                            if (respuestaUsuario.equalsIgnoreCase("salir")) finCambioDato = true;
                                            else precioNocheNuevo = Double.parseDouble(respuestaUsuario);

                                            if (!finCambioDato && !propietarioLogeado.cambiarPrecioNocheVivienda(precioNocheNuevo))
                                                IO.println("El precio por noche introducido no es válido. " +
                                                        "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                            else if (!finCambioDato && propietarioLogeado.cambiarPrecioNocheVivienda(precioNocheNuevo)) {
                                                IO.println("Se ha cambiado el precio por noche con exito.");
                                                finCambioDato = true;
                                            }

                                        } while (!finCambioDato);
                                        break;
                                    case 6: //Salir
                                        break;
                                    default: //Opción no válida
                                        IO.println("La opción introducida no es correcta.");
                                        break;

                                }
                                IO.println();
                                if (op != 6) Utils.pulseTeclaParaContinuar();

                            } while (op != 6);
                        }
                        break;
                    case 3: //Registrar una vivienda

                        Utils.limpiaPantalla();

                        if (propietarioLogeado.getVivienda() != null) {
                            IO.println("No puedes registrar más viviendas. Has alcanzado el límite permitido");
                            break;
                        }

                        IO.println("Bienvenido al formulario para registrar una vivienda.");
                        IO.println("________________________________________________________");
                        IO.println();

                        //Declaramos variables a utilizar para el registro
                        String nombreVivienda;
                        String localidadVivienda;
                        String direccionVivienda;
                        int maxHuespedesVivienda = 0;
                        double precioNocheVivienda = 0;
                        boolean finRegistroVivienda = false;

                        //Pedimos un nombre y lo validamos
                        do {
                            nombreVivienda = IO.readln("Introduce el nombre de la vivienda o 'salir' para cancelar: ");

                            if (!Validaciones.validarNombreVivienda(nombreVivienda))
                                IO.println("El nombre de la vivienda no es valido. Pruebe con otro.");

                            if (nombreVivienda.equalsIgnoreCase("salir")) finRegistroVivienda = true;

                        } while (!finRegistroVivienda && !Validaciones.validarNombreVivienda(nombreVivienda));

                        if (finRegistroVivienda) break; //Si pulsa salir, salimos del registro

                        //Pedimos una localidad y la validamos
                        do {
                            localidadVivienda = IO.readln("Introduce la localidad de la vivienda o 'salir' para cancelar: ");

                            if (!Validaciones.validarLocalidadVivienda(localidadVivienda))
                                IO.println("La localidad de la vivienda no es valida. Pruebe con otra.");

                            if (localidadVivienda.equalsIgnoreCase("salir")) finRegistroVivienda = true;

                        } while (!finRegistroVivienda && !Validaciones.validarLocalidadVivienda(localidadVivienda));

                        if (finRegistroVivienda) break; //Si pulsa salir, salimos del registro

                        //Pedimos una dirección y la validamos
                        do {
                            direccionVivienda = IO.readln("Introduce la dirección de la vivienda o 'salir' para cancelar: ");

                            if (!Validaciones.validarDireccionVivienda(direccionVivienda))
                                IO.println("La dirección de la vivienda no es valida. Pruebe con otra.");

                            if (direccionVivienda.equalsIgnoreCase("salir")) finRegistroVivienda = true;

                        } while (!finRegistroVivienda && !Validaciones.validarDireccionVivienda(direccionVivienda));

                        if (finRegistroVivienda) break; //Si pulsa salir, salimos del registro

                        //Pedimos un número max de huespedes y lo validamos
                        do {
                            respuestaUsuario = IO.readln("Introduce el numero max de huespedes o 'salir' para cancelar: ");

                            if (respuestaUsuario.equalsIgnoreCase("salir")) finRegistroVivienda = true;
                            else {
                                maxHuespedesVivienda = Integer.parseInt(respuestaUsuario);
                                if (!Validaciones.validarMaxHuespedes(maxHuespedesVivienda))
                                    IO.println("El dato introducido no es valido. Pruebe con otro.");
                            }

                        } while (!finRegistroVivienda && !Validaciones.validarMaxHuespedes(maxHuespedesVivienda));

                        if (finRegistroVivienda) break; //Si pulsa salir, salimos del registro

                        //Pedimos el precio/noche y lo validamos
                        do {
                            respuestaUsuario = IO.readln("Introduce el precio por noche o 'salir' para cancelar: ");

                            if (respuestaUsuario.equalsIgnoreCase("salir")) finRegistroVivienda = true;
                            else {
                                precioNocheVivienda = Double.parseDouble(respuestaUsuario);
                                if (!Validaciones.validarPrecioNoche(precioNocheVivienda))
                                    IO.println("El dato introducido no es valido. Pruebe con otro.");
                            }

                        } while (!finRegistroVivienda && !Validaciones.validarPrecioNoche(precioNocheVivienda));

                        if (finRegistroVivienda) break; //Si pulsa salir, salimos del registro

                        //Le mostramos los datos para pedirle confirmación al propietario antes de crear la vivienda
                        IO.println("""
                                    ┌────────────────────────────────────────────────────────────────┐
                                    │ SE VA A GENERAR EL SIGUIENTE ALOJAMIENTO                       │
                                    ├────────────────────┬───────────────────────────────────────────┤
                                    │ Vivienda           │ %-41s │
                                    │ Localidad          │ %-41s │
                                    │ Dirección          │ %-41s │
                                    ├────────────────────┼───────────────────────────────────────────┤
                                    │ Capacidad          │ %-41s │
                                    │ Tarifa             │ %-41s │
                                    └────────────────────┴───────────────────────────────────────────┘
                                """.formatted(nombreVivienda, localidadVivienda, direccionVivienda, maxHuespedesVivienda, precioNocheVivienda));
                        respuestaUsuario = IO.readln("Quieres confirmar la creación de la vivienda? (si/no): ");

                        //Comprobamos la respuesta para decidir si creamos o no la vivienda.
                        if (respuestaUsuario.equalsIgnoreCase("si") || respuestaUsuario.equalsIgnoreCase("s")) {
                            propietarioLogeado.crearVivienda(nombreVivienda, localidadVivienda, direccionVivienda, maxHuespedesVivienda, precioNocheVivienda);
                            IO.println("La vivienda ha sido registrada con éxito.");
                        } else IO.println("La operación ha sido abortada. No se ha creado ninguna vivienda.");

                        break;
                    case 4: //Ver las reservas de mis viviendas

                        IO.println(propietarioLogeado.verReservas());

                        break;
                    case 5: //Establecer un periodo de no disponibilidad

                        LocalDate fechaNoDisponibilidad;
                        int resultadoNoDisponibilidad;
                        //int que tomará los siguientes valores:
                        // 0 -> Se ha creado la reserva     1 -> No hay vivienda registrada     2 -> No hay reservas disponibles    3 -> Otros fallos

                        //Primero comprobamos que haya una vivienda registrada
                        if (propietarioLogeado.getVivienda() == null) {
                            IO.println("No tienes ninguna vivienda registrada actualmente.");
                            IO.println("No puedes establecer un periodo de no disponiblidad hasta que registres una vivienda.");
                            break;
                        }

                        //Despues comprobamos que haya huecos disponibles de reservas, antes de pedir los datos
                        if (propietarioLogeado.getVivienda().getReserva1() != null && propietarioLogeado.getVivienda().getReserva2() != null) {
                            IO.println("El límite de reservas de tu vivienda se ha alcanzado.");
                            IO.println("No puedes establecer un periodo de no disponiblidad hasta que se libere una reserva.");
                            break;
                        }

                        //Pedimos la fecha de entrada al alojamiento y lo validamos
                        do {
                            String fechaString = IO.readln("Introduzca la fecha de inicio de la no disponibilidad (dd/mm/yyyy): ");
                            fechaNoDisponibilidad = Validaciones.validarFecha(fechaString);

                            if (fechaNoDisponibilidad == null)
                                IO.println("Fecha no válida. Escribe una fecha real en formato dd/mm/yyyy");
                            else if (LocalDate.now().isAfter(fechaNoDisponibilidad))
                                IO.println("La fecha introducida no puede ser anterior al día de hoy.");

                        } while (fechaNoDisponibilidad == null || LocalDate.now().isAfter(fechaNoDisponibilidad));

                        //Pedimos las noches de no disponibilidad
                        do {
                            nochesFecha = Integer.parseInt(IO.readln("Introduce las noches totales: "));

                            if (nochesFecha <= 0) IO.println("Debes introducir una cantidad de noches positiva.");
                        } while (nochesFecha <= 0);

                        //Por ultimo comprobamos si va a haber solape de fechas con este periodo y la otra reserva existente
                        if (propietarioLogeado.getVivienda().getReserva1() == null &&
                                propietarioLogeado.getVivienda().getReserva2().seSolapanReservas(fechaNoDisponibilidad, nochesFecha)) {
                            IO.println("El periodo se solapa con una reserva existente. Comprueba tus otras reservas");
                            break;
                        }
                        if (propietarioLogeado.getVivienda().getReserva2() == null &&
                                propietarioLogeado.getVivienda().getReserva1().seSolapanReservas(fechaNoDisponibilidad, nochesFecha)) {
                            IO.println("El periodo se solapa con una reserva existente. Comprueba tus otras reservas");
                            break;
                        }

                        //Finalmente le mostramos los datos para pedirle confirmación al propietario antes de crear la reserva
                        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        String infoVivienda = propietarioLogeado.getVivienda().getNombre() + " (ID: " +
                                propietarioLogeado.getVivienda().getIdentificador() + ")";

                        IO.println("""
                                ┌────────────────────────────────────────────────────────────────┐
                                │ RESERVA - CONFIRMAR OPERACIÓN                                  │
                                ├────────────────────┬───────────────────────────────────────────┤
                                │ Vivienda           │ %-41s │
                                ├────────────────────┼───────────────────────────────────────────┤
                                │ Noches             │ %-41d │
                                │ Entrada            │ %-41s │
                                │ Salida             │ %-41s │
                                ├────────────────────┴───────────────────────────────────────────┤
                                │ PERIODO DE NO DISPONIBILIDAD                                   │
                                └────────────────────────────────────────────────────────────────┘
                                """.formatted(infoVivienda, nochesFecha, fechaNoDisponibilidad.format(formatoFecha),
                                fechaNoDisponibilidad.plusDays(nochesFecha).format(formatoFecha)));

                        respuestaUsuario = IO.readln("Quieres confirmar el periodo de no disponibilidad? (si/no): ");

                        //Comprobamos la respuesta para decidir si creamos o no la reserva
                        if (respuestaUsuario.equalsIgnoreCase("si") || respuestaUsuario.equalsIgnoreCase("s")) {

                            //Llamamos al metodo para establecer el periodo de no disponibilidad y guardamos el resultado.
                            resultadoNoDisponibilidad = propietarioLogeado.establecerPeriodoNoDisponibilidad(fechaNoDisponibilidad, nochesFecha);
                            //En funcion del resultado, le damos la información al usuario de lo que ha ocurrido.

                            //Se ha creado la reserva correctamente
                            if (resultadoNoDisponibilidad == 0) {
                                IO.println("Se ha creado correctamente el periodo de no disponibilidad.");
                                IO.println("Puede consultarlo en 'ver las reservas de mis viviendas'.");
                            }

                            //No hay vivienda registrada. Nunca deberia cumplirse esta condición
                            if (resultadoNoDisponibilidad == 1)
                                IO.println("No tienes ninguna vivienda registrada. Ha ocurrido un error inesperado.");

                            //No hay reservas disponibles. Nunca deberia cumplirse esta condición
                            if (resultadoNoDisponibilidad == 2)
                                IO.println("No hay reservas disponibles. Ha ocurrido un error inesperado.");

                            //Otros fallos. Nunca deberia cumplirse esta condición
                            if (resultadoNoDisponibilidad == 3)
                                IO.println("El periodo se solapa con una reserva existente. Comprueba tus otras reservas.");

                            //Otros fallos. Nunca deberia cumplirse esta condición
                            if (resultadoNoDisponibilidad == 4)
                                IO.println("No se ha creado la reserva. Ha ocurrido un error inesperado.");

                        } else IO.println("La operación ha sido abortada. No se ha realizado la reserva.");


                        break;
                    case 6: //Ver mi perfil

                        IO.println(propietarioLogeado.pinta());
                        break;

                    case 7: //Modificar mi perfil

                        do {

                            Utils.limpiaPantalla();
                            op = Integer.parseInt(IO.readln(Menus.menuEditarPerfil()));
                            Utils.limpiaPantalla();

                            //Reiniciamos variable que controla cuando un dato se ha cambiado o se ha escrito "salir"
                            boolean finCambioDato = false;
                            respuestaUsuario = "";

                            switch (op) { //Opciones del menú para editar los datos del propietario
                                case 1: //Cambiar nombre

                                    String nombreNuevo;

                                    do {
                                        nombreNuevo = IO.readln("Introduce el nombre nuevo: ");
                                        if (nombreNuevo.equalsIgnoreCase("salir")) finCambioDato = true;

                                        if (!finCambioDato && !propietarioLogeado.cambiarNombre(nombreNuevo))
                                            IO.println("El nombre introducido no es válido. " +
                                                    "Prueba de nuevo o escribe 'salir' para volver atrás.");
                                        else if (!finCambioDato && propietarioLogeado.cambiarNombre(nombreNuevo)) {
                                            IO.println("Se ha cambiado el nombre con exito.");
                                            finCambioDato = true;
                                        }

                                    } while (!finCambioDato);
                                    break;

                                case 2: //Cambiar email

                                    String emailNuevo, emailActual , repEmailActual;
                                    IO.println("Si quieres salir del proceso de registro escribe Salir");
                                    emailActual = IO.readln("Introduce el email actual: ");
                                    if(emailActual.equalsIgnoreCase("Salir")){
                                        IO.println("Saliendo....");
                                        break;
                                    }
                                    if (Validaciones.validarCorreo(emailActual)) {

                                        if (emailActual.equals(propietarioLogeado.getEmail())) {
                                            do {
                                                boolean emailValido = true;
                                                emailNuevo = IO.readln("Introduce el email nuevo: ");
                                                if (emailNuevo.equalsIgnoreCase("salir")){
                                                    finCambioDato = true;
                                                }
                                                if (!finCambioDato && Validaciones.validarCorreo(emailActual)){
                                                    //Una vez pasado la validacion comprobamos que el Email no está registrado

                                                    if (usuario1 != null && emailNuevo.equalsIgnoreCase(usuario1.getEmail())) {
                                                        emailValido = false;
                                                    }
                                                    if (usuario2 != null && emailNuevo.equalsIgnoreCase(usuario2.getEmail())) {
                                                        emailValido = false;
                                                    }
                                                    if (propietario1 != null && emailNuevo.equalsIgnoreCase(propietario1.getEmail())) {
                                                        emailValido = false;
                                                    }
                                                    if (propietario2 != null && emailNuevo.equalsIgnoreCase(propietario2.getEmail())) {
                                                        emailValido = false;
                                                    }

                                                    if (emailValido){
                                                        repEmailActual = IO.readln("Introduce de nuevo el email: ");
                                                        if(repEmailActual.equalsIgnoreCase("salir")){
                                                            finCambioDato = true;
                                                        }

                                                        if (emailNuevo.equalsIgnoreCase(repEmailActual)){
                                                            propietarioLogeado.cambiarEmail(emailNuevo);
                                                            IO.println("Email modificado correctamente.");
                                                            finCambioDato = true;
                                                        }else{
                                                            IO.println("Los emails no coinciden");
                                                        }
                                                    }else IO.println("El correo ya se encuentra registrado en el sistema");

                                                }else{
                                                    IO.println("Error al introducir el Email nuevo");
                                                }
                                            } while (!finCambioDato);
                                        } else IO.println("El correo introducido no coincide con el actual");
                                    } else IO.println("Error al introducir el correo actual");
                                    break;

                                case 3: //Cambiar clave

                                    String claveNueva;
                                    String claveComprobacion;

                                    do {
                                        claveUsuario = IO.readln("Introduce tu clave actual o 'salir' para cancelar: ");

                                        //Comprobamos si introduce salir, para poner la bandera a true y no hacer el resto del bloque
                                        if (claveUsuario.equalsIgnoreCase("salir"))
                                            finCambioDato = true;
                                        else {
                                            //Comprobamos si la clave coincide con la actual.
                                            if (!claveUsuario.equals(propietarioLogeado.getClave()))
                                                IO.println("La clave introducida no coincide con tu clave.");

                                            else {
                                                claveNueva = IO.readln("Introduce la clave nueva: ");
                                                claveComprobacion = IO.readln("Repite la clave nueva: ");

                                                //Comprobamos si ambas claves son coincidentes
                                                if (!claveNueva.equals(claveComprobacion))
                                                    IO.println("Las claves no coinciden. No se ha podido cambiar la contraseña.");

                                                    //Comprobamos si la clave es válida
                                                else if (!propietarioLogeado.cambiarClave(claveNueva))
                                                    IO.println("La clave introducida no es válida. No se ha podido cambir la contraseña");

                                                else
                                                    IO.println("La clave se ha cambiado con éxito");

                                                finCambioDato = true;

                                            }

                                        }

                                    } while (!finCambioDato);

                                    break;
                                case 4: //Cambiar el numero de teléfono

                                    int telNuevo = 0, telActual = 0 , repTelActual = 0;
                                    IO.println("Si quieres salir del proceso de registro escribe Salir");
                                    respuestaUsuario = IO.readln("Introduce el telefono actual: ");

                                    if(respuestaUsuario.equalsIgnoreCase("Salir")){
                                        IO.println("Saliendo....");
                                        break;
                                    }else{
                                        telActual = Integer.parseInt(respuestaUsuario);
                                    }
                                    if (Validaciones.validarTelefono(telActual)) {

                                        if (telActual == propietarioLogeado.getTelefono() ) {
                                            do {
                                                boolean telValido = true;
                                                respuestaUsuario = IO.readln("Introduce el telefono nuevo: ");
                                                if (respuestaUsuario.equalsIgnoreCase("salir")){
                                                    finCambioDato = true;
                                                }else{
                                                    telNuevo = Integer.parseInt(respuestaUsuario);
                                                }
                                                if (!finCambioDato && Validaciones.validarTelefono(telNuevo)){
                                                    //Una vez pasado la validacion comprobamos que el Telefono no está registrado

                                                    if (usuario1 != null && telNuevo == usuario1.getTelefono()) {
                                                        telValido = false;
                                                    }
                                                    if (usuario2 != null && telNuevo == usuario2.getTelefono()) {
                                                        telValido = false;
                                                    }
                                                    if (propietario1 != null && telNuevo == propietario1.getTelefono()) {
                                                        telValido = false;
                                                    }
                                                    if (propietario2 != null &&  telNuevo == propietario2.getTelefono()) {
                                                        telValido = false;
                                                    }

                                                    if (telValido){
                                                        respuestaUsuario = IO.readln("Introduce de nuevo el telefono: ");
                                                        if(respuestaUsuario.equalsIgnoreCase("salir")){
                                                            finCambioDato = true;
                                                        }else{
                                                            repTelActual = Integer.parseInt(respuestaUsuario);
                                                        }
                                                        if (telNuevo == repTelActual){
                                                            propietarioLogeado.cambiarTelefono(telNuevo);
                                                            IO.println("Telefono modificado correctamente.");
                                                            finCambioDato = true;
                                                        }else{
                                                            IO.println("Los telefonos no coinciden no coinciden");
                                                        }
                                                    }else IO.println("El telefono ya se encuentra registrado en el sistema");

                                                }else{
                                                    IO.println("Error al introducir el Telefono nuevo");
                                                }
                                            } while (!finCambioDato);
                                        } else IO.println("El telefono introducido no coincide con el actual");


                                    } else IO.println("Error al introducir el correo actual");
                                    break;
                                case 5: //Salir
                                    break;
                                default: //Opción no válida
                                    IO.println("La opción introducida no es correcta.");
                                    break;

                            }

                            IO.println();
                            if (op != 5) Utils.pulseTeclaParaContinuar();

                        } while (op != 5);

                        break;
                    case 8: //Cerrar sesión (volver al menú principal)

                        IO.println("Sesión cerrada. Volviendo al menú principal.");

                        break;
                    default: //Opción incorrecta

                        IO.println("La opción introducida no es correcta.");

                        break;
                }

                //Cuando sea un cierre de sesión, no mostramos el pulse tecla para continuar.
                if (opcionMenuPropietario != 8) {
                    IO.println();
                    Utils.pulseTeclaParaContinuar();
                }

            } while (opcionMenuPropietario != 8);

        }

        IO.println();
        if (!cerrarPrograma) Utils.pulseTeclaParaContinuar();

    } while (!cerrarPrograma);

}
