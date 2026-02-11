package servicio;

import diminio.Pelicula;

import java.io.*;

public class ServicioPeliculasArchivo implements IservicioPeliculas{

    private final String NOMBRE_ARCHIVO="peliculas.txt";
    private final String NOMBRE_HISTORIAL="historial.txt";

    public ServicioPeliculasArchivo(){
        var archivo=new File(NOMBRE_ARCHIVO);
        try{
            if(archivo.exists()){
                System.out.println("Ya existe el archivo");
            }
            else{
                var salida=new PrintWriter(new FileWriter(archivo));
                System.out.println("Archivo creado con exito");
            }
        } catch (IOException e) {
            System.out.println("Error al abrir el archivo");
        }
    }
    @Override
    public void listarPeliculas() {
        var archivo =new File(NOMBRE_ARCHIVO);
        try {
            System.out.println("Listando las peliculas...");
            //Abrir el archivo para lectura
            var entrada=new BufferedReader(new FileReader(archivo));
            //Leemos linea por linea el archivo
            String linea;
            linea=entrada.readLine();

            //Ciclos para leer todo_ el documento
            while(linea!=null){
                var pelicula=new Pelicula(linea);
                System.out.println(pelicula);
                //volvemos a llamar y captura el calor de la siguiente

                linea=entrada.readLine();

            }
            entrada.close();

        }catch(Exception e){
            System.out.println("Error al abrir el archivo");
        }
    }

    @Override
    public void agregarPeliculas(Pelicula pelicula) {
        boolean anexar=false;
        var archivo=new File(NOMBRE_ARCHIVO);
        try {
            if(archivo.exists()){
                anexar=archivo.exists();
                var salida=new PrintWriter(new FileWriter(archivo,anexar));
                //agregar la pelicula

                salida.println(pelicula);
                salida.close();
                System.out.println("Se agrego la peli..."+pelicula+" al archivo");

            }

        }catch (Exception e){
            System.out.println("Error al agregar la peli al archivo");
        }
    }

    @Override
    public void buscarPeliculas(Pelicula pelicula) {

        var archivo=new File(NOMBRE_ARCHIVO);


        try {
            var entrada=new BufferedReader(new FileReader(archivo));
            String lineaTexto;
            lineaTexto=entrada.readLine();
            var indice=1;
            var encontrada=false;

            var peliculaBuscar=pelicula.getNombre();


            //recorrer archivo
            while (lineaTexto!=null){
                if(peliculaBuscar!=null&&peliculaBuscar.equalsIgnoreCase(lineaTexto)){
                    System.out.println("Pelicula " + lineaTexto + " encontrada en el indice " + indice);
                    encontrada=true;
                    break;
                }
                lineaTexto = entrada.readLine(); // MOVIDO DENTRO DEL WHILE
                indice++;




            }//while
            entrada.close();

            if (!encontrada) {
                System.out.println("No se encontro la pelicula: " + peliculaBuscar);
            }

        }catch (Exception e){
            System.out.println("No se encontro la pelicula en el archivo");
        };
    }

    @Override
    public void RegistrarAccion(String accion) {
        File archivo=new File(NOMBRE_HISTORIAL);
        boolean anexar=false;

        try{
            if(!archivo.exists()){
                anexar=archivo.exists();
                var salida = new PrintWriter(new FileWriter(archivo, anexar));
                salida.println(new java.util.Date()+" - "+accion);
                salida.close();
            }
            else{
                anexar=archivo.exists();
                var salida = new PrintWriter(new FileWriter(archivo, anexar));
                salida.println(new java.util.Date()+" - "+accion);
                salida.close();
            }


        }catch (Exception e){
            System.out.println("Error al registrar en el historial");
        }
    }

    @Override
    public void MostrarHistorial() {
        File archivo =new File(NOMBRE_HISTORIAL);
        try {
            if(!archivo.exists()){
                System.out.println("No hay acciones registradas en el historial");
            }
            var entrada=new BufferedReader(new FileReader(archivo));
            //Leemos linea por linea el archivo
            String linea;
            linea=entrada.readLine();

            //Ciclos para leer todo_ el documento
            while(linea!=null){

                System.out.println(linea);
                //volvemos a llamar y captura el calor de la siguiente

                linea=entrada.readLine();

            }
            entrada.close();

        }catch(Exception e){
            System.out.println("Error al abrir el archivo");
        }

    }


    @Override
    public void EliminarPelicula(Pelicula pelicula) {
        File archivoOriginal = new File(NOMBRE_ARCHIVO);
        File archivoTemporal = new File("peliculas_temp.txt");
        boolean encontrada = false;

        try (var entrada = new BufferedReader(new FileReader(archivoOriginal));
             var salida = new PrintWriter(new FileWriter(archivoTemporal))) {

            String lineaTexto = entrada.readLine();
            String peliculaAEliminar = pelicula.getNombre();

            while (lineaTexto != null) {

                if (peliculaAEliminar != null && !peliculaAEliminar.equalsIgnoreCase(lineaTexto)) {
                    salida.println(lineaTexto);

                } else {

                    encontrada = true;
                }
                lineaTexto = entrada.readLine();
            }

        } catch (Exception e) {
            System.out.println("Error procesando el archivo");
        }

        // 2. Sustitución de archivos
        actualizarArchivos(archivoOriginal, archivoTemporal, encontrada, pelicula.getNombre());
    }
    private void actualizarArchivos(File original, File temporal, boolean encontrada, String nombre) {
        if (encontrada) {
            // Intentar borrar el original y renombrar el temporal
            if (original.delete()) {
                if (temporal.renameTo(original)) {
                    System.out.println("Película '" + nombre + "' eliminada correctamente.");
                    RegistrarAccion("Se eliminó la película: " + nombre);
                }
            }
        } else {
            temporal.delete(); // Borramos el archivo temporal si no hubo cambios
            System.out.println("No se encontró la película para eliminar.");
        }
    }

}