package Presentacion;
import diminio.Pelicula;
import servicio.IservicioPeliculas;
import servicio.ServicioPeliculasArchivo;

import java.util.Scanner;

public class CatalogoPeliculas {
    public static void main(String[] args) {
        var salir = false;
        var consola = new Scanner(System.in);

        //IServicioPeliculas servicioPeliculas = new Servicio();
        IservicioPeliculas servicioPeliculas = new ServicioPeliculasArchivo();

        while(!salir){
            try{
                salir = ejecutarOpciones(consola,servicioPeliculas);
            }
            catch(Exception e){
                System.out.println("Ocurrio Un Error Si Sos Maje:"+e.getMessage());
            }

        }
    }

    private static void mostrarMenu(){
        System.out.println("""
            
            *** Catalago De Peliculas ***
            1. Agregar Pelicula
            2. Listar Peliculas
            3. Buscar Peliculas
            4. Mostrar Historial
            5. Eliminar pelicula
            6. Salir
            Opcion: 
            """);
    }
    private static boolean ejecutarOpciones(Scanner consola,IservicioPeliculas servicioPeliculas){
        System.out.println("...");
        mostrarMenu();
        var opciones=Integer.parseInt(consola.nextLine());
        var salir = false;
        switch (opciones){
            case 1->{
                System.out.println("Introduce El Nombre De La Pelicula:");

                var nombrePelicula=consola.nextLine();

                servicioPeliculas.agregarPeliculas(new Pelicula(nombrePelicula));
                servicioPeliculas.RegistrarAccion("El usuario agrego una pelicula al catalogo");

            }
            case 2->{
                servicioPeliculas.listarPeliculas();
                servicioPeliculas.RegistrarAccion("El usuario entro al catalogo de peliculas");

            }
            case 3->{
                System.out.println("Introduce El Nombre De La Pelicula a Buscar:");
                var buscar=consola.nextLine();

                servicioPeliculas.buscarPeliculas(new Pelicula(buscar));
                servicioPeliculas.RegistrarAccion("EL usuario busco una pelicula en el catalogo");
            }

            case 4->{
                System.out.println("Mostrando historial de registros");
                servicioPeliculas.MostrarHistorial();

            }

            case 5->{
                System.out.println("Ingrese la pelicula que desea eliminar: ");
                var eliminar=consola.nextLine();
                servicioPeliculas.EliminarPelicula(new Pelicula(eliminar));
                servicioPeliculas.RegistrarAccion("El usuario posiblemente elimino una pelicula");
            }
            case 6->{
                System.out.println("Esta Saliendo El Cerote...");
                salir=true;
            }
            default -> {
                System.out.println("SI SOS MAJE NO VES QUE ES DEL 1 AL 4 OMBE RAMOOOOOOS");
            }
        }
        return salir;
    }
}