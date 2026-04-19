public class LSimpleICA {
    private
    NodoICA p;
    public
    LSimpleICA()
    {
        p=null;
    }
    public NodoICA getP() {
        return p;
    }
    public void setP(NodoICA p) {
        this.p = p;
    }
    //falta las clases de meter y mostrar
    public void adicionar(int a, int b, String c, String d, String e) {
        NodoICA nue = new NodoICA();
        nue.setValorinf(a);
        nue.setValorsup(b);
        nue.setColor(c);
        nue.setCalificacion(d);
        nue.setRiesgo(e);
        
        if (getP() == null) {
            setP(nue);
        } else {
            NodoICA r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
    public void mostrar() {
        NodoICA r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
}
