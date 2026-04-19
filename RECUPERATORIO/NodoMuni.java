public class NodoMuni{
    private
    String nombremuni,idcategoria;
    double poblacion,residuosolo;
    int coberturareco;
    String disposicionfi,aprove;

    NodoMuni sig,ant;
    public
    NodoMuni()
    {
        sig=ant=null;
    }

    public NodoMuni getAnt() {
        return ant;
    }
    public String getAprove() {
        return aprove;
    }
    public int getCoberturareco() {
        return coberturareco;
    }
    public String getDisposicionfi() {
        return disposicionfi;
    }
    public String getIdcategoria() {
        return idcategoria;
    }
    public String getNombremuni() {
        return nombremuni;
    }
    public double getPoblacion() {
        return poblacion;
    }
    public double getResiduosolo() {
        return residuosolo;
    }
    public NodoMuni getSig() {
        return sig;
    }
    public void setAnt(NodoMuni ant) {
        this.ant = ant;
    }
    public void setAprove(String aprove) {
        this.aprove = aprove;
    }
    public void setCoberturareco(int coberturareco) {
        this.coberturareco = coberturareco;
    }
    public void setDisposicionfi(String disposicionfi) {
        this.disposicionfi = disposicionfi;
    }
    public void setIdcategoria(String idcategoria) {
        this.idcategoria = idcategoria;
    }
    public void setNombremuni(String nombremuni) {
        this.nombremuni = nombremuni;
    }
    public void setPoblacion(double poblacion) {
        this.poblacion = poblacion;
    }
    public void setResiduosolo(double residuosolo) {
        this.residuosolo = residuosolo;
    }
    public void setSig(NodoMuni sig) {
        this.sig = sig;
    }
    
    void mostrar()
    {
        System.out.println(nombremuni+" "+idcategoria+" "+poblacion+" "+residuosolo+" "+coberturareco+"% "+disposicionfi+" "+aprove);
    } 
    
}