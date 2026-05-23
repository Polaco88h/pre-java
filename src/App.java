import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

import com.teclab.articulo.model.Articulo.Articulo;


public class App {
    public static void main(String[] args) {

        ArrayList<Articulo> articulos = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        int opcion;
        do{
            System.out.println("*********************");
            System.out.println(" MENU DE OPCIONES ");
            System.out.println("***********************");
            System.out.println("1  - Ingresar un Articulo");
            System.out.println("2  - Listar Articulo");
            System.out.println("3  - Consultar Articulo");
            System.out.println("4  - Modificar un Articulo");
            System.out.println("5  - Eliminar un Articulo");
            System.out.println("0  - Salir");
            System.out.println("**********************");

            opcion = leerEntero(scanner, " Ingrese una opcion");

            switch (opcion) {
                case 1:
                    IngresarArticulo(scanner, articulos);
                    break;
                case 2:
                    ListarArticulo(articulos);
                    break;


                default:
                    break;
            }

        }while(opcion != 0);

        scanner.close(); 
    };
   

    public static void IngresarArticulo(Scanner scanner, ArrayList<Articulo> articulos){

        System.out.println("INGRESAR ARTICULO");

        int codigo = leerEntero(scanner, "Ingrese el código del artículo: ");

        if (buscarArticuloPorCodigo(articulos, codigo) != null) {
            System.out.println("Error: ya existe un artículo con ese código.");
            return;
        }
        String nombre = leerTextoNoVacio(scanner, "Ingrese el nombre del artículo: ");
        double precio = leerDoubleNoNegativo(scanner, "Ingrese el precio del artículo: ");

        
        Articulo articulo = new Articulo(codigo, nombre, precio ,categoria);

        
        articulos.add(articulo);

        System.out.println("Artículo ingresado correctamente.");

    }

    public static void ListarArticulo(ArrayList<Articulo> articulos){

        System.out.println("\n--- LISTADO DE ARTÍCULOS ---");

        if (articulos.isEmpty()) {
            System.out.println("No hay artículos cargados.");
            return;
        }

        for (Articulo articulo : articulos) {
            System.out.println(articulo);
        }
        
    }
    public static void consultarArticulo(Scanner scanner, ArrayList<Articulo> articulos) {

        System.out.println("\n--- CONSULTAR ARTÍCULO ---");

        if (articulos.isEmpty()) {
            System.out.println("No hay artículos cargados.");
            return;
        }

        int codigo = leerEntero(scanner, "Ingrese el código del artículo a consultar: ");

        Articulo articulo = buscarArticuloPorCodigo(articulos, codigo);

        if (articulo == null) {
            System.out.println("El artículo no existe.");
        } else {
            System.out.println("Artículo encontrado:");
            System.out.println(articulo);
        }
    }
    public static void modificarArticulo(Scanner scanner, ArrayList<Articulo> articulos) {

        System.out.println("\n--- MODIFICAR ARTÍCULO ---");

        if (articulos.isEmpty()) {
            System.out.println("No hay artículos cargados.");
            return;
        }

        int codigo = leerEntero(scanner, "Ingrese el código del artículo a modificar: ");

        Articulo articulo = buscarArticuloPorCodigo(articulos, codigo);

        if (articulo == null) {
            System.out.println("El artículo no existe.");
            return;
        }

        String nuevoNombre = leerTextoNoVacio(scanner, "Ingrese el nuevo nombre del artículo: ");
        double nuevoPrecio = leerDoubleNoNegativo(scanner, "Ingrese el nuevo precio del artículo: ");

        // Usamos setters para modificar el estado del objeto.
        articulo.setNombre(nuevoNombre);
        articulo.setPrecio(nuevoPrecio);

        System.out.println("Artículo modificado correctamente.");
    }
    public static void eliminarArticulo(Scanner scanner, ArrayList<Articulo> articulos) {

        System.out.println("\n--- ELIMINAR ARTÍCULO ---");

        if (articulos.isEmpty()) {
            System.out.println("No hay artículos cargados.");
            return;
        }

        int codigo = leerEntero(scanner, "Ingrese el código del artículo a eliminar: ");

        Articulo articulo = buscarArticuloPorCodigo(articulos, codigo);

        if (articulo == null) {
            System.out.println("El artículo no existe.");
            return;
        }

        articulos.remove(articulo);

        System.out.println("Artículo eliminado correctamente.");
    }
    public static Articulo buscarArticuloPorCodigo(ArrayList<Articulo> articulos, int codigo) {

        for (Articulo articulo : articulos) {
            if (articulo.getCodigo() == codigo) {
                return articulo;
            }
        }

        return null;
    }
    

    public static int leerEntero(Scanner scanner, String mensaje) {

        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
            }
        }
    }
     public static double leerDoubleNoNegativo(Scanner scanner, String mensaje) {

        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine());

                if (valor < 0) {
                    System.out.println("Error: el precio no puede ser negativo.");
                    continue;
                }

                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número decimal válido.");
            }
        }
    }
     public static String leerTextoNoVacio(Scanner scanner, String mensaje) {

        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine();

            if (!texto.trim().isEmpty()) {
                return texto.trim();
            }

            System.out.println("Error: el texto no puede estar vacío.");
        }
    }
}
