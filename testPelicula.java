package list;

import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Comparator;
import java.util.TreeSet;

public class testPelicula {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        List<Pelicula> catalogo = new ArrayList<>();

        // =========================
        // AGREGAR PELICULAS
        // =========================

        catalogo.add(
                new Pelicula(
                        "Dune",
                        "Denis Villeneuve",
                        "Sci-Fi",
                        155,
                        2021,
                        9.4
                )
        );

        catalogo.add(
                new Pelicula(
                        "Blade Runner 2049",
                        "Denis Villeneuve",
                        "Cyberpunk",
                        164,
                        2017,
                        9.2
                )
        );

        catalogo.add(
                new Pelicula(
                        "Kimi no Na wa",
                        "Makoto Shinkai",
                        "Romance",
                        106,
                        2016,
                        9.8
                )
        );

        System.out.println("===== CATALOGO =====");

        for(Pelicula peli : catalogo) {
            System.out.println(peli);
        }


        catalogo.get(0).setDuracion(170);

        System.out.println("\n===== PELICULA ACTUALIZADA =====");

        for(Pelicula peli : catalogo) {
            System.out.println(peli);
        }

        Set<Pelicula> peliculasUnicas = new HashSet<>();

        peliculasUnicas.add(
                new Pelicula(
                        "Dune",
                        "Denis Villeneuve",
                        "Sci-Fi",
                        155,
                        2021,
                        9.4
                )
        );

        peliculasUnicas.add(
                new Pelicula(
                        "Dune",
                        "Denis Villeneuve",
                        "Sci-Fi",
                        155,
                        2021,
                        9.4
                )
        );

        System.out.println("\n===== PELICULAS UNICAS =====");

        for(Pelicula peli : peliculasUnicas) {
            System.out.println(peli);
        }

        Map<String, List<Pelicula>> categorias = new HashMap<>();

        for(Pelicula peli : catalogo) {

            if(!categorias.containsKey(peli.getGenero())) {

                categorias.put(
                        peli.getGenero(),
                        new ArrayList<>()
                );
            }

            categorias.get(peli.getGenero()).add(peli);
        }

        System.out.println("\n===== PELICULAS POR CATEGORIA =====");

        for(String tipo : categorias.keySet()) {

            System.out.println("\nCategoria: " + tipo);

            for(Pelicula peli : categorias.get(tipo)) {

                System.out.println(peli);
            }
        }


        System.out.println("\nIngrese titulo:");
        String titulo = teclado.nextLine();

        System.out.println("Ingrese director:");
        String director = teclado.nextLine();

        System.out.println("Ingrese categoria:");
        String categoria = teclado.nextLine();

        System.out.println("Ingrese duracion:");
        double tiempo = teclado.nextDouble();

        System.out.println("Ingrese año:");
        int estreno = teclado.nextInt();

        System.out.println("Ingrese puntuacion:");
        double puntuacion = teclado.nextDouble();

        Pelicula nueva = new Pelicula(
                titulo,
                director,
                categoria,
                tiempo,
                estreno,
                puntuacion
        );

        catalogo.add(nueva);

        if(!categorias.containsKey(categoria)) {

            categorias.put(
                    categoria,
                    new ArrayList<>()
            );
        }

        categorias.get(categoria).add(nueva);

        System.out.println("\n===== NUEVO CATALOGO =====");

        for(Pelicula peli : catalogo) {

            System.out.println(peli);
        }

        // =========================
        // BUSQUEDA
        // =========================

        System.out.println("\nIngrese pelicula a buscar:");
        teclado.nextLine();

        String buscar = teclado.nextLine();

        System.out.println("\n===== RESULTADOS =====");

        for(Pelicula peli : catalogo) {

            if(peli.getNombre().equalsIgnoreCase(buscar)) {

                System.out.println(peli);
            }
        }

        // =========================
        // ORDENAMIENTO
        // =========================

        catalogo.sort(
                Comparator.comparingDouble(Pelicula::getDuracion)
        );

        System.out.println("\n===== ORDENADAS POR DURACION =====");

        for(Pelicula peli : catalogo) {

            System.out.println(peli);
        }

        // =========================
        // TREESET
        // =========================

        Set<String> peliculasOrdenadas = new TreeSet<>();

        for(Pelicula peli : catalogo) {

            peliculasOrdenadas.add(peli.getNombre());
        }

        System.out.println("\n===== TREESET =====");

        for(String nombrePelicula : peliculasOrdenadas) {

            System.out.println(nombrePelicula);
        }

        teclado.close();
    }
}