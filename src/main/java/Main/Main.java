package Main;

import java.util.ArrayList;
import java.util.Scanner;
import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BicicletaRepository bicicletaRepository = new BicicletaRepository();
        int opcion;

        do {
            System.out.println("\nMENÚ INVENTARIO DE BICICLETAS: \n");
            System.out.println("1. Insertar nueva bicicleta");
            System.out.println("2. Listar todas las bicicletas");
            System.out.println("3. Vender bicicleta");
            System.out.println("4. Agregar stock a bicicleta");
            System.out.println("5. Buscar bicicleta por ID");
            System.out.println("6. Actualizar bicicleta");
            System.out.println("7. Eliminar bicicleta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre de la bicicleta: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese precio: ");
                    Long precio = scanner.nextLong();
                    System.out.print("Ingrese cantidad inicial: ");
                    Long cantidad = scanner.nextLong();

                    Bicicleta nuevaBici = new Bicicleta(nombre, precio, cantidad);
                    bicicletaRepository.insertarBicicleta(nuevaBici);
                    break;

                case 2:
                    System.out.println("\n\n LISTA DE TODAS LAS BICICLETAS: \n");
                    ArrayList<Bicicleta> bicicletas = bicicletaRepository.listarBicicletas();
                    for (Bicicleta b : bicicletas) {
                        System.out.println("ID: " + b.getId() + " | Nombre: " + b.getNombre() +
                                           " | Precio: " + b.getPrecio() + " | Cantidad: " + b.getCantidad());
                    }
                    break;

                case 3:
                    System.out.println("\n\n BICICLETAS DISPONIBLES PARA VENDER: \n");
                    ArrayList<Bicicleta> disponibles = bicicletaRepository.listarBicicletasDisponibles();
                    for (Bicicleta b : disponibles) {
                        System.out.println("ID: " + b.getId() + " | " + b.getNombre() + 
                                           " | Precio: " + b.getPrecio() + 
                                           " | Cantidad: " + b.getCantidad());
                    }
                    System.out.print("Ingrese el ID de la bicicleta a vender: ");
                    Long idVender = scanner.nextLong();
                    bicicletaRepository.venderBicicleta(idVender);
                    break;

                case 4:
                System.out.println("\nLISTA DE TODAS LAS BICICLETAS: \n");
                    ArrayList<Bicicleta> bicicletasLista = bicicletaRepository.listarBicicletas();
                    for (Bicicleta b : bicicletasLista) {
                        System.out.println("ID: " + b.getId() + " | Nombre: " + b.getNombre() +
                                           " | Precio: " + b.getPrecio() + " | Cantidad: " + b.getCantidad());
                    }
                    System.out.print("Ingrese el ID de la bicicleta a la que desea agregar stock: ");
                    Long idAgregar = scanner.nextLong();
                    System.out.print("Ingrese la cantidad a agregar: ");
                    Long cantidadAgregar = scanner.nextLong();
                    bicicletaRepository.agregarStock(idAgregar, cantidadAgregar);
                    break;

                case 5:
                    System.out.print("Ingrese el ID de la bicicleta a buscar: ");
                    Long idBuscar = scanner.nextLong();
                    Bicicleta biciBuscada = bicicletaRepository.obtenerBicicletaPorId(idBuscar);
                    if (biciBuscada != null) {
                        System.out.println("ID: " + biciBuscada.getId() + " | Nombre: " + biciBuscada.getNombre() +
                                           " | Precio: " + biciBuscada.getPrecio());
                    } else {
                        System.out.println("No se encontró una bicicleta con ese ID.");
                    }
                    break;

                case 6:
                    System.out.print("Ingrese el ID de la bicicleta a actualizar: ");
                    Long idActualizar = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();
                    System.out.print("Nuevo precio: ");
                    Long nuevoPrecio = scanner.nextLong();
                    System.out.print("Nueva cantidad: ");
                    Long nuevaCantidad = scanner.nextLong();
                    bicicletaRepository.actualizarBicicleta(idActualizar, nuevoNombre, nuevoPrecio, nuevaCantidad);
                    break;

                case 7:
                    System.out.print("Ingrese el ID de la bicicleta a eliminar: ");
                    Long idEliminar = scanner.nextLong();
                    bicicletaRepository.eliminarBicicleta(idEliminar);
                    break;

                case 0:
                    System.out.println("Chao con adiós");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
