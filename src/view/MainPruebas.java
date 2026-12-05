import modelos.Propietario;
import modelos.Vivienda;

void main() {

    Vivienda vivienda1 = new Vivienda("Atico moderno","Granada","Pedro Antonio de Alarcón",6,40);
    Vivienda vivienda2 = new Vivienda("Estudio junto a la Alhambra","Granada","Ciesta de Gomérez",2,55);
    IO.println(vivienda1);
    IO.println(vivienda2);

    Propietario propietario1 = new Propietario("Joaquin","10joak@gmail.com","1234",654909679);
    IO.println(propietario1);
    propietario1.cambiarClave("ABCD_1234");
    propietario1.cambiarEmail("jrecolm483@g.educaand.es");
    IO.println(propietario1);

    propietario1.crearVivienda("Piso playa","Málaga","Calle del sol, 5",4,80.50);
    IO.println(propietario1.verVivienda());
    IO.println(propietario1);
    propietario1.cambiarLocalidadVivienda("Almería");
    propietario1.cambiarPrecioNocheVivienda(75);
    propietario1.cambiarMaxHuespedesVivienda(30);
    IO.println(propietario1.verVivienda());
}