import java.util.ArrayList;
import java.time.LocalDate;

public class GestorInventario {
    private ArrayList<Producto> productos;
    private int contadorId;
    
    public GestorInventario() {
        productos = new ArrayList<>();
        contadorId = 1;
    }
    
    // 1. Registrar productos
    public void registrarProductoElectronico(String nombre, double precio, int stock, 
                                           int garantia, double consumo) {
        ProductoElectronico producto = new ProductoElectronico(
            contadorId++, nombre, precio, stock, garantia, consumo);
        productos.add(producto);
        System.out.println(" Electrónico registrado: " + producto.getNombre());
    }
    
    public void registrarProductoAlimenticio(String nombre, double precio, int stock,
                                           LocalDate vencimiento, boolean refrigeracion) {
        ProductoAlimenticio producto = new ProductoAlimenticio(
            contadorId++, nombre, precio, stock, vencimiento, refrigeracion);
        productos.add(producto);
        System.out.println(" Alimenticio registrado: " + producto.getNombre());
    }
    
    // 2. Listar todos los productos
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("📭 No hay productos registrados.");
            return;
        }
        
        System.out.println("\n LISTADO DE PRODUCTOS (" + productos.size() + ")");
        System.out.println("=".repeat(80));
        for (Producto producto : productos) {
            System.out.println(producto);
        }
        System.out.println("=".repeat(80));
    }
    
    // 3. Buscar producto por ID
    public Producto buscarPorId(int id) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null;
    }
    
    public void mostrarProducto(int id) {
        Producto producto = buscarPorId(id);
        if (producto != null) {
            System.out.println("\n🔍 PRODUCTO ENCONTRADO:");
            System.out.println(producto);
        } else {
            System.out.println(" Producto con ID " + id + " no encontrado.");
        }
    }
    
    // 4. Actualizar producto
    public boolean actualizarProducto(int id, String nombre, double precio, int stock) {
        Producto producto = buscarPorId(id);
        if (producto != null) {
            if (nombre != null && !nombre.trim().isEmpty()) {
                producto.setNombre(nombre);
            }
            if (precio >= 0) {
                producto.setPrecio(precio);
            }
            if (stock >= 0) {
                producto.setCantidadEnStock(stock);
            }
            return true;
        }
        return false;
    }
    
    // 5. Eliminar producto
    public boolean eliminarProducto(int id) {
        Producto producto = buscarPorId(id);
        if (producto != null) {
            productos.remove(producto);
            return true;
        }
        return false;
    }
    
    // Métodos adicionales
    public void listarElectronico() {
        System.out.println("\n PRODUCTOS ELECTRÓNICOS");
        int contador = 0;
        for (Producto producto : productos) {
            if (producto instanceof ProductoElectronico) {
                System.out.println(producto);
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No hay productos electrónicos registrados.");
        }
    }
    
    public void listarAlimenticios() {
        System.out.println("\n PRODUCTOS ALIMENTICIOS");
        int contador = 0;
        for (Producto producto : productos) {
            if (producto instanceof ProductoAlimenticio) {
                System.out.println(producto);
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No hay productos alimenticios registrados.");
        }
    }
    
    public void mostrarProductosPorVencer(int diasLimite) {
        System.out.println("\n PRODUCTOS POR VENCER (en " + diasLimite + " días o menos)");
        boolean encontrados = false;
        
        for (Producto producto : productos) {
            if (producto instanceof ProductoAlimenticio) {
                ProductoAlimenticio alimenticio = (ProductoAlimenticio) producto;
                int dias = alimenticio.diasParaVencimiento();
                if (dias <= diasLimite && dias >= 0) {
                    System.out.println(alimenticio + " | Días restantes: " + dias);
                    encontrados = true;
                }
            }
        }
        
        if (!encontrados) {
            System.out.println("No hay productos por vencer en ese período.");
        }
    }
    
    public double calcularValorTotalInventario() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.getPrecio() * producto.getCantidadEnStock();
        }
        return total;
    }
    
    public int getCantidadProductos() {
        return productos.size();
    }
    
    public boolean hayProductos() {
        return !productos.isEmpty();
    }
}