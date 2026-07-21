package club.dominio;

public class Suscriptor extends Persona {
    private static final long serialVersionUID = 1L;

    private String plan;

    public Suscriptor(int dni, String nombre, String apellido, String plan) {
        super(dni, nombre, apellido);
        this.plan = plan;
    }

    public String getPlan() { return plan; }

    @Override
    public void mostrarInfo() {
        System.out.println("Suscriptor [Plan: " + plan + "] " + getApellido() + ", " + getNombre());
    }
    
    @Override
    public String toString() {
        return "Plan: " + plan;
    }
}