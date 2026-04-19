public class NodoProvi{
    private
    String nombreprovi;
    LDobleMuni b;

    NodoProvi sig;

    public
    NodoProvi()
    {
        sig=null;
    }

    public LDobleMuni getB() {
        return b;
    }
    public String getNombreprovi() {
        return nombreprovi;
    }
    public NodoProvi getSig() {
        return sig;
    }
    public void setB(LDobleMuni b) {
        this.b = b;
    }
    public void setNombreprovi(String nombreprovi) {
        this.nombreprovi = nombreprovi;
    }
    public void setSig(NodoProvi sig) {
        this.sig = sig;
    }

    void mostrar()
    {
        System.out.println("NOMBRE PROVINCIA >>      "+nombreprovi);
        b.mostrar();
    }
}