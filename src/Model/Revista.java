package Model;

public class Revista extends Material {

    public Revista(String titulo, String codigo) {
        super(titulo, codigo);
    }

    @Override
    public String ObtenerTipo() {
        return "Revista";
    }

}
