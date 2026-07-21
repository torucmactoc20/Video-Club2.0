package club.dominio;

public class Serie extends Contenido {
    private static final long serialVersionUID = 1L;

    private int temporadas;
    private double duracionEpisodio;

    public Serie(int id, String titulo, String genero, int temporadas, double duracionEpisodio) {
        super(id, titulo, genero);
        this.temporadas = temporadas;
        this.duracionEpisodio = duracionEpisodio;
    }

    public int getTemporadas() { return temporadas; }
    public double getDuracionEpisodio() { return duracionEpisodio; }

    @Override
    public double getDuracionTotal() {
        return this.temporadas * this.duracionEpisodio * 10; // Cálculo estimado
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo Serie: " + getTitulo());
    }

    @Override
    public void devolver() {
        System.out.println("Devolviendo Serie: " + getTitulo());
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Serie [ID: " + getId() + "] " + getTitulo()
                + " | Temporadas: " + temporadas
                + " | Estado: " + getEstado());
    }
}