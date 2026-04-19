public class Valorica {
    private
    String fecha;
    int valor;
    public
    Valorica()
    {
        
    }
    public String getFecha() {
        return fecha;
    }
    public int getValor() {
        return valor;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }
    void mostrar()
    {
        System.out.println("FECHA>> "+fecha+" VALOR>> "+valor);
    }
    
}
