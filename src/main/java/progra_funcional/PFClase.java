package progra_funcional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PFClase {// JAVA8 // STREAM // LAMBDAS // JAVA 8
    // implementar operaciones basicas y necesarias

    public static void getIndex() {
        System.out.println("getIndex ---------------------------");
        int index;

        // LIST indexOf
        List<Integer> list1 = Arrays.asList(8, 4, 2, 6, 0);
        System.out.println("indexOf: " + list1.indexOf(0)); // print 4, obtener indice

        // OBTENER INDICE DEL VALOR 6 (IntStream.range)

        //System.out.println("indexOf: " + index); // print 3

        // OBTENER INDICE DEL ITEM CON NOMBRE "A" (IntStream.range)
        List<NameValue> list2 = Arrays.asList(
                new NameValue("C", "3"), new NameValue("A", "1")
                , new NameValue("D", "5"), new NameValue("B", "2")
        );
        System.out.println(list2.indexOf(new NameValue("A","1")));

//        System.out.println(Arrays.toString(IntStream.range(0, list2.size()).toArray()));
        //encontrar el primer numero que cumple
        index = IntStream.range(0, list2.size())
                .filter(i -> list2.get(i).getName().equalsIgnoreCase("A"))
                .findFirst().orElse(-1);            // equalsignorecase
    //devolver el primero que cumple con el filtro       // este dato es mejor para comparar con cadenas
                                                // no importa si es mayus o minus mientras sea la misma cadena
//        System.out.println(Arrays.toString(posiciones));
//        @Data incluye index of y por eso funciona

        System.out.println("indexOf: " + index); // print 1

        // COMPLETE VALUES TO MAX SIZE
        Map<Integer, List<String>> dataMap = new HashMap<>();
        dataMap.put(1, new ArrayList<>(Arrays.asList("10", "20")));
        dataMap.put(2, new ArrayList<>(Arrays.asList("1", "2", "3", "4", "8")));
        dataMap.put(3, new ArrayList<>(Arrays.asList("5")));
        //ArrayList
        ///NOTAS
        // List<String> listaaux ;
        // listaaux.add no da
        // listaaux.set(indice, nuevo) si da
        // cuando uso el tolist en una variable, como no lo puedo modificar es mejor si
        // se guarda todo eso en una variable, recian asignarle eso a otra variable tipo array(?creo
        // y asi recien se puede modificar
        // Arrays.asList no permite modificar su tamaño

        // completar las listas a 4 valores
        int maxSize = 4;
        //quiero los values (las listas de listas de cadenas)
        dataMap.values()
                .stream().filter(l -> l.size() < maxSize)
                .forEach(l -> { //las llaves se necesitan para mas de un caso
                    //Primera forma
//                    int sizeFaltante= maxSize - l.size();
//                    System.out.println(Arrays.toString(IntStream.range(l.size(), maxSize).toArray()));
//                    for (int i = 0; i < sizeFaltante; i++) {
//                        l.add("");
//                    }
//                    System.out.println(l);
                    //Segunda forma
                    IntStream.range(l.size(), maxSize).forEach(i -> l.add(""));
//                    System.out.println(l);
                });
        //        .forEach(l -> System.out.println(l)); //imprime las listas que si cumplen
        dataMap.values().forEach(System.out::println);
    }

    // MATCH ALL, ANY, NONE
    public static void match() {
        // todos devuelven valores booleanos
        // ALL MATCH < 9, < 7
        System.out.println("match------------------------");
        List<Integer> list1 = Arrays.asList(8, 4, 2, 6, 0);
        System.out.println("todos < 9: " + list1.stream().allMatch(x -> x <9)); //true
        System.out.println("todos < 7: " + list1.stream().allMatch(x -> x <7)); //false

        // ANY MATCH == 1, == 3, == 0
        List<NameValue> list2 = Arrays.asList(
                new NameValue("C", "4"), new NameValue("A", "1")
                , new NameValue("D", "3"), new NameValue("B", "3")
        );
        System.out.println("alguno == 1: " + list2.stream().anyMatch(o -> o.getValue().equals("1")));
        System.out.println("alguno == 3: " + list2.stream().anyMatch(o -> o.getValue().equals("3")));
        System.out.println("alguno == 0: " + list2.stream().anyMatch(o -> o.getValue().equals("0")));

        // NONE ninguno viajo a Bolivia, Japon
        List<Person> persons = Arrays.asList(
                new Person("Harving", 20, Arrays.asList(new Travel("Guyana")))
                , new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20, Arrays.asList(new Travel("Surinam")))
        );
        boolean ninguniViajoBolivia= persons.stream()                                //haceme una lista SOLO con los country
                .map(o -> o.getTravels().stream().map(Travel::getCountry).toList())
                //otra forma pero mas larga
//                .map(Person::getTravels)
//                .map(l -> l.stream().map(Travel::getCountry).toList())
                .noneMatch(l -> l.contains("Bolivia"));

        boolean ningunoViajaJapon= persons.stream()
                .noneMatch(o -> o.getTravels().stream()
                        .anyMatch(t -> t.getCountry().equalsIgnoreCase("Japon"))
                );
        System.out.println("ninguno viajo a Bolivia: " + ninguniViajoBolivia );
        System.out.println("ninguno viajo a Japon: " + ningunoViajaJapon);

//         validando si todos viajaron al menos a algun pais (usando count)
        // CON COUNT PARA LA CASA
        boolean travelAll= persons.stream()
                 .map(o -> o.getTravels().stream().map(Travel::getCountry).toList())
                .allMatch(s -> s.stream().count() >= 1);

        System.out.println("travelAll: " + travelAll);

        // v2 usando allMatch
        boolean travelAll2=persons.stream().allMatch(o -> !o.getTravels().isEmpty());
        System.out.println("travelAll2: " + travelAll2);

        //para practicar
        //lista de todos loa paises sin duplicados ordenados alfabeticamente
        List<String> paises = persons.stream()
                .map(o -> o.getTravels().stream().map(Travel::getCountry).toList())
                .reduce(new ArrayList<String>(), (acc, lista) -> {
                    acc.addAll(lista);   // modifica acc, pero addAll devuelve boolean
                    return acc;          // por eso devolvemos acc explícitamente
                })
                .stream().distinct().sorted().toList();
        System.out.println("Paises "+paises );
    }

    // JOINING String.join vs Stream Collectors.joining
    public static void joining() {
        System.out.println("join ---------------------------");
        String joined = null;

        // String.join for Array and List String
        String[] numbers = {"C", "D", "A", "B", "E"};
//        joined= String.join(", ", numbers);

//        System.out.println(joined); //como es lista de listas, el join solo devuelve el String

        List<String> words = Arrays.asList("C", "D", "A", "B", "E");
//        joined= words.stream()
//                .collect(Collectors.joining(", ","[","]"));
//        System.out.println(joined);

        // convert to field = ?, join by ','
        List<String> names = Arrays.asList("A", "B", "C", "D", "E");

        //System.out.println("join: " + joined);

        // filtrar edad > 20 , join names by ','
        List<Person> list2 = Arrays.asList(
                new Person("Atila", 20), new Person("Aquiles", 25)
                , new Person("Tony", 23), new Person("Scarlet", 15)
        );
        ///INT A STRING
        // map(String::valueOf)

        joined= list2.stream().filter(x -> x.getAge() >20)
                .map(Person::getName).collect(Collectors.joining(","));
        System.out.println(joined);
    }

    // GROUPING BY Stream Collectors.joining
    public static void groupingBy() {
        System.out.println("groupingBy ---------------------------");
        Map<String, String> map1= new HashMap<>();
        map1.put("A","1");
        map1.put("B","2");
        map1.put("C","3");
        map1.put("C",map1.getOrDefault("C","0")+"5");

        //entryset, conjunt solo del objeto entry
        //set = conjunto (entryset significa una LISTA tipo entry)
        for (Map.Entry<String, String> entry : map1.entrySet()) {  //clave y valor
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        for (String value : map1.values()) { //solo valor

        }

        System.out.println(map1.get("C"));
        System.out.println("contiene B?" + map1.containsKey("B"));
        System.out.println();

        System.out.println("--map2");
        Map<String, List<Integer>> map2= new HashMap<>();
        map2.put("A",Arrays.asList(2,4,6));
        map2.put("B",Arrays.asList(2));
        map2.put("C",Arrays.asList());
        for (Map.Entry<String, List<Integer>> entry : map2.entrySet()) {
            System.out.println(entry.getKey()+": "+ entry.getValue());
        }
        //2da forma con forEach
        map2.forEach((k,v)-> System.out.println(k + ": "+v));

        System.out.println();
        // edad > 19 , ordenados por edad y nombre, agrupadas por edad
        List<Person> list2 = Arrays.asList(
                new Person("Atila", 20), new Person("Aquiles", 25)
                , new Person("Tony", 23), new Person("Scarlet", 20)
                , new Person("Homero", 20), new Person("Peter", 23)
                , new Person("Bruce", 15), new Person("Clark", 19)
        );

        Map<Integer, List<Person>> personasMap= list2.stream()
                .collect(Collectors.groupingBy(Person::getAge));
//        System.out.println(personasMap);
//        personasMap.forEach((k,v)-> System.out.println(k + ": "+ v));
        Map<Integer, List<String>> personasMap2= list2.stream()
                .sorted(Comparator.comparing(Person::getAge).thenComparing(Person::getName))
                .collect(Collectors.groupingBy(Person::getAge,
                        Collectors.mapping(Person::getName, Collectors.toList())));
        personasMap2.forEach((k,v)-> System.out.println(k+ ": "+ v));
        //por si yo quiero ordenar las claves
        System.out.println(personasMap2.keySet().stream().sorted().toList());
        //                       conjunto de las claves

        //hashmap, sin orden (acceder a valores de forma rapida solo por una clave)
        //linked hashmap
        System.out.println("----------");
        // edad > 19 , cantidades por edad
        Map<Integer, Long> cantidadesMap= list2.stream().filter(p -> p.getAge() >20)
                .collect(Collectors.groupingBy(Person::getAge,Collectors.counting()));
        System.out.println(cantidadesMap);
        /// TAREA PARA LA CASA
        // ver si en vez de devolver la cantidad de personas, devolver suma, promedio
        List<Person> personitas = Arrays.asList(
                new Person("Ana", 20),
                new Person("Carlos", 20),
                new Person("Pedro", 25),
                new Person("Lucia", 25),
                new Person("Martin", 25),
                new Person("Sofia", 30),
                new Person("Juan", 30),
                new Person("Elena", 35)
        );

        Map<Integer, Double> claves= personitas.stream()
                .collect(Collectors.groupingBy(Person::getAge, Collectors.averagingDouble(Person::getAge)));
        System.out.println("que --------------------");
        System.out.println( claves);
    }

    // FLATMAP
    public static void flatMap() {
        //flatmap espera un stream
        System.out.println("flatMap ---------------------------");

        List<Person> persons = Arrays.asList(
                new Person("Atila", 20, Arrays.asList(new Travel("Francia"), new Travel("España")))
                , new Person("Aquiles", 25, Arrays.asList(new Travel("EEUU")))
                , new Person("Tony", 23, Arrays.asList(new Travel("Tailandia"), new Travel("Japon"), new Travel("China")))
                , new Person("Scarlet", 20)//, Arrays.asList(new Travel("Kenia")))
        );

        // lista de paises a donde han viajado
        List<String> travels= persons.stream().map(Person::getTravels)
                .flatMap(l -> l.stream())
                .map(t -> t.getCountry()).toList();
        System.out.println(travels);

        // verificando si tony viajo a canada
        boolean travelTo = persons.stream()
                .filter(o -> o.getName().equalsIgnoreCase("Tony"))
                .flatMap(p -> p.getTravels().stream())
                .anyMatch(t -> t.getCountry().equalsIgnoreCase("canada"));
        System.out.println(travelTo);
    }

    static void main() {
        getIndex();
//        match();
//        joining();
//        groupingBy();
//        flatMap();
    }
}
