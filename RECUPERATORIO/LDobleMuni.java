public class LDobleMuni {
    private
    NodoMuni p;
    public
    LDobleMuni()
    {
        p=null;
    }
    public NodoMuni getP() {
        return p;
    }
    public void setP(NodoMuni p) {
        this.p = p;
    }
    public void mostrar()
    {  NodoMuni a=getP();
         while (a!=null)
          {
            a.mostrar();
            a=a.getSig();    
          }
    }

    public void adiprincipio(String a, String b, double c, double d, int f, String g, String h)
     {  NodoMuni nue=new NodoMuni();
        nue.setNombremuni(a);
        nue.setIdcategoria(b);
        nue.setPoblacion(c);
        nue.setResiduosolo(d);
        nue.setCoberturareco(f);
        nue.setDisposicionfi(g);
        nue.setAprove(h);
       if (getP()==null)
               setP(nue);
       else{
            nue.setSig(getP());
            getP().setAnt(nue);
            setP(nue);}
       
     }
    
}
