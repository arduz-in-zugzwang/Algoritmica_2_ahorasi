package com.bo.upb.algoritmica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Parcial1 {
    public static List<Integer> cribaNueva(int n) {
//        boolean[] a= new boolean[n];
        int[] a = new int[(n + 1) / 2];
        int tamanio = 0;
        for (int i = 1; i <= n; i += 2){
            a[tamanio++] = i;
        }

        for (int i = 1; i < tamanio; i++) {
            int k = a[i];
            if (k > tamanio)
                break;

            int j = 0;
            for (int pos = 1; pos <= tamanio; pos++) {
                if (pos % k != 0)
                    a[j++] = a[pos - 1];
            }
            tamanio = j;
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < tamanio; i++) {
            result.add(a[i]);
        }
        return result;
    }

    public static List<Integer> cribaOtraVez(int n){
        boolean[] criba = new boolean[n+1];
        Arrays.fill(criba, true);
        for (int i = 1; i <= n ; i++) {
            if (i % 2 ==0) {
                criba[i]=false;
            }
        }
        int vivos= (n+1)/2;
        int i = 2;
        while (i <= vivos) {
            int k = 0;
            int cont = 0;
            for (int v = 1; v <= n; v++) {
                if (criba[v]) {
                    cont++;
                    if (cont == i) {
                        k = v;
                        break;
                    }
                }
            }
            int pos = 0;
            for (int v = 1; v <= n; v++) {
                if (criba[v]) {
                    pos++;
                    if (pos % k == 0) {
                        criba[v] = false;
                        vivos--;
                    }
                }
            }
            i++;
        }

        List<Integer> primos= new LinkedList<>();

        for (int p = 1; p <= n ; p++) {
            if (criba[p])
                primos.add(p);
        }

        return primos;
    }

    public static int ordenarDesc(int nro) {
        String numeroStr = String.valueOf(nro);
        char[] digitos = numeroStr.toCharArray();
        Arrays.sort(digitos);

        String result = "";
        for (int i = digitos.length - 1; i >= 0; i--) {
            result = result + digitos[i];
        }

        return Integer.parseInt(result);
    }

    public static int invertir(int nro) {
        int result = 0;
        while (nro > 0) {
            int r = nro % 10;
            result = result * 10 + r;
            nro /= 10;
        }
        return result;
    }

    public static int cantDig(int numero) {
        if (numero == 0) return 0;
        return cantDig(numero / 10)+1;
    }

    public static int[] cantDigArr(int numero) {
        int cantidad= cantDig(numero);
        return new int[cantidad];
    }

    public static int ordenarAsc(int nro){
        int ahorasi= ordenarDesc(nro);
        return invertir(ahorasi);
    }

    public static int kaprekar(int nro) {
        int cantidad= cantDig(nro);
        List<Integer> secuencia = new ArrayList<>();
        secuencia.add(nro);

        int resultado = nro;

        while (true) {

            int mayor = ordenarDesc(resultado);
            if (cantDig(mayor) != cantidad){
                mayor*= (int) Math.pow(10, cantidad - cantDig(mayor));
            }
            int menor = ordenarAsc(resultado);

            resultado = mayor - menor;

            if (secuencia.contains(resultado)) {
                return resultado;
            }

            secuencia.add(resultado);
        }
    }

//    public static int kaprekar(int nro){
//        int repetir = 0;
//        if (cantDig(nro) == 2) {
//            repetir= 9;
//        } else if (cantDig(nro) == 3) {
//            repetir=495;
//        } else if (cantDig(nro) == 4) {
//            repetir = 6174;
//        } else if (cantDig(nro) == 5) {
//            repetir = 82962;
//        }
//        while (nro != repetir) {
//            int num1 = ordenarDesc(nro);
//            int num2 = ordenarAsc(nro);
//            nro = num1 - num2;
//        }
//        return nro;
//    }

    public static int nutricionTortuga(int[][] m, int posx, int posy, int[][] caminos){
        if (posx >= m.length || posy >= m[0].length) return 0;
        if (posx == m.length - 1 && posy == m[0].length - 1) return m[posx][posy];

        int cantidadTotal=0;

        if(caminos[posx][posy] != 0) return caminos[posx][posy];

        //for (int i=startIndex; i<m.length ; i++){
        int derecha = nutricionTortuga(m, posx, posy + 1, caminos);
        int abajo = nutricionTortuga(m, posx + 1, posy, caminos);
        cantidadTotal= m[posx][posy]+Math.max(derecha, abajo );
        //}

        caminos[posx][posy]= cantidadTotal;

        return caminos[posx][posy];
    }

    public static int nutricionTortugaAux(int[][] m) {
        int[][] caminos = new int[m.length + 1][m[0].length + 1];
        return nutricionTortuga(m, 0, 0, caminos);
    }

    public static int game(int puntajeTotalA, int puntajeTotalB, int startA, int startB, int[] puntajes){

        int acumuladoA=0;
        int acumuladoB=0;

        if (puntajeTotalA == 0) return 1;
        if (puntajeTotalB == 0) return 1;

        if (puntajeTotalA < 0) return 0;
        if (puntajeTotalB < 0) return 0;
        //para el a
        for (int i= startA; i< puntajes.length; i++){
            acumuladoA+= game(puntajeTotalA- puntajes[i], puntajeTotalB, i, startB, puntajes );
        }

        //para el b
        for (int i= startB; i< puntajes.length; i++){
            acumuladoB+= game(puntajeTotalA, puntajeTotalB- puntajes[i], startA, i, puntajes );
        }

        int mejor= Math.max(acumuladoA, acumuladoB);
        return mejor;
    }

    public static int gameMasc(int puntajeTotalA, int puntajeTotalB){
        int[] puntajes = {10, 20, 30, 150};
        return game(puntajeTotalA, puntajeTotalB, 0, 0, puntajes);
    }

    public static String parentesisMasc(String caracteres){
        char[] letrasbase= {'a','b','c'};

        char[][] multiplicaciones = {
                {'b', 'b', 'a'},
                {'c', 'b', 'a'},
                {'a', 'c', 'c'}
        };

        return parentesis(caracteres,0,multiplicaciones.length, letrasbase,multiplicaciones);
    }

    public static String parentesis(String caracteres, int pi, int pf,char[] letrasbase,char[][] multiplicaciones){

        char[] arrayAux= caracteres.toCharArray(); //para las posiciones
        if (pi == pf) return Character.toString(arrayAux[pi]);
        if (pi+1 == pf) return Character.toString(multiplicaciones[pi][pf]);

        String result;
        String operaciones ="";

        for (int i=pi; i<pf ; i++){
            parentesis(caracteres, pi, i,letrasbase,multiplicaciones);
            parentesis(caracteres, i+1, pf,letrasbase,multiplicaciones);
            operaciones += multiplicaciones[i][pf]; //necesito acumular ese valor pq ya lo "multiplique"

        }

        if (operaciones == "a"){
            result = "SI";
        } else {
            result= "NO";
        }

        return result;
    }

    public static int contarFactores(int n, int divisor) {
        if (n == 1) return 0;

        if (n % divisor == 0) {
            return 1 + contarFactores(n / divisor, divisor);
        }

        return contarFactores(n, divisor + 1);
    }

    public static List<Integer> prepararInventario(int n){

        boolean[] criba= new boolean[n+1];
        Arrays.fill(criba, true);

        for (int i = 1; i <= n; i++) {
            if (contarFactores(i,2) != 2)
                criba[i] = false;
        }

        List<Integer> primos= new LinkedList<>();
        for(int i=1; i<= n; i++){
            if(criba[i])
                primos.add(i);
        }

        return primos;
    }

    public static int consultar(int l, int r, List<Integer> inventario) {
        int contador = 0;

        for (int numero : inventario) {
            if (numero >= l && numero <= r)
                contador++;
        }

        return contador;
    }

    public static int contarDigitos(int n) {
        long num = Math.abs((long) n);
        int contador = 0;

        if (num == 0) return 1;

        while (num > 0) {
            num /= 10;
            contador++;
        }

        return contador;
    }

    // Derecha a izquierda
    public static int digito(int nro, int pos) {
        if (pos < 0) return -1;

        long num = Math.abs((long) nro);

        for (int i = 0; i < pos; i++) {
            num /= 10;
        }

        if (num == 0) return -1;

        return (int) (num % 10);
    }

    public static int logica(int n) {
        int result = 0;
        int cantidad = contarDigitos(n);

        for (int i = 0; i < cantidad; i++) {
            int dig = digito(n, i);
            result += (int) Math.pow(dig, cantidad);
        }

        return result;
    }

    public static List<Integer> especiales(int nroCasos) {
        List<Integer> ahorasi = new ArrayList<>();

        int i = 0;
        int contador = 0;

        while (contador < nroCasos) {
            if (logica(i) == i) {
                ahorasi.add(i);
                contador++;
            }
            i++;
        }

        return ahorasi;
    }

    public static void main(String[] args) {
//        System.out.println(ordenarAsc(9));
//        System.out.println(ordenarDesc(90));
//
//        System.out.println(cantDig(378));

//        System.out.println(kaprekar(98));
//        System.out.println(kaprekar(297));
//        System.out.println(kaprekar(12345));
//        System.out.println("----------------");
//        System.out.println(cribaNueva(40));
//        System.out.println(cribaNueva(50));
//        System.out.println("----------------");
//        System.out.println(cribaOtraVez(21));
//        System.out.println(cribaOtraVez(40));
//        System.out.println(cribaOtraVez(50));

        int[][] m = {
                {0, 0, 1},
                {0, 3, 0},
                {5, 0, 0}
        };

        int resultado = nutricionTortugaAux(m);

//        System.out.println( resultado);
//        System.out.println(gameMasc(20,30));
        System.out.println(prepararInventario(12));
//        System.out.println(contarLlamadasMCM(40,4));
        System.out.println(especiales(20));

        System.out.println(logica(20));
        System.out.println(digito(90,1));
//        System.out.println(digito(153, 0));
//        System.out.println(digito(153, 1));
//        System.out.println(digito(153, 2));
    }
}
