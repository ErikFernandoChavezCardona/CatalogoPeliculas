package servicio;

import dominio.Pelicula;

import java.io.*;

public class ServicioPeliculasArchivo implements IServicioPelicula{
    private final String NOMBRE_ARCHIVO="peliculas.txt";

    //constructor


    public ServicioPeliculasArchivo() {
        var archivo=new File(NOMBRE_ARCHIVO);

        try {
            if (archivo.exists()){
                System.out.println("el archivo ya existe");

            }
            else {
                var salida=new PrintWriter(new FileWriter(archivo));
            }
        } catch (Exception e) {
            System.out.println("ocurrio un error "+e.getMessage());
        }
    }

    @Override
    public void listarPeliculas() {
        var archivo=new File(NOMBRE_ARCHIVO);

        try {
            if (archivo.exists()){
                System.out.println("***lista de peliculas*** ");
                //abrir el archivo para la lectura
                var entrada = new BufferedReader(new FileReader(archivo));
                //leemos linea a linea el archivo
                String linea;
                linea= entrada.readLine(); //empieza por la linea 1, no hay linea 0

                //ciclo para leer toddo el documento
                while (linea!=null){
                    var pelicula = new Pelicula(linea);
                    System.out.println(pelicula);
                    //volvemos a llamar y capturar el valor de la siguiente linea
                    linea=entrada.readLine();
                }
                //cerrar el archivo
                entrada.close();
            }

        } catch (Exception e) {
            System.out.println("ocurrio un error"+e.getMessage());
        }

    }

    @Override
    public void agregarPeliculas(Pelicula pelicula) {
        boolean anexar = false;
        var archivo = new File(NOMBRE_ARCHIVO);

        try {
            if (archivo.exists()){
                anexar=archivo.exists();
                var salida=new PrintWriter(new FileWriter(archivo,anexar));
                //agregar la pelicula
                salida.println(pelicula);

                System.out.println("se agrego la pelicula "+pelicula+" al archivo.");

                salida.close();
            }

        } catch (Exception e) {
            System.out.println("ocurrio un error"+ e.getMessage());
        }

    }

    @Override
    public void buscarPeliculas(Pelicula pelicula) {
            File archivo = new File(NOMBRE_ARCHIVO);

            try {
                BufferedReader entrada = new BufferedReader(new FileReader(archivo));
                String lineaTexto = entrada.readLine();
                int indice = 1;
                boolean encontrada = false;

                for(String peliculaBuscar = pelicula.getNombre(); lineaTexto != null; ++indice) {
                    if (peliculaBuscar != null && peliculaBuscar.equalsIgnoreCase(lineaTexto)) {
                        encontrada = true;
                        break;
                    }

                    lineaTexto = entrada.readLine();
                }

                if (encontrada) {
                    System.out.println("Peli " + lineaTexto + " esta aqui papa! en  linea " + indice);
                } else {
                    System.out.println("Peli " + pelicula.getNombre() + " no encontrado");
                }

                entrada.close();
            } catch (Exception e) {
                System.out.println("Error al buscar el archivo" + e.getMessage());
            }

    }

    @Override
    public void eliminarPelicula(Pelicula pelicula) {
        var archivoOriginal = new File(NOMBRE_ARCHIVO);
        var archivoTemporal = new File("Temporal.txt");

        try {
            if (archivoOriginal.exists()){
                var entrada =new BufferedReader(new FileReader(archivoOriginal));
                var salida =new PrintWriter(new FileWriter(archivoTemporal));

                String lineaTexto;
                var encontrado = false;

                while ((lineaTexto=entrada.readLine())!=null){
                    if (!lineaTexto.equalsIgnoreCase(pelicula.getNombre())){
                        salida.println(lineaTexto);
                    }
                    else {
                        encontrado =true;
                    }
                }
                entrada.close();
                salida.close();

                if (encontrado){
                    if (archivoOriginal.delete()){
                        archivoTemporal.renameTo(archivoOriginal);

                        System.out.println("Pelicula "+pelicula+" a sido eliminada.");
                    }
                }
                else {
                    archivoTemporal.delete();
                    System.out.println("La pelicula "+ pelicula+" no fue encontrada.");
                }
            }

        } catch (Exception e) {
            System.out.println("Ocurrio un error"+ e.getMessage());
        }
    }
}
