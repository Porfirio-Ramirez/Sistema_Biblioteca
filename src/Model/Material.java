package Model;

public abstract class Material implements Prestable {
    /*
     * Esta clase contiene los atributos, metodo abstracto,
     * getters y implementacion de la interfaz prestable
     */
    protected String titulo;
    protected String codigo;
    protected boolean disponible;

    public Material(String titulo, String codigo) {
        this.titulo = titulo;
        this.codigo = codigo;
        this.disponible = true;
    }

    public abstract String ObtenerTipo();

    public String getTitulo() {
        return titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    @Override
    public void devolver() {
        if (!disponible) {
            disponible = true;
            System.out.println(titulo + " Ha sido devuelto.");
        } else {
            System.out.println("No estaba prestado.");
        }

    }

    @Override
    public void prestar() {
        if (disponible) {
            disponible = false;
            System.out.println(titulo + " ha sido prestado.");

        } else {
            System.out.println("No esta disponible, ya fue prestado.");
        }

    }
}
