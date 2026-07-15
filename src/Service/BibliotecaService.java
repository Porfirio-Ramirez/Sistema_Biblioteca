package Service;

import java.util.ArrayList;
import java.util.List;

import Model.Material;

public class BibliotecaService {
    // Lista de materiales.
    private List<Material> materiales = new ArrayList<>();

    // Metodo para agregar materiales.
    public void agregarMaterial(Material material) {
        Material existente = buscarPorCodigo(material.getCodigo());
        if (existente == null) {
            materiales.add(material);
            System.out.println(material.getTitulo() + " Agregado correctamente.");
        } else {
            System.out.println("Ya existe un material con este codigo " + material.getCodigo() + ".");
        }

    }

    /*
     * Metodo que elimina un material, primero
     * validamos que exista el codigo del material
     */
    public void eliminarMaterial(String codigo) {
        Material material = buscarPorCodigo(codigo);

        if (material == null) {
            System.out.println("No existe material con ese codigo.");
        } else if (!material.isDisponible()) {
            System.out.println("No se puede eliminar el material esta prestado actualmente.");
        } else {
            materiales.remove(material);
            System.out.println(material.getTitulo() + " eliminado correctamente.");
        }
    }

    // Metodo que se encarga de la logica para prestar un material
    public void prestarMaterial(String codigo) {
        Material material = buscarPorCodigo(codigo);
        if (material != null) {
            material.prestar();

        } else {
            System.out.println("No existe material con ese codigo.");
        }
    }

    // Metodo que se encarga de la logica para devolver un material
    public void devolverMaterial(String codigo) {
        Material material = buscarPorCodigo(codigo);
        if (material != null) {
            material.devolver();
        } else {
            System.out.println("No existe material con ese codigo.");
        }
    }

    // Este metodo se encarga de listar todos los materiales registrado
    public void listarMaterial() {
        if (materiales.isEmpty()) {
            System.out.println("No hay material registrado, por favor registrar al menos un material.");
        } else {
            System.out.println("Listado de material");
            for (Material m : materiales) {

                System.out.println("=========================");
                System.out.println("Codigo: " + m.getCodigo());
                System.out.println("=========================");
                System.out.println("Titulo: " + m.getTitulo());
                System.out.println("=========================");
                System.out.println("Disponible: " + (m.isDisponible() ? "Si" : "No"));
                System.out.println("=========================");
                System.out.println("Tipo: " + m.ObtenerTipo());
                System.out.println("=========================");

            }
        }

    }

    // Este metodo se encarga de buscar el codigo del material recurriendo el ciclo
    // for
    private Material buscarPorCodigo(String codigo) {
        for (Material m : materiales) {
            if (m.getCodigo().equals(codigo)) {
                return m;
            }

        }
        return null;
    }
}
