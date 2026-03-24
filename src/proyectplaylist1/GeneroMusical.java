package proyectplaylist1;

public class GeneroMusical {

    String nombre;
    String descripcion;

    public GeneroMusical(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return nombre + " - " + descripcion;
    }
}
