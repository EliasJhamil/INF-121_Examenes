public class NodoDispoFin {
    private
    String disposicionfinal;
    String nombre;

    NodoDispoFin sig;
    public

    NodoDispoFin()
    {
        sig=null;
    }
    public String getDisposicionfinal() {
        return disposicionfinal;
    }
    public String getNombre() {
        return nombre;
    }
    public NodoDispoFin getSig() {
        return sig;
    }
    public void setDisposicionfinal(String disposicionfinal) {
        this.disposicionfinal = disposicionfinal;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setSig(NodoDispoFin sig) {
        this.sig = sig;
    }

    void mostrar()
    {
        System.out.println("ID DIS.FINAL>> "+ disposicionfinal+"      >>   "+nombre);
    }
}
