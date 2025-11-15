package restaurantelos3cochinitos;

public class registroDeRestaurante {
    // Atributos
    private String codigo;
    private String alimento;
    private int cantidad;
    private double precio;
    
    // Constructor vacío
    public registroDeRestaurante() {
    }
    
    // Constructor con parámetros
    public registroDeRestaurante(String codigo, String alimento, int cantidad, double precio) {
        this.codigo = codigo;
        this.alimento = alimento;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    
    // Métodos get y set
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public String getAlimento() {
        return alimento;
    }
    
    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    // Método para calcular el total
    public double calcularTotal() {
        return cantidad * precio;
    }
    
    
    //cree mi propia vercion de toString()personalizada
    //%s → texto %d → número entero  %.2f → número decimal

    @Override
    public String toString() {
        return String.format("Codigo: %s | Alimento: %s | Cantidad: %d | Precio: Q%.2f | Total: Q%.2f", 
                codigo, alimento, cantidad, precio, calcularTotal());
    }
}