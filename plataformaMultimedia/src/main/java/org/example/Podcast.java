package org.example;

public class Podcast extends Contenido {

    private String nombrePresentador;

    public Podcast() {
    }

    public Podcast(String titulo, String genero, double duracion, String nombrePresentador) {
        super(titulo, genero, duracion);
        setNombrePresentador(nombrePresentador);
    }

    public String getNombrePresentador() {
        return nombrePresentador;
    }

    public void setNombrePresentador(String nombrePresentador) {
        if (nombrePresentador != null && !nombrePresentador.trim().isEmpty()) {
            this.nombrePresentador = nombrePresentador;
        } else {
            this.nombrePresentador = "Desconocido";
        }
    }

    /*public void reproducir() {
        System.out.println("Reproduciendo podcast: " + getTitulo());
    }*/

    @Override
    public String toString() {
        return "PODCAST"+"\n" +
                super.toString() +
                "Presentador: " + getNombrePresentador();
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo podcast: " + getTitulo());
    }

    @Override
    public String obtenerTipoContenido() {
        return "Podcast";
    }

    @Override
    public double obtenerTiempoTotal() {
        return getDuracion();
    }

    @Override
    public String obtenerDatosParticulares() {
        return "Presentador: " + getNombrePresentador();
    }
}
