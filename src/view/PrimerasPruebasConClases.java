import modelos.Propietario;
import modelos.Reserva;
import modelos.Usuario;
import modelos.Vivienda;

void main() {

    IO.println("Creamos 2 viviendas");
    IO.println();
    Vivienda vivienda1 = new Vivienda("Atico moderno","Granada","Pedro Antonio de Alarcón",6,40);
    Vivienda vivienda2 = new Vivienda("Estudio junto a la Alhambra","Granada","Ciesta de Gomérez",2,55);
    IO.println(vivienda1.pinta());
    IO.println(vivienda2.pinta());

    IO.println();
    IO.println("Creamos 1 propietario");
    IO.println();
    Propietario propietario1 = new Propietario("Joaquin","10joak@gmail.com","1234",654909679);
    IO.println(propietario1.pinta());

    IO.println();
    IO.println("Modificamos datos propietario");
    IO.println();
    propietario1.cambiarClave("ABCD_1234");
    propietario1.cambiarEmail("jrecolm483@g.educaand.es");
    IO.println(propietario1.pinta());

    IO.println();
    IO.println("Creamos una vivienda para el propietario");
    IO.println();
    propietario1.crearVivienda("Piso playa","Málaga","Calle del sol, 5",4,80.50);
    IO.println(propietario1.verVivienda());
    IO.println(propietario1.pinta());

    IO.println();
    IO.println("Modificamos la vivienda");
    IO.println();
    propietario1.cambiarLocalidadVivienda("Almería");
    propietario1.cambiarPrecioNocheVivienda(75);
    propietario1.cambiarMaxHuespedesVivienda(30);
    IO.println(propietario1.verVivienda());

    IO.println();
    IO.println("Creamos un usuario");
    IO.println();
    Usuario usuario = new Usuario("Antonio","Avelchi@gmail.com","abcd1234",666555444);
    IO.println(usuario.pinta());

    IO.println();
    IO.println("Creamos una reserva");
    IO.println();
    Reserva reserva = new Reserva(5,LocalDate.now(),2,usuario,vivienda1);
    IO.println(reserva.pinta());

    IO.println();
    IO.println("Asignamos al usuario y a la vivienda la reserva");
    IO.println();
    usuario.setReserva1(reserva);
    IO.println("Pintamos la reserva desde el usuario");
    IO.println(usuario.getReserva1().pinta());

    vivienda1.setReserva1(reserva);
    IO.println("Pintamos la reserva desde la vivienda");
    IO.println(vivienda1.getReserva1().pinta());
}