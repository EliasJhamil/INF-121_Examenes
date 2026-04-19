public class NodoCatePobla {
    private
    String idcategoriapobla;
    String  nombre;

    NodoCatePobla sig;
    NodoCatePobla ant;
    public
    NodoCatePobla()
    {
        sig=ant=null;
    }

    public NodoCatePobla getAnt() {
        return ant;
    }
    public String getIdcategoriapobla() {
        return idcategoriapobla;
    }
    public String getNombre() {
        return nombre;
    }
    public NodoCatePobla getSig() {
        return sig;
    }
    public void setAnt(NodoCatePobla ant) {
        this.ant = ant;
    }
    public void setIdcategoriapobla(String idcategoriapobla) {
        this.idcategoriapobla = idcategoriapobla;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSig(NodoCatePobla sig) {
        this.sig = sig;
    }
    void mostrar()
    {
        System.out.println("id CATEGORIA>>  "+idcategoriapobla+"      >> "+nombre);
    }
}