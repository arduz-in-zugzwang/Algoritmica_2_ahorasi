package com.bo.upb.algoritmica.tree.trie;

import com.bo.upb.algoritmica.tree.print.nario.TNPrintUtil;
//import com.bo.upb.algoritmica.tree.print.TNPrintUtil; ya no usamos carpeta print en trie
//todo se basa en la carpeta de nario y ya, al menos para imprimir
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Trie
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
public class Trie  {
    private Node root;
    private int size;

    public Trie() {
        root = new Node('#', false);
        size = 1;
    }

    public void addAll(String...words){
        for (String word : words) {
            add(word);
        }
    }

    public void add(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int pos = (int)word.toUpperCase().charAt(i) - 65;
            //System.out.println(word.charAt(i));
            Node child = node.getChildren()[pos];
            if (child == null) {
                child = new Node(word.charAt(i), false);
                node.getChildren()[pos] = child;
            }
            node = child;
        }
        node.setEndWord(true);
    }

    public int countWords(Node node){
        int count = node.isEndWord() ? 1:0;
        
        if (node.isLeaf())return 1;
        
        for (Node child : node.getChildren()) {
            if (child!=null){
                count+= countWords(child);
            }
        }
        return  count;
    }

    // obtener las palabras existentes en el arbol
    public static List<String> getPalabras(Node node, String formar, List<String> palabras){
        //devolver una lista o un arreglo de las palabras
        if (node.getValue() != '#'){
            formar += node.getValue();
        }

        if (node.isLeaf() || node.isEndWord()){
            palabras.add(formar);
//            return palabras;
        }

        for (Node child : node.getChildren()) {
            if (child != null)
                getPalabras(child,formar, palabras);
        }
//        palabras.add(formar);
        return palabras;
    }

    public static List<String> getPalabras(Node node){
        return getPalabras(node, "", new ArrayList<>());
    }

    public List<String> getWords(){
        List<String> words= new ArrayList<>();
        getWordsRec(root,"",words);
        return words;
    }

    public void getWordsRec(Node node, String word, List<String> wordsResult){
        if(node.getValue()!= '#'){
            word+=node.getValue();
        }
        if(node.isLeaf()){
            wordsResult.add(word);
            return;
        }
        if(node.isEndWord()){
            wordsResult.add(word);
        }
        for (Node child : node.getChildren()) {
            if(child!=null){
                getWordsRec(child,word,wordsResult);
            }}
    }

    public int countNodes(Node node){
        if(node.isLeaf()){
            return 1;
        }
        int contar=1;
        for (Node child : node.getChildren()) {
            if(child!=null){
                contar+=countNodes(child);
            }}
        return contar;
    }

    public int countLeaves(Node node){
        if(node.isLeaf()){
            return 1;
        }
        int contar=0;
        for (Node child : node.getChildren() ) {
            if(child!=null){
                contar+=countLeaves(child);
            }
        }
        return contar;
    }

    public static boolean search(Node node,String word){
        //si la palabra existe en el arbol
        List<String> palabras= getPalabras(node);

        for (String palabra : palabras) {
            if (palabra.equals(word)) return true;
        }

        return false;
    }

    public static boolean search2(Node node, String word) {
        if (node == null || word == null) {
            return false;
        }

        Node actual = node;

        for (int i = 0; i < word.length(); i++) {
            char letra = word.charAt(i);
            int indice = Character.toUpperCase(letra) - 'A';

            if (indice < 0 || indice >= actual.getChildren().length) {
                return false;
            }

            Node hijo = actual.getChildren()[indice];

            if (hijo == null || hijo.getValue() != letra) {
                return false;
            }

            actual = hijo;
        }

        return actual.isEndWord();
    }

    public static boolean searchRec(Node node, String word) {
        if (node == null || word == null) {
            return false;
        }

        return searchRec(node, word, 0);
    }

    private static boolean searchRec(Node node, String word, int pos) {
        if (pos == word.length()) {
            return node.isEndWord();
        }

        char letra = word.charAt(pos);
        int indice = Character.toUpperCase(letra) - 'A';

        if (indice < 0 || indice >= node.getChildren().length) {
            return false;
        }

        Node hijo = node.getChildren()[indice];
        if (hijo == null || hijo.getValue() != letra) {
            return false;
        }

        return searchRec(hijo, word, pos + 1);
    }

    public static boolean startsWith(Node node, String prefix) {
        return startsWithRec(node, prefix, 0);
    }

    private static boolean startsWithRec(Node node, String prefix, int pos) {
        if (pos == prefix.length())
            return true;

        int idx = Character.toUpperCase(prefix.charAt(pos)) - 'A';
        if (idx < 0 || idx > 25)
            return false;

        Node child = node.getChildren()[idx];
        // caso base: el camino se corta, ninguna palabra tiene este prefijo
        if (child == null)
            return false;

        return startsWithRec(child, prefix, pos + 1);
    }

    public int countCadena(String cadena) {
        if (cadena == null || cadena.isEmpty()) {
            return 0;
        }

        return countCadena(root, cadena);
    }

    private int countCadena(Node node, String cadena) {
        int total = 0;

        if (startsWith(node, cadena)) {
            total++;
        }

        for (Node hijo : node.getChildren()) {
            if (hijo != null) {
                total += countCadena(hijo, cadena);
            }
        }

        return total;
    }

    public void deletePalabra(String palabra){
//        deletePalabraAux(node,palabra,0,getPalabras(node));
        deletePalabraAux(root,palabra,0);
//        System.out.println(node.getValueToPrint());
    }

    public static boolean deletePalabraAux(Node node, String palabra, int pos){
        if (node == null) {
            return false;
        }

        if (pos == palabra.length()) {
            if (!node.isEndWord()) return false; // la palabra no existe
            node.setEndWord(false);
            return node.isLeaf(); // hoja: el padre lo desenlaza / no hoja: solo desmarcado
        }

        char letra = palabra.charAt(pos);
        int indice = Character.toUpperCase(letra) - 'A';

        if (indice < 0 || indice >= node.getChildren().length) {
            return false;
        }

        Node hijo = node.getChildren()[indice];
        if (hijo == null || hijo.getValue() != letra) {
            return false;
        }

        boolean borrarHijo = deletePalabraAux(hijo, palabra, pos + 1);

        if (borrarHijo) {
            node.getChildren()[indice] = null; // desenlazo al hijo
            // sigo subiendo solo si este nodo ya no sirve:
            // no es fin de otra palabra y quedó sin hijos
            return !node.isEndWord() && node.isLeaf();
        }
        return false;
    }

    public static void main(String[] args) {
//        Trie t = new Trie();
//        t.add("DEDO");
//        t.add("DEBER");
//        t.add("DEBAJO");
//        t.add("YA");
//        t.add("YATE");
        //System.out.println("");
//        TNPrintUtil.print(t);

        //tareas
//        System.out.println(" ------------------------------ ");
//        System.out.println(getPalabras(t.getRoot()));
//        System.out.println(search(t.root,"DEBAJO"));
//        System.out.println(search(t.root,"DE"));
//        System.out.println(startsWith(t.root,"DE"));
//        System.out.println(startsWith(t.root,"DEX"));
//
//        Trie ejemplo = new Trie();
//        ejemplo.add("ARADO");
//        ejemplo.add("MALA");
//        ejemplo.add("MARA");
//        ejemplo.add("PARARA");
//        TNPrintUtil.print(ejemplo);
//        System.out.println(ejemplo.countCadena("ARA")); // 4

        Trie practica = new Trie();
        practica.add("DE");
        practica.add("DEL");
        practica.add("DEDO");
        practica.add("DOS");
        practica.add("OLA");
        TNPrintUtil.print(practica.root);
        System.out.println("----------------------------");
        practica.deletePalabra( "OLA");
        TNPrintUtil.print(practica.root);
        System.out.println("----------------------------");
        practica.deletePalabra( "DOS");
        TNPrintUtil.print(practica.root);
        System.out.println("----------------------------");
        practica.deletePalabra( "DE");
        TNPrintUtil.print(practica.root);

    }
}
