package proyectplaylist1;

import java.util.Date;

public class Artista {

    String nombre;
    String nacionalidad;
    Date fechaNac;
    GeneroMusical generoMusical;

    public Artista(String nombre, String nacionalidad, Date fechaNac, GeneroMusical generoMusical) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNac = fechaNac;
        this.generoMusical = generoMusical;
    }

    @Override
    public String toString() {
        return nombre + " - " + nacionalidad;
    }
}