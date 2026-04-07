package proyectplaylist1;

public class Usuario {

    private String nombre;
    private int edad;
    private String pais;
    private Playlist playlist;

    public Usuario(String nombre, int edad, String pais) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
    }

    public void crearPlaylist() {
        this.playlist = new Playlist();
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public boolean tienePlaylist() {
        return playlist != null;
    }
}