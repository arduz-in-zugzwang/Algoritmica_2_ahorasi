package com.bo.upb.algoritmica.theorynumber;

public class ExRapida {

    //version iterativa hecha en clase
    public static long exRapidaIterartiva(long b, int e){ //long para soportar valores grandes
        int extra=1; //no funciona con 0 pq cero es un valor absorbente
        while (e > 1){
//            System.out.println("exRapidaIterartiva "+ e);
            if (e %2==1) //si el exponente es impar
                extra *= b; //acumulado
            b= b*b; //base intacta se multiplica por si misma (b^2)
            e = e/2;
        }
        return b*extra;
    }

    //version recursiva (lo hice yo sola sin IA :))
    public static long exRapidaRec(long b, int e, int extra){
        if (e==1) return b*extra;
        long divide;
        if (e %2 == 1) {
            divide= exRapidaRec(b*b,e/2,(int) b);
        } else {
            divide= exRapidaRec(b*b,e/2,extra);
        }

        return divide*extra;
    }

    public static long exRapida(long b, int e){
        return exRapidaRec(b,e,1);
    }
    //ahora lo mismo pero con mod (Exponenciacion Modular (Binaria))

    public static void main(String[] args) {
        System.out.println(exRapidaIterartiva(2,14));
        System.out.println(exRapida(2,14));
    }
}
