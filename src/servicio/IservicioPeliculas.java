package servicio;

import diminio.Pelicula;

public interface IservicioPeliculas {
    public void listarPeliculas();
    public void agregarPeliculas(Pelicula nombre);
    public void buscarPeliculas(Pelicula nombre);
    public void RegistrarAccion(String accion);
    public void MostrarHistorial();
    public void EliminarPelicula(Pelicula nombre);


}
