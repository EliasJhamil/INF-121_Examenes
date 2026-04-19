public class NodoICA {
    private
    int valorinf,valorsup;
    String color,calificacion,riesgo;
     
    NodoICA sig;
    public

    NodoICA()
    {
        sig=null;
    }
    
    public String getCalificacion() {
        return calificacion;
    }
    public String getColor() {
        return color;
    }
    public String getRiesgo() {
        return riesgo;
    }
    public NodoICA getSig() {
        return sig;
    }
    public int getValorinf() {
        return valorinf;
    }
    public int getValorsup() {
        return valorsup;
    }
    public void setCalificacion(String calificacion) {
        this.calificacion = calificacion;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setRiesgo(String riesgo) {
        this.riesgo = riesgo;
    }
    public void setSig(NodoICA sig) {
        this.sig = sig;
    }
    public void setValorinf(int valorinf) {
        this.valorinf = valorinf;
    }
    public void setValorsup(int valorsup) {
        this.valorsup = valorsup;
    }
    
    void mostrar()
    {
        System.out.println("RANGO>>"+valorinf+"/"+valorsup+" COLOR>> "+color+" CALIFICACION>> "+ calificacion+" RIESGO >>"+riesgo);
    }
    
}
