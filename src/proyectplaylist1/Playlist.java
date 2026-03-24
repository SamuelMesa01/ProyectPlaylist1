package proyectplaylist1;
public class Playlist {
    Cancion cabeza;
    public void agregarCancion(String nombre, String artista, int duracion) {
        Cancion nueva = new Cancion(nombre, artista, duracion);
        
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
        
    }
    public void eliminarCancion() {
        
    }
    public void buscarCancion() {
        
    }
    public void contarCancion() {
        
    }
}
