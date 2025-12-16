public abstract class Producto {
    protected int id;
    protected String nombre;
    protected double precio;
    protected int cantidadEnStock;
    
    public Producto(int id, String nombre, double precio, int cantidadEnStock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadEnStock = cantidadEnStock;
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public int getCantidadEnStock() {
        return cantidadEnStock;
    }
    
    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        }
    }
    
    public void setCantidadEnStock(int cantidadEnStock) {
        if (cantidadEnStock >= 0) {
            this.cantidadEnStock = cantidadEnStock;
        }
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nombre: %-15s | Precio: $%.2f | Stock: %d",
                id, nombre, precio, cantidadEnStock);
    }
}