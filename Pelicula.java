/**
 * Representa una pelicula en cartelera del cine Cine-Estreno.
 */
public class Pelicula
{
    private String titulo;
    private int sala;
    private int duracionMinutos;
    private double precioEntrada;
    private static final double diaDelEspectador = 1.5;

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
        return titulo;
    }

    /**
     * Devuelve el numero de sala en la que se proyecta.
     */
    public int getSala()
    {
        // TODO: devolver la sala de la pelicula
        return sala;
    }

    /**
     * Devuelve la duracion de la pelicula en minutos.
     */
    public int getDuracionMinutos()
    {
        // TODO: devolver la duracion en minutos
        return duracionMinutos;
    }

    /**
     * Devuelve el precio actual de la entrada.
     */
    public double getPrecioEntrada()
    {
        // TODO: devolver el precio de la entrada
        return precioEntrada;
    }

    /**
     * Imprime en la terminal el cartel informativo de la pelicula.
     */
    public void imprimirCartel()
    {
        // TODO: mostrar por pantalla el cartel de la pelicula
        System.out.println("Película: " + titulo + " | Sala: " + sala + " | Duración: " + duracionMinutos + " min" + " | Precio: " + precioEntrada + " euros" + " | Día del espectador: " + (precioEntrada - diaDelEspectador)); 
    }

    /**
     * Aumenta el precio de la entrada en la cantidad indicada.
     */
    public void subirPrecio(double incremento)
    {
        // TODO: sumar incremento al precio de la entrada
        precioEntrada = precioEntrada + incremento;
    }
}
