package servicio;

import dominio.Pelicula;

public interface IServicioPelicula {
    public void listarPeliculas();
    public void agregarPeliculas(Pelicula pelicula);
    public void buscarPeliculas(Pelicula pelicula);
    public void eliminarPelicula(Pelicula pelicula);
}
