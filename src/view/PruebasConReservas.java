import modelos.Propietario;
import modelos.Usuario;

void main() {

    Propietario propietario1 = new Propietario("Joaquin","10joak@gmail.com","1234",654909679);
    IO.println(propietario1.crearVivienda("Piso playa","Málaga","Calle del sol, 5",4,80));
    IO.println(propietario1.crearVivienda("Atico Madrid","Madrid","Gran Via, 23",2,120));

    Propietario propietario2 = new Propietario("Antonio","Antonio@gmail.com","1234",666555444);
    IO.println(propietario2.crearVivienda("Atico Madrid","Madrid","Gran Via, 23",2,120));

    Usuario usuario = new Usuario("Carlos","CarlosProfe@gmail.com","1234",666777888);
    Usuario usuario2 = new Usuario("Loli","LoliProfe@gmail.com","1234",666777888);

    IO.println();
    IO.println("Vemos reservas propietarios:");
    IO.println("Propietario " + propietario1.getNombre() + ": " + propietario1.verReservas());
    IO.println("Propietario " + propietario2.getNombre() + ": " + propietario1.verReservas());
    IO.println();
    IO.println("Vemos reservas usuarios:");
    IO.println("Usuario " + usuario.getNombre() + ": " + usuario.verReservas());

    IO.println();
    IO.println("Creamos una reserva para Carlos y de la vivienda de Joaquin");
    IO.println("Reserva creada? " + usuario.crearReserva(3,LocalDate.now(),2,propietario1.getVivienda()));
    IO.println("Volvemos a imprimir las reservas de usuarios y propietario");
    IO.println("Propietario " + propietario1.getNombre() + ": " + propietario1.verReservas());
    IO.println("Propietario " + propietario2.getNombre() + ": " + propietario2.verReservas());
    IO.println("Usuario " + usuario.getNombre() + ": " + usuario.verReservas());

    IO.println();
    IO.println("Probamos a añadir otras reservas");
    IO.println("Reserva creada? " + usuario.crearReserva(2,LocalDate.now(),4,propietario1.getVivienda()));
    IO.println("Volvemos a imprimir las reservas de usuarios y propietario");
    IO.println("Propietario " + propietario1.getNombre() + ": " + propietario1.verReservas());
    IO.println("Propietario " + propietario2.getNombre() + ": " + propietario2.verReservas());
    IO.println("Usuario " + usuario.getNombre() + ": " + usuario.verReservas());

    //Prueba con otro usuario para comprobar que una vivienda no puede tener 3 reservas
    IO.println("Reserva creada? " + usuario2.crearReserva(2,LocalDate.now(),4,propietario1.getVivienda()));
}