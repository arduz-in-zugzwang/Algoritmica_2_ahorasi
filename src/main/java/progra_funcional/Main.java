package progra_funcional;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import static java.util.stream.Collectors.*;

public class Main {

    // OPERACIONES ARITMETICAS ARRAYS
    public static void mathArray() { // REDUCE
        System.out.println("mathArray ---------------------------");
        int[] numbers = {2, 4, 6, 8, 1};
        int[] numbers1 = {5, 12, 3, 20, 8, 15, 2};
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(numbers1));

        // SUMA
        int sum= Arrays.stream(numbers).sum(); //suma pues xd
        //2da forma
        int suma= Arrays.stream(numbers).reduce(0,(x,y)-> x+y);
        System.out.println("sum:  " + sum); // print 21

        // PRODUCTO
        //reduce: reducir una lista de valores a uno solo
        //elemento neutro en multiplicacion: 1
        int prod= Arrays.stream(numbers).reduce(1,(x,y)-> x*y);
        System.out.println("prod: " + prod); // print 384

        // PROMEDIO
        //optional es como un maybe en Haskell
        //para usar average se puede usar orElseThrow/getAsDouble? o orElse
        // (si no hay nada se asigna algo)
        double average= Arrays.stream(numbers).average().orElse(0.0);
        System.out.println("avrg: " + average); // print 4.2

        // CONTAR mayores a 4

        //para devolver como ARREGLO
        Arrays.stream(numbers).filter(x -> x>4).toArray();
        //para devolver como entero
        // (int)--> los parentesis de llama casting (casteo)
        int count = (int) Arrays.stream(numbers).filter(x -> x>4).count();
        System.out.println("cont: " + count); // print 2

        // MAXIMO
        //                     Int              Maybe Int (optional)
        int max= Arrays.stream(numbers).max().orElse(Integer.MAX_VALUE);
        System.out.println("max:  " + max); // print 8

        // MINIMO
        int min = Arrays.stream(numbers).reduce(Integer.MIN_VALUE, (x,y)-> x>y? x :y);
        System.out.println("min:  " + min); // print 1

        System.out.println("Coso");

        int sumarr= Arrays.stream(numbers1).filter(x -> x >10).sum();
        System.out.println(sumarr);
    }

    public static void mathList() { // REDUCE
        System.out.println("mathList ---------------------------");
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 1); //lista de wrappers
        System.out.println(numbers);
        List<Integer> numbers1 = Arrays.asList(2, 3, 4, 5, 6);
        int producto= numbers1.stream().filter(x -> x % 2 == 0).reduce(1,(x,y)-> x*y);
        System.out.println(producto);
        // SUMA
        //aqui no hay sum, solo si se aplica mapToInt pero con filter por si acaso

//        int sum = numbers.stream().reduce(0, (x,y)-> x+y);
//        int sum= numbers.stream().filter(x -> x != null).mapToInt(x -> x).sum();
        int sum = numbers.stream().reduce(0, Integer::sum); //para no hacer notacion lambda
        System.out.println("sum:  " + sum); // print 21

        // PRODUCTO
        int prod = numbers.stream().reduce(1, (x,y)-> x*y);
        //System.out.println("prod: " + prod); // print 384

        // PROMEDIO
        // como son datos integer es mejor que se le haga casteo a alguno de los datos
        //                            double                                          int
        double average= (double) numbers.stream().reduce(0, Integer::sum) / numbers.size();
        System.out.println("avrg: " + average); // print 4.2

        // COUNTAR mayores a 4
        int count = Math.toIntExact(numbers.stream().filter(i -> i > 4).count());
        System.out.println("cont: " + count); // print 2

        // MAXIMO
        // usando reduce
        int max = numbers.stream().reduce(Integer.MIN_VALUE, Integer::max);
        System.out.println("max:  " + max); // print 8

        // MINIMO
        // usando reduce Integer.min
        int min = numbers.stream().reduce(Integer.MAX_VALUE, (x,y) -> x<y? x:y);
        System.out.println("min:  " + min); // print 1
    }

    public static void mathBigDecimal() {
        //soporta mas decimales
        System.out.println("mathBigDecimal ---------------------------");
        List<BigDecimal> numbers = Arrays.asList(new BigDecimal("2"), new BigDecimal("4"), new BigDecimal("6")
                , new BigDecimal("8"), new BigDecimal("1"));
        System.out.println(numbers);

        // SUMA
        // no se puede ni sum ni multiplicar directamente pq solo funciona para primitivos y wrappers
        BigDecimal a= new BigDecimal("2");
        BigDecimal b= new BigDecimal("4");
        BigDecimal c= new BigDecimal("4");
        System.out.println(a.compareTo(b));      // devuelve negativo (-1) porque 2 es menor que 4
        System.out.println(b.compareTo(a));      // devuelve positivo (1) porque 4 es mayor que 2
        System.out.println(b.compareTo(c));     // devuelve 0 porque son valores iguales

        //BigDecimal suma= numbers.stream()
//                .reduce(BigDecimal.ZERO, (x,y) -> x.add(y));
        BigDecimal suma= numbers.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("sum:  " + suma); // print 21

        // PRODUCTO
        BigDecimal prod= numbers.stream()
                .reduce(BigDecimal.ONE, BigDecimal::multiply);
        //rounding mode = modo de redondeo
        System.out.println("prod: " + prod); // print 384

        // PROMEDIO
        BigDecimal average= suma.divide(new BigDecimal(numbers.size()), BigDecimal.ROUND_HALF_UP);
        System.out.println("avrg: " + average); // print 4.2

        // COUNT mayores a 4
        BigDecimal cuatro= new BigDecimal("4");
//        int count= (int) numbers.stream()
//                .filter(x -> x.doubleValue() > 4.0).count();
        //cantidad de numeros mayores a 4
        int count= (int) numbers.stream().filter(x -> x.compareTo(cuatro) >0).count();
                                                                            //count devuelve tipo long
//        int count= (int) numbers.stream().filter(x -> x.compareTo(cuatro) >0).toList().size();
        System.out.println("cont: " + count); // print 2

        // MAX
        BigDecimal max= numbers.stream().reduce(new BigDecimal(Integer.MIN_VALUE), BigDecimal::max);
        System.out.println("max:  " + max); // print 8

        // MIN
//        BigDecimal min= numbers.stream().reduce(new BigDecimal(Integer.MAX_VALUE), (x,y)-> x<y? x:y);
        //System.out.println("min:  " + min); // print 1

        // SUMA VALORES --------------------------------

        List<NameValue> nameValueList = new ArrayList<>();
        nameValueList.add(new NameValue("AAA", "1"));
        nameValueList.add(new NameValue("BBB", "2.5"));
        nameValueList.add(new NameValue("CCC", null));
        nameValueList.add(new NameValue("DDD", "3"));

        // version1 usando un map
        Double sumValues=  nameValueList.stream()
                .filter(o -> o.getValue() != null)
                .map(o -> Double.parseDouble(o.getValue()))
                .reduce(0d, (x,y)-> x+y);
        System.out.println("sumValues: " + sumValues); // print 6.5

        // version2 usando 2 maps
        Double sumValues2=  nameValueList.stream().map(o -> o.getValue()).filter(s -> s != null)
                .map(s -> Double.parseDouble(s))
                .reduce(0d, (x,y)-> x+y);  //volver el dato a double
        System.out.println("sumValues2: " + sumValues2); // print 6.5

        // version3 usando mapToDouble
        Double sumValues3= nameValueList.stream().filter(o -> o.getValue() != null)
                .mapToDouble(o -> Double.parseDouble(o.getValue()))
                .sum();
        System.out.println("sumValues3: " + sumValues3); // print 6.5

        List<NameValue> list = Arrays.asList(
                new NameValue("A", "10.5"),
                new NameValue("B", null),
                new NameValue("C", "20.25"),
                new NameValue("D", "5.75"),
                new NameValue("E", null)
        );

        BigDecimal sumaa= list.stream()
                .filter(x -> x.getValue() != null)
                .map(o -> new BigDecimal(o.getValue()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Sumaaaaaa "+sumaa);

    }

    // MAP, FILTER
    public static void mapFilter() {
        System.out.println("mapFilter ---------------------------");
        //lista de tuplas
        List<Tuple<String, Integer>> tuples = new ArrayList<>();
        tuples.add(new Tuple("AAA", 1));
        tuples.add(new Tuple("BBB", 2));
        tuples.add(new Tuple("CCC", 6));
        tuples.add(new Tuple("DDD", 2));

        //tuplas en general
//        Tuple<Integer, String> t= new Tuple<>(1,"2.5");
//        Tuple<Integer, Boolean> t2= new Tuple<>(1,true);
        // obtener lista de valores
        List<Integer> values= tuples.stream()
                .map(t -> t.getValue()).toList();
        System.out.println("values: " + values);

        // filtrar tuplas con value == 2
        List<Tuple<String,Integer>> tuples2= tuples.stream()
                .filter(o-> o.getValue() ==2).toList();
        System.out.println("tuples2: " + tuples2);

        // otener los keys de los valores > 5
        List<String> keys= tuples.stream().
                filter(o -> o.getValue() >5)
                .map(Tuple::getKey).toList(); //primera forma
        // otra forma: .map(t -> t.getKey()).toList();
        System.out.println("keys: " + keys);


        List<Person> persons = Arrays.asList(
                new Person("Harving", 20, Arrays.asList(new Travel("Guyana")))
                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Steven", 29, new ArrayList<>())
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20, Arrays.asList(new Travel("Surinam"), new Travel("Guyana")))
        );

        // nombres quienes hicieron al menos algun viaje
        List<String> names= persons.stream().filter(p-> !p.getTravels().isEmpty())
                .map(Person::getName).toList();

        // quienes viajaron a Guyana
        List<String> names1 = persons.stream().
                filter(p -> p.getTravels().stream()
                        .map(Travel::getCountry).toList().contains("Guyana"))
                .map(Person::getName).toList();


        System.out.println("names: " + names);
        System.out.println("names: " + names1);

    }

    // LIST UNION, DIFFERENCE, DISTINCT
    public static void listDifference() { // DIFFERENCE // DISTINCT
        System.out.println("listDifference ---------------------------");
        List<Integer> list1 = Arrays.asList(1, 2, 4, 6);
        List<Integer> list2 = Arrays.asList(1, 5, 6);

        // VALORES UNICOS (distinct)
        List<Integer> list3 = Arrays.asList(1, 2, 4, 6, 1, 6);
        List<Integer> distinct = list3.stream().distinct().toList(); //para ya no repetir valores
        System.out.println("distinct: " + distinct); // print [1, 2, 4, 6]
//
//        // UNION version1 (tradicional addAll distinct)
        List<Integer> union = new ArrayList<>(list1);
        union.addAll(list2);
        union= union.stream().distinct().toList();
        System.out.println("union: " + union); // print [1, 2, 4, 6, 5]
//
//        // UNION version2 (mas simple Stream.concat)
        List<Integer> union2= Stream.concat(list1.stream(),list2.stream())
                .distinct().toList();
        System.out.println("union2: " + union2); // print [1, 2, 4, 6, 5]
//
//        // DIFERENCIA ENTRE list1 - list2
        List<Integer> difference= list1.stream().filter(x -> !list2.contains(x)).toList();
        System.out.println("difference: " + difference); // print [2, 4]
//
//        // INTERSECCION
        List<Integer> interseccion= list1.stream().filter(x -> list2.contains(x)).toList();
        System.out.println("Interseccion "+interseccion); //[3]
//        // ------------------------------------
//
//        // EDADES UNICAS
        List<Person> persons = Arrays.asList(
                new Person("Harving", 20)
                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20, Arrays.asList(new Travel("Kenia")))
        );

        List<Integer> ages= persons.stream().map(x -> x.getAge())
                .distinct().toList();
        System.out.println("edades: " + ages); // print [20, 25, 23]
    }
//
//     MAX LIST.SIZE
        public static void listMaxSize() {
            System.out.println("listMaxValue ---------------------------");
            Map<Integer, List<String>> dataMap = new HashMap<>();
            dataMap.put(1, Arrays.asList("A", "B"));
            dataMap.put(2, Arrays.asList("1", "2", "3", "4", "8"));
            dataMap.put(3, Arrays.asList("+"));

            int max= dataMap.values().stream().mapToInt(l->l.size()).max().orElse(0);
            System.out.println("MaxSize: " + max); // print 5
        }
//
//    // SORT COMPARABLE
    public static void sortList() {
        System.out.println("sortList ---------------------------");
        List<Integer> list1;

        // COLLECTIONS sort and reverse
        list1 = Arrays.asList(8, 4, 2, 6, 0);

        System.out.println("sort: " + list1);
        Collections.sort(list1);
        System.out.println("reverse: " + list1);
        Collections.reverse(list1);
        // STREAM sorted
        List<Integer> list1a= list1.stream().sorted().toList();
        System.out.println(list1a);

//        // LIST SORT ----------------------------------------------------------------------
//
        List<NameValue> list2 = Arrays.asList(
                new NameValue("C", "4"), new NameValue("A", "1")
                , new NameValue("D", "2"), new NameValue("B", "3")
        );
        System.out.println(list2);
//
//        // SORTED by name (version1 Comparator<NameValue> comparatorByNameAsc)
        Comparator<NameValue> comparatorByNameAsc = new Comparator<NameValue>() {
            @Override
            public int compare(NameValue o1, NameValue o2) {
                return o1.getName().compareTo(o2.getName()); //ascendente
//                return o2.getName().compareTo(o1.getName()); //descendente
            }
        };
//        System.out.println("sortByNameAsc1: " + list2);

//        Collections.sort(list2, comparatorByNameAsc);

        // SORTED by name (version2 (o1, o2) -> ...)
        Collections.sort(list2, (o1,o2) -> o1.getName().compareTo(o2.getName()));
        System.out.println("sortByNameAsc2: " + list2);
//
//        // SORTED by name (version3 Comparator.comparing)
        Collections.sort(list2, Comparator.comparing(NameValue::getName));

        System.out.println("sortByNameAsc3: " + list2);
//
//        // SORTED by value (Comparator.comparing)
        list2= list2.stream().
                sorted(Comparator.comparing(o-> Integer.parseInt(o.getValue())))
                .toList();
        System.out.println("sortByValueAsc:" + list2);

        List<String> valuesAux = Arrays.asList("2","11","1","12","20");
        Collections.sort(valuesAux);
        System.out.println(valuesAux);

        // DESCENDING ORDER by name (Comparator.comparing reversed)
        list2= list2.stream().
                sorted(Comparator.comparing(NameValue::getName).reversed())
                .toList();
        System.out.println("sortByNameDesc:" + list2);
//
//        // STREAM SORTED ----------------------------------------------------------------------
//
//        // SORTED by value (Comparator.comparing)
//        System.out.println("sortByNameAsc: " + list2);
//
//        // DESCENDING ORDER by name (Comparator.comparing reversed)
//
//        System.out.println("sortByNameDesc:" + list2);
//
//        // SORTED by VALUE INT (Integer::compareTo)
//
//        System.out.println(list2Sorted);
//
//        // SORTED by VALUE INT (mapToInt)
        int[] arraySorted=list2.stream().mapToInt(o -> Integer.parseInt(o.getValue()))
                .sorted().toArray();
        System.out.println(Arrays.toString(arraySorted));
//
//        //----------------------------------------------------------------------
//
        List<Person> persons = Arrays.asList(
                new Person("Harving", 20)
                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20)//, Arrays.asList(new Travel("Kenia")))
        );
//
//        // SORT BY INT

        System.out.println("persons sorted: " + persons.stream()
                .sorted(Comparator.comparingInt(Person::getAge)));
//
//        // SORT by DOS CRITERIOS
        List<Person> persons2 = persons.stream()
                .sorted(Comparator.comparingInt(Person::getAge)
                        .thenComparing(Person::getName)).toList();
        System.out.println("persons sorted: "+ persons2);
//        System.out.println(persons);
//        persons.forEach(System.out::println);
        //precticar
        List<String> solo20= persons.stream().filter(x -> x.getAge() ==20 )
                .map(x -> x.getName()).toList();
        System.out.println("Solo 20: " + solo20);
//    }
//
//    public static void getIndex() {
//        System.out.println("getIndex ---------------------------");
//        int index;
//
//        // LIST indexOf
//        List<Integer> list1 = Arrays.asList(8, 4, 2, 6, 0);
//        System.out.println("indexOf: " + list1.indexOf(0)); // print 4
//
//        // OBTENER INDICE DEL VALOR 6 (IntStream.range)
//
//        //System.out.println("indexOf: " + index); // print 3
//
//        // OBTENER INDICE DEL ITEM CON NOMBRE "A" (IntStream.range)
//        List<NameValue> list2 = Arrays.asList(
//                new NameValue("C", "3"), new NameValue("A", "1")
//                , new NameValue("D", "5"), new NameValue("B", "2")
//        );
//
//
//        //System.out.println("indexOf: " + index); // print 1
//
//        // COMPLETE VALUES TO MAX SIZE
//        Map<Integer, List<String>> dataMap = new HashMap<>();
//        dataMap.put(1, new ArrayList<>(Arrays.asList("10", "20")));
//        dataMap.put(2, new ArrayList<>(Arrays.asList("1", "2", "3", "4", "8")));
//        dataMap.put(3, new ArrayList<>(Arrays.asList("5")));
//        // Arrays.asList no permite modificar su tamaño
//
//        // completar las listas a 4 valores
//        int maxSize = 4;
//
//        dataMap.values().forEach(System.out::println);
//    }
//
//    // MATCH ALL, ANY, NONE
//    public static void match() {
//        // ALL MATCH < 9, < 7
//        List<Integer> list1 = Arrays.asList(8, 4, 2, 6, 0);
//        System.out.println("todos < 9: " + ?);
//        System.out.println("todos < 7: " + ?);
//
//        // ANY MATCH == 1, == 3, == 0
//        List<NameValue> list2 = Arrays.asList(
//                new NameValue("C", "4"), new NameValue("A", "1")
//                , new NameValue("D", "3"), new NameValue("B", "3")
//        );
//        System.out.println("alguno == 1: " + ?);
//        System.out.println("alguno == 3: " + ?);
//        System.out.println("alguno == 0: " + ?);
//
//        // NONE ninguno viajo a Bolivia, Japon
//        List<Person> persons = Arrays.asList(
//                new Person("Harving", 20, Arrays.asList(new Travel("Guyana")))
//                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
//                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
//                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
//                , new Person("Scarlet", 20, Arrays.asList(new Travel("Surinam")))
//        );
//        System.out.println("ninguno viajo a Bolivia: " + ?);
//        System.out.println("ninguno viajo a Japon: " + ?);
//
//        // validando si todos viajaron al menos a algun pais
//
//        System.out.println("travelAll: " + travelAll);
//
//
//        System.out.println("travelAll2: " + travelAll2);
    }
    public static void tarea() {
        List<Integer> nums = Arrays.asList(3, 7, 1, 9, 4);
        int pmayora5 = IntStream.range(0, nums.size())
                .filter( i -> nums.get(i) > 5).findFirst().orElse(-1);
        System.out.println(pmayora5);

        List<Person> persons = Arrays.asList(
                new Person("Harving", 20, Arrays.asList(new Travel("Guyana")))
                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Steven", 29, new ArrayList<>())
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20, Arrays.asList(new Travel("Surinam"), new Travel("Guyana")))
        );

        List<Boolean> nose = persons.stream().map(o -> o.getTravels()
                .stream().anyMatch(u -> !u.getCountry().isEmpty())).toList();
        System.out.println(nose);

        //Imprimí todas las claves cuyo valor sea mayor a 20, usando entrySet().stream().
        Map<String, Integer> edades = new HashMap<>();
        edades.put("Sofia", 19);
        edades.put("Carlos", 25);
        edades.put("Ana", 31);
        edades.put("Pedro", 18);
        edades.put("Lucia", 22);
        edades.put("Martin", 20);
        edades.put("Valentina", 27);

        List<String> nuevo= edades.entrySet().stream()
                .filter(i -> i.getValue() > 20)
                .map(o -> o.getKey()).toList();
        System.out.println(nuevo);

        List<NameValue> nameValueList = Arrays.asList(
                new NameValue("A", "5"),
                new NameValue("B", null),
                new NameValue("C", "15"),
                new NameValue("D", "8"),
                new NameValue("E", null),
                new NameValue("F", "20"),
                new NameValue("G", "3")
        );

        int contado= nameValueList.stream().map(NameValue::getValue)
                .filter(e -> e == null).toList().size();
        System.out.println(contado);

        int mayora10= (int) nameValueList.stream().filter(e -> e.getValue() != null)
                .mapToDouble(o -> Double.parseDouble(o.getValue()))
                .filter(i -> i > 10.0).count();
        System.out.println(mayora10);

        //Map<Integer, Long> edades, cantidad de viajes
        Map<Integer, Long> viajesedades= persons.stream()
                .collect(Collectors.groupingBy(Person::getAge , Collectors.summingLong(o -> o.getTravels().size())));
        System.out.println(viajesedades);

        List<String> paisesvisitados= persons.stream().filter(p->p.getAge() >20).map(o -> o.getTravels())
                .flatMap(l -> l.stream())
                .map(e -> e.getCountry().toString()).distinct().sorted().toList();
        System.out.println(paisesvisitados);

        List<Tuple<String, Integer>> tuples = new ArrayList<>();
        tuples.add(new Tuple("AAA", 1));
        tuples.add(new Tuple("BBB", 2));
        tuples.add(new Tuple("CCC", 6));
        tuples.add(new Tuple("DDD", 2));

        int sumatuplas= tuples.stream().filter(o -> o.getKey().startsWith("A") || o.getKey().startsWith("B"))
                .map(e -> e.getValue()).reduce(0, (x,y) -> x+y);
        System.out.println(sumatuplas);

        //Map<String, List<String>> clave: pais valor: nombres de las personas que viajaron a ese país
        Map<String, List<String>> paisespersonas = persons.stream()
                .flatMap(p -> p.getTravels().stream()
                        .map(t -> new Tuple<>(t.getCountry(), p.getName())))
                .collect(Collectors.groupingBy(o -> o.getKey(),
                        Collectors.mapping(y -> y.getValue(), Collectors.toList())));

        List<BigDecimal> precios = Arrays.asList(new BigDecimal("2"), new BigDecimal("4"), new BigDecimal("6")
                , new BigDecimal("8"), new BigDecimal("1"));
    }

    static void main() {
        tarea();
//        mathArray();
//        mathList();
//        mathBigDecimal();
//        mapFilter();
//        listDifference();
//        listMaxSize();
//        sortList();
    }
}
