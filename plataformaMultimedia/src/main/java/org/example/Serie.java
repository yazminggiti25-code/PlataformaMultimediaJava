package org.example;


public class Serie extends Contenido {

    private int numeroTemporadas;
    private int numeroEpisodios;

    public Serie() {
    }

    public Serie(String titulo, String genero, double duracion, int numeroTemporadas, int numeroEpisodios) {
        super(titulo, genero, duracion);
        setNumeroTemporadas(numeroTemporadas);
        setNumeroEpisodios(numeroEpisodios);
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        if (numeroTemporadas > 0) {
            this.numeroTemporadas = numeroTemporadas;
        } else {
            this.numeroTemporadas = 1;
        }
    }
    public int getNumeroEpisodios() {
        return numeroEpisodios;
    }

    public void setNumeroEpisodios(int numeroEpisodios) {
        if(numeroEpisodios > 0){
            this.numeroEpisodios = numeroEpisodios;
        }else{
            this.numeroEpisodios = 1;
        }
    }

    /*public void reproducir() {
        System.out.println("Reproduciendo serie: " + getTitulo());
    }*/

    @Override
    public String toString() {
        return "SERIE"+"\n" +
                super.toString() +
                "Número de temporadas: " + getNumeroTemporadas();
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo serie: " + getTitulo());
    }

    @Override
    public String obtenerTipoContenido() {
        return "Serie";
    }

    @Override
    public double obtenerTiempoTotal() {
        return getDuracion() * getNumeroEpisodios();
    }

    @Override
    public String obtenerDatosParticulares() {
        return "Temporadas: " + getNumeroTemporadas() +
                "\nEpisodios: " + getNumeroEpisodios();
    }
}