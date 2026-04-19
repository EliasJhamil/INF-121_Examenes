public class main {
    public static void main(String[] args) {
        
        LDobleCP CP=new LDobleCP();
        CP.adiprincipio("ABC-456", "MAYOR");
        CP.adiprincipio("DFG2-098", "INTERMEDIO");
        CP.adiprincipio("HJU-234", "MENOR");
        
        LSimpleDisFin DF=new LSimpleDisFin();
        DF.add("DFG-123", "RELLENO SANITARIO");
        DF.add("AEOU-345", "BOTADERO A CIELO ABIERTO");

        LDobleMuni A=new LDobleMuni();
        LDobleMuni B=new LDobleMuni();
        LDobleMuni C=new LDobleMuni();
        LDobleMuni D= new LDobleMuni();
        LDobleMuni E=new LDobleMuni();
        LDobleMuni F=new LDobleMuni();


        A.adiprincipio("LA PAZ", "ABC123", 833.104, 0.58, 89, "RELLANO SANITARIO", "SI");
        A.adiprincipio("EL ALTO", "ABC124", 956.912, 0.38, 85, "RELLANO SANITARIO", "SI");
        A.adiprincipio("ACHOCALLA", "ABC125", 11.804, 0.32, 0, "SANITARIO ABIERTO", "NO");
        A.adiprincipio("MACAPACA", "ABC126", 4.164, 0.37, 0, "SANITARIO ABIERTO", "NO");
        B.adiprincipio("ACHACACHI", "ABC127", 9.784, 0.39, 89, "SANITARIO ABIERTO", "NO");
        B.adiprincipio("ANCORAIMES", "ABC128", 4.961, 0.37, 6, "SANITARIO ABIERTO", "NO");
        

        C.adiprincipio("SIPE SIPE", "ABC129", 4.798, 0.32, 90, "SANITARIO ABIERTO", "NO");
        D.adiprincipio("ARBIETO", "ABC1211", 3.241, 0.44, 0, "SANITARIO ABIERTO", "NO");
        D.adiprincipio("TARARA", "ABC1222", 3.444, 0.36, 54, "SANITARIO ABIERTO", "NO");
        E.adiprincipio("CLIZA", "ABC1233", 9.583, 0.45, 32, "SANITARIO ABIERTO", "NO");
        E.adiprincipio("TOLATA", "ABC1244", 3.186, 0.47, 51, "SANITARIO ABIERTO", "NO");
        F.adiprincipio("SAN BENITO", "ABC1244", 2.210, 0.33, 51, "SANITARIO ABIERTO", "NO");

        LSimpleProvi lp1=new LSimpleProvi();
        lp1.adicionar("MURILLO", A);

        LSimpleProvi lp2=new LSimpleProvi();
        lp2.adicionar("OMASUYOS", B);

        LSimpleProvi lp3=new LSimpleProvi();
        lp3.adicionar("QUILLACOLLO", C);

        LSimpleProvi lp4=new LSimpleProvi();
        lp4.adicionar("ESTEBAN ARCE", D);

        LSimpleProvi lp5=new LSimpleProvi();
        lp5.adicionar("GERMAN JORDAN", E);

        LSimpleProvi lp6=new LSimpleProvi();
        lp6.adicionar("PUNATA", F);


        LDobleDepar AA=new LDobleDepar();
        AA.adiprincipio("LA PAZ", lp1);
        AA.adiprincipio("LA PAZ", lp2);
        

        

        AA.adiprincipio("COCHABAMBA", lp3);
        AA.adiprincipio("COCHABAMBA", lp4);
        AA.adiprincipio("COCHABAMBA", lp5);
        AA.adiprincipio("COCHABAMBA", lp6);

        
        System.out.println("***********LISTA DOBLE CATERGORIA POBLACIONAL++++++++++++++++");
        System.out.println();
        CP.mostrar();
        System.out.println();
        System.out.println();
        System.out.println("***********LISTA SIMPLE DISPOSICION FINAL++++++++++++++++");
        System.out.println();
        DF.show();
        System.out.println();
        System.out.println();
        System.out.println("***********DEPARTAMENTOS PROVINCIAS Y MUNICIPIOS++++++++++++++++");
        System.out.println();
        System.out.println("++++++++++LA PAZ+++++++++++");
        System.out.println();
        AA.mostrar();
        System.out.println("+++++++++COCHABAMBA++++++++++");
        System.out.println();
        System.out.println();
        AA.mostrar();

        System.out.println();
        System.out.println();
        System.out.println("CALCULAR EL RESIDUO TOTAL");
        System.out.println();
        calcularresidu(AA, "LA PAZ");
        System.out.println();
        System.out.println("CALCULAR POBLACION");
        System.out.println();
        calcularprovi(AA);
    }
//CALCULAREL TOTAL DE RESIDUOS DE CADA PROVINCIA DEL DEPARTAMENTO X
    public static void calcularresidu(LDobleDepar a, String x)
    {
        double total=0;
        NodoDepa nd=a.getP();
        while (nd!=null) {
            if (nd.getNombredepa().equals(x)) {
                NodoProvi npro=nd.getA().getP();
                while (npro!=null) {
                    NodoMuni nmuni=npro.getB().getP();
                    while (nmuni!=null) {
                        total=total+nmuni.getResiduosolo();
                        
                    nmuni=nmuni.getSig();
                    }
                    
                System.out.println("PROVINCIA "+npro.getNombreprovi() +" GERERO >> "+ total +" DE RESIDUO");
                
                npro=npro.getSig();
                total=0;
                }
            total=0;
            }
        nd=nd.getSig();
        }

    }

    public static void calcularprovi(LDobleDepar a){
        NodoDepa nd=a.getP();
        while (nd!=null) {
            System.out.println("DEPARTAMENTO >>>   "+nd.getNombredepa());
            System.out.println();
            NodoProvi npro=nd.getA().getP();
            while (npro!=null) {
                System.out.println("PROVINCIA >>  "+ npro.getNombreprovi()+ " TOTAL DE POBLACION >>  "+totalplobla(npro.getB()));
            npro=npro.getSig();    
            }
        nd=nd.getSig();
        }
    }

    public static double totalplobla(LDobleMuni a){
        double poblacion=0;
        NodoMuni nmuni=a.getP();
        while (nmuni!=null) {
            poblacion=poblacion+nmuni.getPoblacion();
        nmuni=nmuni.getSig();    
        }
        return poblacion;
        

    }
    
    
}
