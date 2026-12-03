package com.bo.upb.posnomas;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class posNomas {
    public static int maximocd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return maximocd(b, a % b);
    }

    public static int maximocd(int a, int b, int c) {
        return maximocd(maximocd(a, b), c);
    }

    public static int minimoComunMultiplo(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }

        return Math.abs(a * b) / maximocd(a, b);
    }

    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static int coeficienteBinomial(int a, int b){
        if (b==1 || b==a-1) return a;
        if (b==0 || b== a) return 1;
        int c= Math.abs(a-b);
        int divisor= factorial(c) * factorial(b);
        if (divisor == 0) return 0;
        return factorial(a) / divisor;
    }

    public static void recorrerMatrizRecursivo(int[][] m, int i, int j) {
        //Muestro el numero (sin salto de linea)
        System.out.print(m[i][j] + " ");
        //
        if (i != m.length - 1 || j != m[i].length - 1) {
            //Indico si llego al final de la fila
            if (j == m[i].length - 1) {
                //Paso a la siguiente fila
                i++;
                //Reinicio la j
                j = 0;
                //Salto de linea (solo formato)
                System.out.println("");
            } else {
                //Paso a la siguiente columna
                j++;
            }
            //Volvemos a llamar la función recursivamente
            recorrerMatrizRecursivo(m, i, j);
        }
    }

    public static int sumaDigitos(int numero){

        if(numero < 10){ //caso base
            return numero; //devuelvo el numero
        }else{
            return (numero % 10) + sumaDigitos(numero/10); //Cojo el digito y llamo a la funcion
        }
    }

    private static void swap(int[] values, int i, int j) {
        int aux = values[i];
        values[i] = values[j];
        values[j] = aux;
    }

    public static int[] sort(int[] values) {
        for (int limite = values.length - 2; limite >= 0  ; limite--) {
            for (int i = 0; i <= limite; i++) {
                //System.out.println("aaa");
                if (values[i] > values[i + 1])
                    swap(values, i, i + 1);
            }
        }
        return values;
    }

    public static final int MOD = 1_000_000_007;

    public static int gokuIterativo(int n, int m, String[][] parcela) {

        int[][] dp = new int[n][m];

        // Recorremos desde la última fila y columna
        for (int i = n - 1; i >= 0; i--) {

            for (int j = m - 1; j >= 0; j--) {

                // Si hay una flor, no podemos pasar
                if (parcela[i][j].equals("F")) {
                    dp[i][j] = 0;
                }

                // Si llegamos a la salida, existe un camino
                else if (i == n - 1 && j == m - 1) {
                    dp[i][j] = 1;
                }

                else {
                    int derecha = 0;
                    int abajo = 0;

                    // Consultamos la casilla de la derecha
                    if (j + 1 < m) {
                        derecha = dp[i][j + 1];
                    }

                    // Consultamos la casilla de abajo
                    if (i + 1 < n) {
                        abajo = dp[i + 1][j];
                    }

                    dp[i][j] = (derecha + abajo) % MOD;
                }
            }
        }

        return dp[0][0];
    }

//    public static int kaprekar(int numero) {
//        while (numero != 6174) {
//            int[] digitos = obtenerDigitos(numero);
//
//            ordenar(digitos);
//
//            int ascendente = 0;
//            int descendente = 0;
//
//            for (int i = 0; i < 4; i++) {
//                ascendente = ascendente * 10 + digitos[i];
//                descendente = descendente * 10 + digitos[3 - i];
//            }
//
//            numero = descendente - ascendente;
//
//            System.out.println(numero);
//        }
//
//        return numero;
//    }

    public static void obtenerDigitos(int numero, int[] digitos, int pos) {
        if (pos < 0) return;

        digitos[pos] = numero % 10;

        obtenerDigitos(numero / 10, digitos, pos - 1);
    }

    //int[] digitos = new int[4];
    //
    //obtenerDigitos(378, digitos, 3);

//    public static int invertirNum(int num, int pos){
//
//        //Si es menor que 10 devuelvo el numero (el ultimo numero)
//        if(num &lt; 10){
//            return num;
//        }else{
//            //Cojo el modulo del numero y lo multiplico por la potencia (4 * 100) por ejemplo
//            return (num % 10) * (int) Math.pow(10, pos) + (invertirNum(num/10, pos-1));
//        }
//
//    }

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

//        public static List<Integer> luckyNumbers(int n) {
//            // 1) Eliminate the even numbers: keep only the odds
//            int[] a = new int[(n + 1) / 2];
//            int size = 0;
//            for (int x = 1; x <= n; x += 2) a[size++] = x;
//
//            // 2) Sieve: the term at index i (0-based) sets the step k
//            for (int i = 1; i < size; i++) {
//                int k = a[i];
//                if (k > size) break;            // no more positions to remove
//
//                int j = 0;                       // write pointer (compaction)
//                for (int pos = 1; pos <= size; pos++) {
//                    if (pos % k != 0) a[j++] = a[pos - 1];
//                }
//                size = j;                        // new length after removing
//            }
//
//            // 3) Return the survivors
//            List<Integer> result = new ArrayList<>();
//            for (int i = 0; i < size; i++) result.add(a[i]);
//            return result;
//        }
//
//        public static void main(String[] args) {
//            Scanner sc = new Scanner(System.in);
//            int n = sc.nextInt();
//            System.out.println(luckyNumbers(n));
//        }


    public static void main(String[] args) {
        System.out.println(coeficienteBinomial(8,3));
        System.out.println(maximocd(42,18,6));
        int[] values = {9, 8, 7, 1, 4, 3, 2, 5, 6};
        System.out.println(Arrays.toString(sort(values)));

        //tarea
        Map<String, Integer> edades = new HashMap<>();
        edades.put("Ana", 20);            // guarda el par clave -> valor
        edades.get("Ana");                // devuelve 20
        edades.containsValue(20);
        edades.containsKey("Luis");       // false
        edades.getOrDefault("Luis", -1);  // -1 si no existe
    }
    //multiplication: 1 neutro, 0 absorbente

    //congruencia modular (mod)
    //MCD(a,m) = ax+my
    ///Inverso modular
    // solo para valores enteros
    //a mod m (a y m coprimos) entonces -> a*x ≡ 1 (mod m)
    // en el lado derecho siempre va a ser 1 mod algo
    //coprimos= mcd=1 de 2 numeros
    // cuando el valor es negativo entonces se suma m y luego su mod
    // ej: (-2+5) % 5 =3

    //exponenciacion modular: datos grandes -> desbordamiento
    //2^11 mod 6 (los numeros se pasan como datos)

    //fermat
    //a^(p-1) mod p = 1
    //a^(p-1)≡ 1 mod p
    // donde p= primo , a=entero no divisible por p
    // no importa la base , la cosa es que el exp sea p-1
    //descomponer el exponente en multiplos de p-1
    //a^(p-1)*k

    //RSA
    //dado 2 primos p y q
    //φ = totiente de euler
    //si p es primo entonces la cantidad de primos es p-1
    //M=mensaje , C=cifrado
    //mensaje  : HOLA MUNDO XYZ
    //cifrar   : 17 38 5 0 36 18 10 27 13 38 36 23 24 9
    //descifrar: HOLA MUNDO XYZ

}
