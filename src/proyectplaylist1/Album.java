package proyectplaylist1;

public class Album {

    String titulo;
    Artista artista;
    int anio;

    public Album(String titulo, Artista artista, int anio) {
        this.titulo = titulo;
        this.artista = artista;
        this.anio = anio;
    }

    @Override
    public String toString() {
        return titulo + " - " + anio;
    }
}