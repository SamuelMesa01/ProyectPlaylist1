package proyectplaylist1;
public class Playlist {
    Cancion cabeza;

    public void agregarCancion(String nombre, Artista artista, Album album, int duracion) {

        Cancion nueva = new Cancion(nombre, artista, album, duracion);

        if (cabeza == null) {
            cabeza = nueva;
        } else {
            Cancion temp = cabeza;

            while (temp.siguiente != null) {
                temp = temp.siguiente;
            }

            temp.siguiente = nueva;
        }
    }

    public void mostrarPlaylist() {

        if (cabeza == null) {
            System.out.println("La playlist está vacía");
            return;
        }

        Cancion temp = cabeza;

        System.out.println("\n----- PLAYLIST -----");

        while (temp != null) {
            System.out.println(temp);
            temp = temp.siguiente;
        }
    }
}