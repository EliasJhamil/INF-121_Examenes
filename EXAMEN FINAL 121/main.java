public class main {
    public static void main(String[] args) {
        LSimpleICA ls=new LSimpleICA();
        ls.adicionar(0, 50, "VERDE", "BUENO", "MUY BAJO");
        ls.adicionar(51, 100, "AMARRILLO", "REGULAR", "BAJO");
        ls.adicionar(101, 150, "ROJO","MALO" , "MODERADO");
        ls.adicionar(151, 300, "CAFE", "MUY MALO", "ALTO");
        ls.adicionar(301, 100000, "NEGRO", "EXTREMADAMENTE MALO", "MAY MALO");
        ls.mostrar();


        
        ArbolBNI A=new ArbolBNI();
        
        A.setRaiz(new NodoMediICA());
        A.crear(A.getRaiz());
        System.out.println("+++++++++++++IMPRESION DEL ARBOL++++++++++++++++++++++++++++++++++++++++++");
        A.inorden(A.getRaiz());
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++EJERRCICIO 2++++++++++++++++++++++++++++++++++++++++++");
        fecha(A.getRaiz(), 12,ls);
    }

    public static void fecha(NodoMediICA r, int x, LSimpleICA b)
    {
        if (r!=null) {
            fecha(r.getIzq(),x,b);
            if(r.getA().getValor()==x)
            {
                System.out.println("FECHA >>"+r.getA().getFecha());
                calificar(x,b);
            }
            fecha(r.getDer(),x,b);
            
        }
    }
    public static void calificar(int x, LSimpleICA b)
    {
        NodoICA r=b.getP();
        while (r!=null) {
            if (r.getValorinf()<=x && r.getValorsup()>=x) {
                System.out.println("CALIFICACION >>" +r.getCalificacion());
            }
            r=r.getSig();
        }
    }
}
