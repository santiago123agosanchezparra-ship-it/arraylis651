public class ProductoElectronico extends Producto {
    private int mesesGarantia;
    private double consumoEnergia; // en watts
    
    public ProductoElectronico(int id, String nombre, double precio, 
                              int cantidadEnStock, int mesesGarantia, double consumoEnergia) {
        super(id, nombre, precio, cantidadEnStock);
        this.mesesGarantia = mesesGarantia;
        this.consumoEnergia = consumoEnergia;
    }
    
    public int getMesesGarantia() {
        return mesesGarantia;
    }
    
    public void setMesesGarantia(int mesesGarantia) {
        if (mesesGarantia >= 0) {
            this.mesesGarantia = mesesGarantia;
        }
    }
    
    public double getConsumoEnergia() {
        return consumoEnergia;
    }
    
    public void setConsumoEnergia(double consumoEnergia) {
        if (consumoEnergia >= 0) {
            this.consumoEnergia = consumoEnergia;
        }
    }
    
    public double calcularCostoMensual(double costoPorKwh) {
        // Suponiendo 30 días, 8 horas diarias de uso
        return (consumoEnergia * 8 * 30 / 1000) * costoPorKwh;
    }
    
    @Override
    public String toString() {
        return String.format("%s | Tipo: Electrónico | Garantía: %d meses | Consumo: %.1fW",
                super.toString(), mesesGarantia, consumoEnergia);
    }
}