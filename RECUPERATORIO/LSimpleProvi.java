public class LSimpleProvi {
    private
    NodoProvi p;
    public
    LSimpleProvi()
    {
        p=null;
    }
    public NodoProvi getP() {
        return p;
    }
    public void setP(NodoProvi p) {
        this.p = p;
    }
    //falta las clases de meter y mostrar

    public void mostrar() {
        NodoProvi r = getP();
        while (r != null) {
            r.mostrar();
            r = r.getSig();
        }
    }
    
    public void adicionar(String a, LDobleMuni b) {
        NodoProvi nue = new NodoProvi();
        nue.setNombreprovi(a);
        nue.setB(b);
        if (getP() == null) {
            setP(nue);
        } else {
            NodoProvi r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nue);
        }
    }
}  
