package org.example;

public class Pelicula extends Contenido {
    private String director;

    public Pelicula() {
    }

    public Pelicula(String titulo, String genero, double duracion, String director) {
        super(titulo, genero, duracion);
        setDirector(director);
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if (director != null && !director.trim().isEmpty()) {
            this.director = director;
        } else {
            this.director = "Desconocido";
        }
    }

   /* public void reproducir() {
        System.out.println("Reproduciendo película: " + getTitulo());
    }*/

    @Override
    public String toString() {
        return "PELÍCULA"+"\n" +
                super.toString() +
                "Director: " + getDirector();
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo película: " + getTitulo());
    }

    @Override
    public String obtenerTipoContenido() {
        return "Película";
    }

    @Override
    public double obtenerTiempoTotal() {
        return getDuracion();
    }

    @Override
    public String obtenerDatosParticulares() {
        return "Director: " + getDirector();
    }
}