package presentacion;

import dominio.Pelicula;
import servicio.IServicioPelicula;
import servicio.Servicio;
import servicio.ServicioPeliculasArchivo;

import java.util.Scanner;

public class CatalagoPeliculas {
    public static void main() {
        //declarar variables
        var salir = false;
        var consola = new Scanner(System.in);

        //agregamos la implementacion de los servicios
        //IServicioPelicula servicioPelicula=new Servicio();
        IServicioPelicula servicioPelicula=new ServicioPeliculasArchivo();


        while (!salir){
            try {
                mostrarMenu();
                salir=ejecutarServicio(consola,servicioPelicula);
                System.out.println("...");
            }
            catch (Exception e){
                System.out.println("ocurrio un error: "+ e.getMessage());
            }
        }
    }//fin main

    private static void mostrarMenu(){
        System.out.println("""
                *** Catalago de peliculas ***
                1. Agregar peliculas
                2. Listar peliculas
                3. Buscar Peliculas
                4. Eliminar peliculas
                5. Salir
                """);
    }//mostrar menu

    private static boolean ejecutarServicio(Scanner consola,IServicioPelicula servicioPelicula){
        System.out.println("Opcion: ");
        var opcion=Integer.parseInt(consola.nextLine());
        var salir = false;

        switch (opcion){
            case 1->{
                System.out.println("Escribe el nombre de la pelicula a agregar: ");
                var nombrePelicula = consola.nextLine();
                servicioPelicula.agregarPeliculas(new Pelicula(nombrePelicula));
            }//1

            case 2->{
                servicioPelicula.listarPeliculas();
            }//2

            case 3->{
                System.out.println("escribe el nombre de la pelicula a buscar: ");
                var buscarPelicula=consola.nextLine();
                servicioPelicula.buscarPeliculas(new Pelicula(buscarPelicula));
            }//3

            case 4->{
                System.out.println("escribe el nombre de la pelicula a eliminar");
                var eliminarPelicula=consola.nextLine();
                servicioPelicula.eliminarPelicula(new Pelicula(eliminarPelicula));
            }

            case 5->{
                System.out.println("A salido del programa");
                salir=true;

            }//5
            default -> {
                System.out.println("Opcion no valida");
            }
        }
        return salir;
    }//ejecutar servicio
}
