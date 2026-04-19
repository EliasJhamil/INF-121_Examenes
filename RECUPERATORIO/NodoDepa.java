public class NodoDepa {
    private
    String nombredepa;
    LSimpleProvi a;

    NodoDepa sig;
    NodoDepa ant;

    public
    NodoDepa()
    {
        sig=ant=null;
    }

    public LSimpleProvi getA() {
        return a;
    }
    public NodoDepa getAnt() {
        return ant;
    }
    public String getNombredepa() {
        return nombredepa;
    }
    public NodoDepa getSig() {
        return sig;
    }
    public void setA(LSimpleProvi a) {
        this.a = a;
    }
    public void setAnt(NodoDepa ant) {
        this.ant = ant;
    }
    public void setNombredepa(String nombredepa) {
        this.nombredepa = nombredepa;
    }
    public void setSig(NodoDepa sig) {
        this.sig = sig;
    }
    
    void mostrar()
    {
        System.out.println("Nombre DEPARTAMENTO >>   " +nombredepa);
        a.mostrar();
    }
    
}
