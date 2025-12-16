import java.util.Scanner;
import java.time.LocalDate;

public class MainSistema {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorInventario gestor = new GestorInventario();
        
        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTIÓN DE PRODUCTOS");
        System.out.println("========================================");
        
        boolean ejecutando = true;
        
        while (ejecutando) {
            mostrarMenu();
            System.out.print("\nOpción: ");
            
            try {
                int opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1:
                        registrarProducto(scanner, gestor);
                        break;
                    case 2:
                        gestor.listarProductos();
                        break;
                    case 3:
                        if (!gestor.hayProductos()) {
                            System.out.println("No hay productos registrados.");
                            break;
                        }
                        System.out.print("ID del producto: ");
                        int idBuscar = scanner.nextInt();
                        scanner.nextLine();
                        gestor.mostrarProducto(idBuscar);
                        break;
                    case 4:
                        if (!gestor.hayProductos()) {
                            System.out.println("No hay productos para actualizar.");
                            break;
                        }
                        actualizarProducto(scanner, gestor);
                        break;
                    case 5:
                        if (!gestor.hayProductos()) {
                            System.out.println("No hay productos para eliminar.");
                            break;
                        }
                        eliminarProducto(scanner, gestor);
                        break;
                    case 6:
                        gestor.listarElectronico();
                        break;
                    case 7:
                        gestor.listarAlimenticios();
                        break;
                    case 8:
                        if (!gestor.hayProductos()) {
                            System.out.println("No hay productos registrados.");
                            break;
                        }
                        System.out.print("Días límite para vencimiento: ");
                        int dias = scanner.nextInt();
                        scanner.nextLine();
                        gestor.mostrarProductosPorVencer(dias);
                        break;
                    case 9:
                        double valor = gestor.calcularValorTotalInventario();
                        System.out.printf("\n Valor total del inventario: $%.2f\n", valor);
                        break;
                    case 10:
                        System.out.println("\n¡Gracias por usar el sistema!");
                        ejecutando = false;
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
                
                if (ejecutando && opcion != 10) {
                    System.out.println("\nPresione Enter para continuar...");
                    scanner.nextLine();
                }
                
            } catch (Exception e) {
                System.out.println("Error: Entrada no válida.");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("        MENÚ PRINCIPAL");
        System.out.println("=".repeat(40));
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar todos los productos");
        System.out.println("3. Buscar producto por ID");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("6. Listar productos electrónicos");
        System.out.println("7. Listar productos alimenticios");
        System.out.println("8. Productos por vencer");
        System.out.println("9. Valor total inventario");
        System.out.println("10. Salir");
        System.out.println("=".repeat(40));
    }
    
    private static void registrarProducto(Scanner scanner, GestorInventario gestor) {
        System.out.println("\n REGISTRAR PRODUCTO");
        System.out.println("1. Producto Electrónico");
        System.out.println("2. Producto Alimenticio");
        System.out.print("Tipo: ");
        
        int tipo = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Cantidad en stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();
        
        if (tipo == 1) {
            System.out.print("Meses de garantía: ");
            int garantia = scanner.nextInt();
            
            System.out.print("Consumo en watts: ");
            double consumo = scanner.nextDouble();
            scanner.nextLine();
            
            gestor.registrarProductoElectronico(nombre, precio, stock, garantia, consumo);
            
        } else if (tipo == 2) {
            System.out.print("¿Requiere refrigeración? (S/N): ");
            String refrigeracionInput = scanner.nextLine();
            boolean refrigeracion = refrigeracionInput.equalsIgnoreCase("S");
            
            System.out.print("Días hasta vencimiento: ");
            int diasVencimiento = scanner.nextInt();
            scanner.nextLine();
            
            LocalDate vencimiento = LocalDate.now().plusDays(diasVencimiento);
            
            gestor.registrarProductoAlimenticio(nombre, precio, stock, vencimiento, refrigeracion);
            
        } else {
            System.out.println("Tipo no válido.");
        }
    }
    
    private static void actualizarProducto(Scanner scanner, GestorInventario gestor) {
        System.out.print("\n ID del producto a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("(Deje vacío para no cambiar)");
        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Nuevo precio (-1 para no cambiar): ");
        double precio = scanner.nextDouble();
        
        System.out.print("Nueva cantidad (-1 para no cambiar): ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();
        
        boolean actualizado = gestor.actualizarProducto(id, nombre, precio, cantidad);
        
        if (actualizado) {
            System.out.println(" Producto actualizado correctamente.");
        } else {
            System.out.println(" No se encontró el producto.");
        }
    }
    
    private static void eliminarProducto(Scanner scanner, GestorInventario gestor) {
        System.out.print("\n🗑️ ID del producto a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("¿Confirmar eliminación? (S/N): ");
        String confirmar = scanner.nextLine();
        
        if (confirmar.equalsIgnoreCase("S")) {
            boolean eliminado = gestor.eliminarProducto(id);
            if (eliminado) {
                System.out.println(" Producto eliminado.");
            } else {
                System.out.println(" No se encontró el producto.");
            }
        } else {
            System.out.println("Operación cancelada.");
        }
    }
}