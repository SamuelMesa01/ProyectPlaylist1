package proyectplaylist1;

import java.util.Scanner;
import java.util.Date;

public class ProyectoPlaylist {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Usuario usuario = new Usuario("Samuel", 18, "Colombia");

        int opcion;

        do {

            System.out.println("\n========== MENU PLAYLIST ==========");
            System.out.println("1. Crear nueva playlist");
            System.out.println("2. Agregar cancion");
            System.out.println("3. Mostrar playlist");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    usuario.crearPlaylist();
                    System.out.println("✅ Playlist creada correctamente");
                    break;

                case 2:

                    if (!usuario.tienePlaylist()) {
                        System.out.println("⚠️ Primero debes crear una playlist");
                        break;
                    }

                    System.out.print("Nombre de la cancion: ");
                    String nombreCancion = sc.nextLine();

                    System.out.print("Nombre del artista: ");
                    String nombreArtista = sc.nextLine();

                    System.out.print("Nombre del album: ");
                    String nombreAlbum = sc.nextLine();

                    System.out.print("Duracion (segundos): ");
                    int duracion = sc.nextInt();
                    sc.nextLine();

                    GeneroMusical genero = new GeneroMusical("Urbano", "Genero musical");
                    Artista artista = new Artista(nombreArtista, "Colombia", new Date(), genero);
                    Album album = new Album(nombreAlbum, artista, 2023);

                    usuario.getPlaylist().agregarCancion(nombreCancion, artista, album, duracion);

                    System.out.println("🎵 Cancion agregada correctamente");
                    break;

                case 3:

                    if (!usuario.tienePlaylist()) {
                        System.out.println("⚠️ No hay playlist creada");
                    } else {
                        usuario.getPlaylist().mostrarPlaylist();
                    }
                    break;

                case 4:
                    System.out.println("👋 Programa finalizado");
                    break;

                default:
                    System.out.println("❌ Opcion invalida");
            }

        } while (opcion != 4);

        sc.close();
    }
}