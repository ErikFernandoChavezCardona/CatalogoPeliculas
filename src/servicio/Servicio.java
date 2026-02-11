package servicio;

import dominio.Pelicula;

import java.util.ArrayList;

public class Servicio implements IServicioPelicula{

    ArrayList<Pelicula> peliculas = new ArrayList<>();

    @Override
    public void listarPeliculas() {
        System.out.println("listando peliculas");
        peliculas.forEach(System.out::println);

    }

    @Override
    public void agregarPeliculas(Pelicula pelicula) {
        peliculas.add(pelicula);
        System.out.println("pelicula "+pelicula+" Agregada");

    }

    @Override
    public void buscarPeliculas(Pelicula pelicula) {
        var indice = peliculas.indexOf(pelicula);

        if (indice!= -1) {
            System.out.println("pelicula " + pelicula + " encontrada en el indice " + indice);
        }
        else {
            System.out.println("pelicula no encontrada");
        }

    }

    @Override
    public void eliminarPelicula(Pelicula pelicula) {

    }
}
