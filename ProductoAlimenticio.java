import java.time.LocalDate;

public class ProductoAlimenticio extends Producto {
    private LocalDate fechaVencimiento;
    private boolean refrigeracion;
    
    public ProductoAlimenticio(int id, String nombre, double precio, 
                              int cantidadEnStock, LocalDate fechaVencimiento, boolean refrigeracion) {
        super(id, nombre, precio, cantidadEnStock);
        this.fechaVencimiento = fechaVencimiento;
        this.refrigeracion = refrigeracion;
    }
    
    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }
    
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    
    public boolean isRefrigeracion() {
        return refrigeracion;
    }
    
    public void setRefrigeracion(boolean refrigeracion) {
        this.refrigeracion = refrigeracion;
    }
    
    public boolean estaVencido() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }
    
    public int diasParaVencimiento() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimiento);
    }
    
    @Override
    public String toString() {
        String estado = estaVencido() ? " (VENCIDO)" : "";
        String refrigerar = refrigeracion ? "Refrigerado" : "No refrigerado";
        return String.format("%s | Tipo: Alimenticio %s | Vence: %s%s",
                super.toString(), refrigerar, fechaVencimiento, estado);
    }
}