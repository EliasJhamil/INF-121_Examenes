public class LSimpleDisFin {
    private
    NodoDispoFin p;
    public
    LSimpleDisFin()
    {
        p=null;
    }
    public NodoDispoFin getP() {
        return p;
    }
    public void setP(NodoDispoFin p) {
        this.p = p;
    }
    //falta las clases de meter y mostrar
    public void add(String a, String b) {
        NodoDispoFin nue = new NodoDispoFin();
        nue.setDisposicionfinal(a);
        nue.setNombre(b);
        
        if (getP() == null) {
            setP(nue);
        } else {
            NodoDispoFin r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void show() {
        NodoDispoFin r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
}
