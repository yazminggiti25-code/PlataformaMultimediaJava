package org.example;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Contenido> contenidos = new ArrayList<>();

        int opcion;

        do {

            System.out.println("\n"+"===== PLATAFORMA MULTIMEDIA =====");
            System.out.println("1. Registrar película");
            System.out.println("2. Registrar serie");
            System.out.println("3. Registrar podcast");
            System.out.println("4. Mostrar todo el contenido registrado");
            System.out.println("5. Reproducir todo el contenido");
            System.out.println("6. Mostrar solo películas");
            System.out.println("7. Mostrar solo series");
            System.out.println("8. Mostrar solo podcasts");
            System.out.println("9. Mostrar tiempo total");
            System.out.println("10. Mostrar número de episodios");
            System.out.println("11. Mostrar datos generales");
            System.out.println("12. Mostrar datos particulares");
            System.out.println("13. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Título: ");
                    String tituloP = sc.nextLine();

                    System.out.print("Género: ");
                    String generoP = sc.nextLine();

                    System.out.print("Duración: ");
                    double duracionP = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Director: ");
                    String director = sc.nextLine();

                    contenidos.add(new Pelicula(tituloP, generoP, duracionP, director));

                    System.out.println("Película registrada.");
                    break;

                case 2:

                    System.out.print("Título: ");
                    String tituloS = sc.nextLine();

                    System.out.print("Género: ");
                    String generoS = sc.nextLine();

                    System.out.print("Duración: ");
                    double duracionS = sc.nextDouble();

                    System.out.print("Número de temporadas: ");
                    int temporadas = sc.nextInt();

                    System.out.print("Número de episodios: ");
                    int episodios = sc.nextInt();
                    sc.nextLine();

                    contenidos.add(new Serie(tituloS, generoS,duracionS,temporadas, episodios));

                    System.out.println("Serie registrada.");
                    break;

                case 3:

                    System.out.print("Título: ");
                    String tituloPod = sc.nextLine();

                    System.out.print("Género: ");
                    String generoPod = sc.nextLine();

                    System.out.print("Duración: ");
                    double duracionPod = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Nombre del presentador: ");
                    String presentador = sc.nextLine();

                    contenidos.add(new Podcast(tituloPod, generoPod, duracionPod, presentador));

                    System.out.println("Podcast registrado.");
                    break;

                case 4:

                    if (contenidos.isEmpty()) {
                        System.out.println("No hay contenido registrado.");
                    } else {
                        for (Contenido c : contenidos) {
                            System.out.println("\n--------------------");
                            System.out.println(c);
                        }
                    }

                    break;

                case 5:

                    if (contenidos.isEmpty()) {
                        System.out.println("No hay contenido registrado.");
                    } else {
                        for (Contenido c : contenidos) {
                            c.reproducir();
                        }
                    }

                    break;

                case 6:
                    for(Contenido c : contenidos){
                        if(c.obtenerTipoContenido().equals("Película")){
                            System.out.println(c);
                        }
                    }
                    break;

                case 7:
                    for(Contenido c : contenidos){
                        if(c.obtenerTipoContenido().equals("Serie")){
                            System.out.println(c);
                        }
                    }
                    break;

                case 8:
                    for(Contenido c : contenidos){
                        if(c.obtenerTipoContenido().equals("Podcast")){
                            System.out.println(c);
                        }
                    }
                    break;

                case 9:
                    for(Contenido c : contenidos){
                        System.out.println(
                                c.getTitulo() +
                                        " -> " +
                                        c.obtenerTiempoTotal() +
                                        " minutos"
                        );
                    }
                    break;
                case 10:
                    for(Contenido c : contenidos){

                        if(c instanceof Serie){

                            Serie s = (Serie)c;

                            System.out.println(
                                    s.getTitulo() +
                                            " -> Episodios: " +
                                            s.getNumeroEpisodios()
                            );
                        }
                    }
                    break;

                case 11:
                    for(Contenido c : contenidos){
                        System.out.println(c.obtenerDatosGenerales());
                        System.out.println("----------------");
                    }
                    break;

                case 12:
                    for(Contenido c : contenidos){
                        System.out.println(c.obtenerDatosParticulares());
                        System.out.println("----------------");
                    }
                    break;
                case 13:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 13);

        sc.close();
    }
}