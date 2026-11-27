/**
 * Representa una pelicula en cartelera del cine Cine-Estreno.
 */
public class Pelicula
{
    private String titulo;
    private int sala;
    private int duracionMinutos;
    private double precioEntrada;

    /**
     * Crea una nueva pelicula con todos sus datos iniciales.
     */
    public Pelicula(String titulo, int sala, int duracionMinutos, double precioEntrada)
    {
        this.titulo = titulo;
        this.sala = sala;
        this.duracionMinutos = duracionMinutos;
        this.precioEntrada = precioEntrada;
    }

    /**
     * Devuelve el titulo de la pelicula.
     */
    public String getTitulo()
    {
        // TODO: devolver el titulo de la pelicula
        return "";
    }

    /**
     * Devuelve el numero de sala en la que se proyecta.
     */
    public int getSala()
    {
        // TODO: devolver la sala de la pelicula
        return 0;
    }

    /**
     * Devuelve la duracion de la pelicula en minutos.
     */
    public int getDuracionMinutos()
    {
        // TODO: devolver la duracion en minutos
        return 0;
    }

    /**
     * Devuelve el precio actual de la entrada.
     */
    public double getPrecioEntrada()
    {
        // TODO: devolver el precio de la entrada
        return 0.0;
    }

    /**
     * Imprime en la terminal el cartel informativo de la pelicula.
     */
    public void imprimirCartel()
    {
        // TODO: mostrar por pantalla el cartel de la pelicula
    }

    /**
     * Aumenta el precio de la entrada en la cantidad indicada.
     */
    public void subirPrecio(double incremento)
    {
        // TODO: sumar incremento al precio de la entrada
    }
}
