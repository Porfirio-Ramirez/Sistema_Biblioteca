package Controller;

import java.util.Scanner;

import Model.Libro;
import Model.Material;
import Model.Revista;
import Service.BibliotecaService;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        BibliotecaService servicio = new BibliotecaService();
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ BIBLIOTECA ---");
            System.out.println("1. Agregar libro");
            System.out.println("2. Agregar revista");
            System.out.println("3. Listar materiales");
            System.out.println("4. Prestar material");
            System.out.println("5. Devolver material");
            System.out.println("6. Eliminar");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            int opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.println("Ingrese el codigo");
                    String codigo = entrada.nextLine();
                    System.out.println("Ingrese el nombre del libro");
                    String nombre = entrada.nextLine();
                    Material libro = new Libro(nombre, codigo);
                    servicio.agregarMaterial(libro);
                }
                case 2 -> {
                    System.out.println("Ingrese el codigo");
                    String codigo = entrada.nextLine();
                    System.out.println("Ingrese el nombre de la revista");
                    String nombre = entrada.nextLine();
                    Material revista = new Revista(nombre, codigo);
                    servicio.agregarMaterial(revista);
                }
                case 3 -> servicio.listarMaterial();
                case 4 -> {
                    System.out.println("Ingrese el codigo");
                    String codigo = entrada.nextLine();
                    servicio.prestarMaterial(codigo);
                }
                case 5 -> {
                    System.out.println("Ingrese el codigo");
                    String codigo = entrada.nextLine();
                    servicio.devolverMaterial(codigo);
                }
                case 6 -> {

                    System.out.println("Ingrese el codigo del material que desea eliminar");
                    String codigo = entrada.nextLine();
                    servicio.eliminarMaterial(codigo);
                }
                case 7 -> {
                    salir = true;
                    System.out.println("Gracias, hasta luego!");
                }

                default -> System.err.println("Opcion invalida!, Por favor elegir una opcion correcta.");

            }

        }
        entrada.close();
    }
}
