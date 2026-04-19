public class NodoMediICA {
    private
    Valorica a;
    NodoMediICA izq,der;
    public

    NodoMediICA()
    {
        izq=der=null;
    }
    public Valorica getA() {
        return a;
    }
    public NodoMediICA getDer() {
        return der;
    }
    public void setA(Valorica a) {
        this.a = a;
    }
    public void setDer(NodoMediICA der) {
        this.der = der;
    }public void setIzq(NodoMediICA izq) {
        this.izq = izq;
    }
    public NodoMediICA getIzq() {
        return izq;
    }
    
    void mostrar()
    {
        a.mostrar();
    }
    
}
