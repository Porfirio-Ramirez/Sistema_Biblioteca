package Model;

public class Libro extends Material {

    public Libro(String titulo, String codigo) {
        super(titulo, codigo);
    }

    @Override
    public String ObtenerTipo() {
        return "Libro";
    }

}
