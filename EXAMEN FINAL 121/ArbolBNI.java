import java.net.Socket;

public class ArbolBNI {
    private
    NodoMediICA raiz;

    public
    ArbolBNI()
    {
        raiz=null;
    }

    public NodoMediICA getRaiz() {
        return raiz;
    }
    public void setRaiz(NodoMediICA raiz) {
        this.raiz = raiz;
    }
    
    // procesos recursivos

    public void crear(NodoMediICA r)
    {
        if (r!=null) {
            Valorica px=new Valorica();
            px.setFecha(Leer.dato());
            px.setValor(Leer.datoInt());
            r.setA(px);
            System.out.println(r.getA().getFecha());
            System.out.println("Nodo Izquierdo?? y/n");
            String resp=Leer.dato();
            if(resp.equals("Y")){
                NodoMediICA nue=new NodoMediICA();
                r.setIzq(nue);
                crear(r.getIzq());
            }
        }
        System.out.println(r.getA().getFecha());
        System.out.println("Nodo Derecho?? y/n");
            String resp=Leer.dato();
            if(resp.equals("Y")){
                NodoMediICA nue=new NodoMediICA();
                r.setDer(nue);
                crear(r.getDer());
            }
    }

    /*public void postorden(NodoMediICA r)
    {
        if (r!=null) {
            postorden(r.getIzq());
            postorden(r.getDer());
            r.mostrar();
        }
    }
    //preorde
    public void preorden(NodoMediICA r)
    {
        if (r!=null) {
            r.getA().mostrar();
            preorden(r.getIzq());
            preorden(r.getDer());
            
        }
    }*/
    //inorden
    public void inorden(NodoMediICA r)
    {
        if (r!=null) {
            inorden(r.getIzq());
            r.mostrar();
            inorden(r.getDer());
            
        }
    }
    //contarnodos
    public int contarnodos(NodoMediICA r)
    {
        if (r!=null) {
            return contarnodos(r.getIzq())+contarnodos(r.getDer())+1;
        }
        else
        {
            return 0;
        }
    }
    public void agrega(String a,int x)
    {
        if (getRaiz()==null) {
            setRaiz(new NodoMediICA());
            getRaiz().getA().setFecha(a);
            getRaiz().getA().setValor(x);
        }
        else
        {
            NodoMediICA r=getRaiz();
            while (r!=null) {
                if (x>r.getA().getValor()) {
                    if (r.getDer()!=null) {
                        r=r.getDer();
                    }
                    else{
                        r.setDer(new NodoMediICA());
                        r.getDer().getA().setFecha(a);
                        r.getDer().getA().setValor(x);
                        r=null;  //para que rompa el ciclo
                    }
                }
                else{
                    if (x<r.getA().getValor()) {
                        if (r.getIzq()!=null) {
                            r=r.getIzq();
                        }
                        else{
                            r.setIzq(new NodoMediICA());
                            r.getIzq().getA().setFecha(a);
                            r.getIzq().getA().setValor(x);

                            r=null;
                        }
                    }
                    else{
                        System.out.println("YA EXISTE valor");
                        r=null;
                    }
                }
            }
        }
    }

    public void crear(int n)
    {
        for(int i=1;i<=n;i++)
        {
            String fecha=Leer.dato();
            int valor=Leer.datoInt();
            agrega(fecha, valor);
        }
    }
    //mostrar
    //verificar si existe el nombre x
}
