package list;

import java.util.Objects;

public class Pelicula {

    private String titulo;
    private String creador;
    private String categoria;
    private double tiempo;
    private int estreno;
    private double puntuacion;

    public Pelicula(String titulo,
                    String creador,
                    String categoria,
                    double tiempo,
                    int estreno,
                    double puntuacion) {

        this.titulo = titulo;
        this.creador = creador;
        this.categoria = categoria;
        this.tiempo = tiempo;
        this.estreno = estreno;
        this.puntuacion = puntuacion;
    }

    public String getNombre() {
        return titulo;
    }

    public String getDirector() {
        return creador;
    }

    public String getGenero() {
        return categoria;
    }

    public double getDuracion() {
        return tiempo;
    }

    public int getAnio() {
        return estreno;
    }

    public double getRating() {
        return puntuacion;
    }

    public void setNombre(String titulo) {
        this.titulo = titulo;
    }

    public void setDirector(String creador) {
        this.creador = creador;
    }

    public void setGenero(String categoria) {
        this.categoria = categoria;
    }

    public void setDuracion(double tiempo) {
        this.tiempo = tiempo;
    }

    public void setAnio(int estreno) {
        this.estreno = estreno;
    }

    public void setRating(double puntuacion) {
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return "Film{" +
                "titulo='" + titulo + '\'' +
                ", creador='" + creador + '\'' +
                ", categoria='" + categoria + '\'' +
                ", tiempo=" + tiempo +
                ", estreno=" + estreno +
                ", puntuacion=" + puntuacion +
                '}';
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Pelicula))
            return false;

        Pelicula peli = (Pelicula) obj;

        return titulo.equalsIgnoreCase(peli.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo.toLowerCase());
    }
}