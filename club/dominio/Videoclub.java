package club.dominio;

import java.util.ArrayList;
import java.util.List;
import club.excepcion.ContenidoNoDisponibleException;
import club.repositorio.RepositorioArchivo;

public class Videoclub {
    private List<Persona> personas;
    private List<Contenido> catalogo;
    
    private RepositorioArchivo<Persona> repoPersonas;
    private RepositorioArchivo<Contenido> repoCatalogo;

    public Videoclub() {
        this.repoPersonas = new RepositorioArchivo<>("personas.dat");
        this.repoCatalogo = new RepositorioArchivo<>("catalogo.dat");
        
        this.personas = repoPersonas.consultar();
        this.catalogo = repoCatalogo.consultar();
    }

    public void registrarPersona(Persona p) {
        if (!personas.contains(p)) {
            personas.add(p);
            repoPersonas.guardar(personas);
        }
    }

    public void eliminarPersona(int dni) {
        Persona p = buscarPersonaPorDni(dni);
        if (p != null) {
            personas.remove(p);
            repoPersonas.guardar(personas);
        }
    }

    public void actualizarPersona(int dniOriginal, Persona nuevaPersona) {
        for (int i = 0; i < personas.size(); i++) {
            if (personas.get(i).getDni() == dniOriginal) {
                personas.set(i, nuevaPersona);
                repoPersonas.guardar(personas);
                return;
            }
        }
    }

    public void agregarContenido(Contenido c) {
        catalogo.add(c);
        repoCatalogo.guardar(catalogo);
    }

    public void eliminarContenido(int id) {
        Contenido c = buscarContenidoPorId(id);
        if (c != null) {
            catalogo.remove(c);
            repoCatalogo.guardar(catalogo);
        }
    }

    public void actualizarContenido(int idOriginal, Contenido nuevoContenido) {
        for (int i = 0; i < catalogo.size(); i++) {
            if (catalogo.get(i).getId() == idOriginal) {
                catalogo.set(i, nuevoContenido);
                repoCatalogo.guardar(catalogo);
                return;
            }
        }
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public List<Contenido> getCatalogo() {
        return catalogo;
    }

    public List<Contenido> obtenerContenidoDisponible() {
        List<Contenido> disponibles = new ArrayList<>();
        for (Contenido c : catalogo) {
            if (c.getEstado() == EstadoContenido.DISPONIBLE) {
                disponibles.add(c);
            }
        }
        return disponibles;
    }

    public void alquilarContenido(int dni, String titulo) throws ContenidoNoDisponibleException {
        Persona persona = buscarPersonaPorDni(dni);
        if (persona == null) {
            throw new IllegalArgumentException("El suscriptor con DNI " + dni + " no existe.");
        }
        
        Contenido contenido = buscarContenidoPorTitulo(titulo);
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido '" + titulo + "' no existe en el catálogo.");
        }
        
        if (contenido.getEstado() != EstadoContenido.DISPONIBLE) {
            throw new ContenidoNoDisponibleException("El contenido '" + titulo + "' no está disponible actualmente.");
        }
        
        contenido.setEstado(EstadoContenido.ALQUILADO);
        repoCatalogo.guardar(catalogo);
    }

    public void devolverContenido(int dni, String titulo) {
        Persona persona = buscarPersonaPorDni(dni);
        if (persona == null) {
            throw new IllegalArgumentException("El suscriptor con DNI " + dni + " no existe.");
        }
        
        Contenido contenido = buscarContenidoPorTitulo(titulo);
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido '" + titulo + "' no existe.");
        }
        
        contenido.setEstado(EstadoContenido.DISPONIBLE);
        repoCatalogo.guardar(catalogo);
    }

    public Persona buscarPersonaPorDni(int dni) {
        for (Persona p : personas) {
            if (p.getDni() == dni) return p;
        }
        return null;
    }

    private Contenido buscarContenidoPorTitulo(String titulo) {
        for (Contenido c : catalogo) {
            if (c.getTitulo().equalsIgnoreCase(titulo)) return c;
        }
        return null;
    }

    public Contenido buscarContenidoPorId(int id) {
        for (Contenido c : catalogo) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}