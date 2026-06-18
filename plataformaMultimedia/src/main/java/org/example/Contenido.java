package org.example;

public abstract class  Contenido {
    private String titulo;
    private String genero;
    private double duracion;

    public Contenido() {
    }

    public Contenido(String titulo, String genero, double duracion){
        setTitulo(titulo);
        setGenero(genero);
        setDuracion(duracion);
    }

    public String getTitulo () {
        return titulo;
    }

    public void setTitulo (String titulo){
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            this.titulo = "Sin título";
        }
    }

    public String getGenero () {
        return genero;
    }

    public void setGenero (String genero){
        if (genero != null && !genero.trim().isEmpty()) {
            this.genero = genero;
        } else {
            this.genero = "Sin género";
        }
    }

    public double getDuracion () {
        return duracion;
    }

    public void setDuracion ( double duracion){
        if (duracion > 0) {
            this.duracion = duracion;
        } else {
            this.duracion = 1;
        }
    }

   /* public void reproducir () {
        System.out.println("Reproduciendo contenido: " + getTitulo());
    }*/

    @Override
    public String toString () {
        return "Título: " + getTitulo() + "\n" +
                "Género: " + getGenero() + "\n" +
                "Duración: " + getDuracion() + " min\n";
    }

    public String obtenerDatosGenerales(){
        return "Título: " + getTitulo() + "\n" +
                "Género: " + getGenero() + "\n" +
                "Duración: " + getDuracion();
    }
    public abstract void reproducir();
    public abstract String obtenerTipoContenido();
    public abstract double obtenerTiempoTotal();
    public abstract String obtenerDatosParticulares();


}

