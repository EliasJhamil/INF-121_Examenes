public class LDobleCP {
    private
    NodoCatePobla p;
    public
    LDobleCP()
    {
        p=null;
    }
    public NodoCatePobla getP() {
        return p;
    }
    public void setP(NodoCatePobla p) {
        this.p = p;
    }
    public void mostrar()
    {  NodoCatePobla a=getP();
         while (a!=null)
          {
            a.mostrar();
            a=a.getSig();    
          }
    }

    public void adiprincipio(String a, String b)
     {  NodoCatePobla nue=new NodoCatePobla();
        nue.setIdcategoriapobla(a);
        nue.setNombre(b);
       if (getP()==null)
               setP(nue);
       else{
            nue.setSig(getP());
            getP().setAnt(nue);
            setP(nue);}
       
     }
    
}
