import modelos.Vivienda;

void main() {

    Vivienda vivienda1 = new Vivienda("133231","Granada","Pedro Antonio de Alarcón",6,40);
    Vivienda vivienda2 = new Vivienda("Estudio junto a la Alhambra","Granada","Ciesta de Gomérez",2,55);
    IO.println(vivienda1);
    IO.println(vivienda2);

    //Iba a hacer una prueba de cambio de nombre, pero al ser protected y no tener todavia la clase Propietario, no veo el metodo.

}