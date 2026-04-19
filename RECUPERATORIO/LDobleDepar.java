public class LDobleDepar {
    private
    NodoDepa p;
    public
    LDobleDepar()
    {
        p=null;
    }
    public NodoDepa getP() {
        return p;
    }
    public void setP(NodoDepa p) {
        this.p = p;
    }
    public void mostrar()
    {  NodoDepa a=getP();
         while (a!=null)
          {
            a.mostrar();
            a=a.getSig();    
          }
    }

    public void adiprincipio(String a, LSimpleProvi b)
     {  NodoDepa nue=new NodoDepa();
        nue.setNombredepa(a);
        nue.setA(b);
       if (getP()==null)
               setP(nue);
       else{
            nue.setSig(getP());
            getP().setAnt(nue);
            setP(nue);}
       
     }
    
}
