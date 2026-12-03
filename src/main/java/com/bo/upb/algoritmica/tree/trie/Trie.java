package com.bo.upb.algoritmica.tree.trie;

import com.bo.upb.algoritmica.tree.trie.print.TNPrint;
import com.bo.upb.algoritmica.tree.trie.print.TNPrintUtil;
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
public class Trie implements TNPrint {
    private Node root;
    private int size;

    public Trie() {
        root = new Node('#', false);
        size = 1;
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

    public static int countCadena(String cadena){
        return 0;
    }

    public static boolean search(Node node,String word){
        //si la palabra existe en el arbol
        List<String> palabras= getPalabras(node);

        for (String palabra : palabras) {
            if (palabra.equals(word)) return true;
        }

        return false;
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

    public static void main(String[] args) {
        Trie t = new Trie();
        t.add("DEDO");
        t.add("DEBER");
        t.add("DEBAJO");
        t.add("YA");
        t.add("YATE");
        //System.out.println("");
        TNPrintUtil.print(t);

        //tareas
        System.out.println(" ------------------------------ ");
        System.out.println(getPalabras(t.getRoot()));
        System.out.println(search(t.root,"DEBAJO"));
        System.out.println(search(t.root,"DE"));
        System.out.println(startsWith(t.root,"DE"));
        System.out.println(startsWith(t.root,"DEX"));
    }
}
