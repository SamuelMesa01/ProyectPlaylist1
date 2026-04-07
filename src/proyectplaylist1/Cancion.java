package proyectplaylist1;

public class Cancion {

    String nombre;
    Artista artista;
    Album album;
    int duracion;
    Cancion siguiente;

    public Cancion(String nombre, Artista artista, Album album, int duracion) {
        this.nombre = nombre;
        this.artista = artista;
        this.album = album;
        this.duracion = duracion;
        this.siguiente = null;
    }

    @Override
    public String toString() {
        return nombre + " - " + artista + " - " + album + " (" + duracion + "s)";
    }
}