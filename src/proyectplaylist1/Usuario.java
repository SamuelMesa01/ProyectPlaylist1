package proyectplaylist1;

public class ProyectoPlaylist {

    public static void main(String[] args) {

        GeneroMusical genero = new GeneroMusical("Reggaeton", "Musica urbana");

        Artista artista = new Artista("Feid", "Colombia", null, genero);

        Album album = new Album("Feliz Cumpleaños Ferxxo", artista, 2022);

        Usuario usuario = new Usuario("Samuel", 18, "Colombia");

        usuario.playlist.agregarCancion("Normal", artista, album, 180);

        System.out.println("Canción agregada correctamente");
    }
}