package com.bo.upb.algoritmica.tree.binary;

import com.bo.upb.algoritmica.tree.binary.print.TBPrint;
import com.bo.upb.algoritmica.tree.binary.print.TBPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * BinaryTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class BinaryTree implements TBPrint {
    @Getter
    @Setter
    private Node root;

    @Getter
    private int size;

    public BinaryTree() {
        root = null;
        size = 0;
    }

//    public BinaryTree(int valueRoot) {
//        root = new Node(valueRoot);
//        size = 1;
//    }

    public void putChildren(Integer valueParent, Integer valueLeft, Integer valueRight){
        Node parent = getNode(valueParent,root);
        if (parent != null){
            if (valueLeft != null){
                parent.setLeft(new Node(valueLeft));
                size++;
            }
            if (valueRight != null){
                parent.setRight(new Node(valueLeft));
                size++;
            }
        }
    }

    public void putRoot(int value) {
        root = new Node(value);
        size = 1;
    }
    public void putLeft(int valueParent, int value) {
        Node parent = getNode(valueParent, root);
        if (parent != null) {
            parent.setLeft(new Node(value));
            size++;
        }
    }
    public void putRight(int valueParent, int value) {
        Node parent = getNode(valueParent, root);
        if (parent != null) {
            parent.setRight(new Node(value));
            size++;
        }
    }

    public void swap(int value1, int value2){
        Node node1 = getNode(value1, root);
        Node node2 = getNode(value2, root);
        int aux = node1.getValue();
        node1.setValue(node2.getValue());
        node2.setValue(aux);
    }

    public void insertByLevels(int ...valueToInserts){
        for (int value: valueToInserts){
            insertByLevels(value);
        }
    }

    public void insertByLevels(int valueToInsert) {
        if (root == null) {
            root = new Node(valueToInsert);
            size++;
            return;
        }
        int levelEsperado;
        if (isPerfect())
            levelEsperado = depth(root) - 1;
        else
            levelEsperado = depth(root) - 2;

        insertByLevels(root, valueToInsert, 0, levelEsperado);
    }
    //int level es para que incremente y luego se compare con el nivel esperado
    public boolean insertByLevels(Node node, int valueToInsert, int level, int levelEsperado) {
        //insertas nodo: true, no insertas algo= false
        if (level == levelEsperado) {
            if (node.getLeft() == null) {
                node.setLeft(new Node(valueToInsert));
                size++;
                return true;
            } else if (node.getRight() == null) {
                node.setRight(new Node(valueToInsert));
                size++;
                return true;
            }
            return false;
        }
        //llamar recursivamente
        boolean left = insertByLevels(node.getLeft(), valueToInsert, level + 1, levelEsperado);
        if (left)
            return true;
        return insertByLevels(node.getRight(), valueToInsert, level + 1, levelEsperado);
    }

    public void addBST(int ...values) {
        for (int value : values) {
            addBST(value);
        }
    }
    public void addBST(int value) {
        if (root == null) {
            root = new Node(value);
            size = 1;
            return;
        }
        Node node = root;
        while (node != null) {
            if (value < node.getValue()) {
                if (node.getLeft() == null) {
                    node.setLeft(new Node(value));
                    size++;
                    return;
                }
                node = node.getLeft();
            } else { // mayor
                if (node.getRight() == null) {
                    node.setRight(new Node(value));
                    size++;
                    return;
                }
                node = node.getRight();
            }
        }
    }

    public void deleteBST(int valueToDelete){
        Node node= root;
        Node parent = null;
        boolean izquierdo= true;
        while (node != null){
            if (node.getValue() == valueToDelete)
                break;
            parent = node; 
            izquierdo = valueToDelete < node.getValue();
            node = valueToDelete < node.getValue() ? node.getLeft() : node.getRight();
        }
        if (node== null)
            return;
        if (node.isLeaf()){ // caso 1: no tiene hijos
            if (parent.getLeft() != null && parent.getLeft().getValue() == valueToDelete){
                parent.setLeft(null);
                
            }else if (parent.getRight() != null && parent.getRight().getValue() == valueToDelete) {
                parent.setRight(null);
                
            }
            size--;
        } else if (node.hasOnlyOneSon()) {//caso 2: tiene 1 hijo
            if (node.getLeft() != null)
                if (izquierdo){
                    parent.setLeft(node.getUniqueChild());
                } else {
                    parent.setRight(node.getUniqueChild());
                }
            node.deleteUniqueChild();
            size--;
        } else { // caso 3: tiene 2 hijos
            Node sni= getNextInOrder(node);
            if (sni.isLeaf()){
                deleteBST(sni.getValue());
                node.setValue(sni.getValue());
            }
        }
    }
    //ORDENAMIENTO

    public void preOrden (Node node) {
        if (node == null)
            return;
        System.out.print(node.getValue()+" ");
        preOrden(node.getLeft());
        preOrden(node.getRight());
    }

    public void inOrden (Node node) {
        if (node == null)
            return;
        inOrden(node.getLeft());
        System.out.print(node.getValue()+" ");
        inOrden(node.getRight());
    }

    public void postOrden (Node node) {
        if (node == null)
            return;
        postOrden(node.getLeft());
        postOrden(node.getRight());
        System.out.print(node.getValue()+" ");
    }

    public Node getNode(int valueToSearch, Node node) {
        if (node == null)
            return null;

        if (node.getValue() == valueToSearch)
            return node;

        if (node.isLeaf())
            return null;

        Node left = getNode(valueToSearch, node.getLeft());
        if (left != null)
            return left;
        return getNode(valueToSearch, node.getRight());
    }

    public int getSizeRecursivo(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        int left = getSizeRecursivo(node.getLeft());
        int right = getSizeRecursivo(node.getRight());
        System.out.println("node: " + node.getValue() + " sumhijos: " + (left + right));
        return left + right + 1;
    }

    public int suma(Node node){
        if (node == null)
            return 0;
        if (node.isLeaf())
            return node.getValue();

        int left= suma(node.getLeft());
        int right= suma(node.getRight());
//        int raiz= suma(root.getValue());
        return node.getValue() + left + right;
    }

    public int getleaves(Node node){
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        int left = getleaves(node.getLeft());
        int right= getleaves(node.getRight());

        return  left + right;
    }

    public Node getParent(int valueToSearch,Node node){
        if (node == null)
            return null;
        if (node.isLeaf())
            return null;

        Node left = getParent(valueToSearch, node.getLeft());
        Node right = getParent(valueToSearch, node.getRight());

        if (node.getLeft() != null && node.getLeft().getValue() == valueToSearch)
            return node;
        if (node.getRight() != null && node.getRight().getValue() == valueToSearch)
            return node;
        return null;
    }

    public boolean areSiblings(int value1, int value2, Node node) {
        if (node == null)
            return false;
        if (node.isLeaf())
            return false;

        if (node.hasTwoSon()){
            if ((node.getLeft().getValue() == value1 && node.getRight().getValue() == value2)
                    || (node.getLeft().getValue() == value2 && node.getRight().getValue() == value1)){
                return true;
            }
        }
        boolean left= areSiblings(value1, value2, node.getLeft());
        if (left) return true;
        return  areSiblings(value1, value2, node.getRight());   //si se encontro por la izq ya no es necesario ir por la derecha
    }

    public List<Integer> getValuesByLevel( int level){
        List<Integer> list= new ArrayList<>();
        getValuesByLevel(root, level, list);
        return list;
    }

    public void getValuesByLevel(Node node, int level, List<Integer> list){
        if (node== null) return;
        if (level ==0){
            list.add(node.getValue());
            return;}
        getValuesByLevel(node.getLeft(),level -1,list);
        getValuesByLevel(node.getRight(),level -1,list);
    }

    public void print(Node node) {
        if (node == null)
            return;
        System.out.println(node.getValue());
        print(node.getLeft());
        print(node.getRight());
    }

    public Integer max(Node node) {
        if (node == null)
            return Integer.MIN_VALUE;
        if (node.isLeaf())
            return node.getValue();

        int left = max(node.getLeft());
        int right = max(node.getRight());
        return Math.max(Math.max(left, right), node.getValue());
    }

    public boolean isFull(Node node) {
//        if (node == null)
//            return false;
        if (node.isLeaf())
            return true;
        if (node.hasTwoSon())
            return true;
        if (node.getLeft() == null || node.getRight() == null)
            return false;

        boolean left = isFull(node.getLeft());
        if (!left)
            return false;
        return isFull(node.getRight());
    }

    public int depth(Node node){
        if (node==null)
            return 0;
        if (node.isLeaf())
            return 1;
        return Math.max(depth(node.getLeft()), depth(node.getRight()))+1;
    }

    public boolean isPerfect(){
        int sizeEsperado= (int) Math.pow(2, depth(root))-1; //cuantos nodos espero que tenga el arbol
        //---->Math.pow(2, depth(root))-1; == instruccion
        return sizeEsperado== this.size; //devolveme el tamaño esperado
    }

    public boolean isPerfectRecursivo(Node node){
        if (node== null) return true;
        if (node.isLeaf())
            return true;
        if (!node.hasTwoSon()) return false;
//        if (node.getLeft() == null || node.getRight() == null)
//            return false;
        boolean left = isPerfectRecursivo(node.getLeft());
        if (!left) return false;
        return isPerfectRecursivo(node.getRight());
    }

    public boolean isLineal(Node node){
        if (node== null) return true;
        if (node.hasTwoSon()) return false;
        boolean left = isLineal(node.getLeft());
        boolean right = isLineal(node.getRight());
        if (!left) return false;
        if (!right) return false;
        return true;
    }
    //borrar SOLO hojas
    public Node deleteLeaves(Node node){
        if (node== null)
            return null;
        if (node.isLeaf()){
            return null;}
        Node left= deleteLeaves(node.getLeft());
        Node right= deleteLeaves(node.getRight());
        node.setLeft(left);
        node.setRight(right);
        return node;
    }

    //pos no mas
    public Node deleteByValue(int value, Node node){
        if (node== null)
            return null;

        if (node.getValue() == value){
            if (node.isLeaf())
                return null;}

        Node left= deleteByValue(value,node.getLeft());
        Node right= deleteByValue(value,node.getRight());
        node.setLeft(left);
        node.setRight(right);
        return node;
    }

    public boolean exists(int value, Node node){
        if (node== null)
            return false;
        if (node.getValue()== value){
            return true;
        }
        boolean left= exists(value, node.getLeft());
        if (left) return true;
        return  exists(value, node.getRight());
        //return false;
    }

    public int depthRecursivo(Node node){
        if (node== null)
            return 0;
        if (node.isLeaf())
            return 1;
        int left= depthRecursivo(node.getLeft());
        int right= depthRecursivo(node.getRight());
        return Math.max(left, right)+1;
    }

    public int padreOneChild(Node node){
        if (node== null)
            return 0;
        int contador=0;
        if ((node.getLeft() != null && node.getRight()== null) || (node.getLeft() == null && node.getRight()!= null))
            contador++;
        int left= padreOneChild(node.getLeft());
        int right= padreOneChild(node.getLeft());

        return left + right + contador;
    }

    public Node getNextInOrder(int value){
        Node node= getNode(value,root);
        return getNextInOrder(node);
    }

    public Node getNextInOrder(Node node){
        if (node.getRight() != null) {
            node= node.getRight();
            while (node.getLeft() != null){
                node= node.getLeft();
            }
            return node;
        }
        return null;
    }

    public void rotateLeft(){
        Node node= root;
        if (node.hasOnlyOneSon()){
            Node aux= node.getUniqueChild();
            root= aux;
            aux.setLeft(node);
            node.deleteUniqueChild();
        }
    }

    public void rotateRight(){
        Node node= root;
        if (node.hasOnlyOneSon()){
            Node aux= node.getUniqueChild();
            root= aux;
            aux.setRight(node);
            node.deleteUniqueChild();
        }
    }

    // Factor de equilibrio de UN nodo (el entero)
    public int factorDeEquilibrio(Node node) {
        if (node == null)
            return 0;
        return depth(node.getRight()) - depth(node.getLeft());
    }

    // Verifica si TODO el árbol es AVL
// Si algún nodo NO cumple → lo imprime y retorna false
    public boolean esAVL(Node node) {
        if (node == null)
            return true;

        int fe = factorDeEquilibrio(node);

        if (fe < -1 || fe > 1) {
            System.out.println("Nodo desbalanceado → valor: " + node.getValue() + " | FE: " + fe);
            return false;
        }

        return esAVL(node.getLeft()) && esAVL(node.getRight());
    }
    //si no cumple devolver el node y el valor de equilibrio (entero)

    public boolean padreeHijos(Node node, int a, int b, int c){
        if (node == null) return false;
        if (node.isLeaf()) return false;

        if (node.hasTwoSon()) {
            if ((node.getValue()==a && node.getLeft().getValue()==b && node.getRight().getValue()==c)
                    || (node.getValue()==a && node.getLeft().getValue()==c && node.getRight().getValue()==b)){
                return true;
            } else if ((node.getValue() == b && node.getLeft().getValue() == a && node.getRight().getValue() == c) ||
                    (node.getValue()==b && node.getLeft().getValue()==c && node.getRight().getValue()==a)) {
                return true;
            } else if ((node.getValue() == c && node.getLeft().getValue() == b && node.getRight().getValue() == a)
                    || (node.getValue()==c && node.getLeft().getValue()==a && node.getRight().getValue()==b)) {
                return true;
            }
        }

        boolean left = padreeHijos(node.getLeft(), a, b, c);
        if (left) return true;
        return padreeHijos(node.getRight(), a, b, c);
    }

    public void mirror(Node node){
        if (node== null) return;
        Node nuevo= node.getLeft();
        node.setLeft(node.getRight());
        node.setRight(nuevo);
        mirror(node.getLeft());
        mirror(node.getRight());
    }

    public List<Integer> ancestros(int x, Node node) {
        List<Integer> nuevo = new ArrayList<>();
        if (node == null) return nuevo;

        // si algún hijo directo es el valor buscado
        if ((node.getLeft() != null && node.getLeft().getValue() == x) ||
                (node.getRight() != null && node.getRight().getValue() == x)) {
            nuevo.add(node.getValue());
            return nuevo;
        }

        // sino busca más abajo
        List<Integer> left = ancestros(x, node.getLeft());
        List<Integer> right = ancestros(x, node.getRight());

        if (!left.isEmpty()) {
            nuevo.addAll(left);
            nuevo.add(node.getValue());
            return nuevo;
        }
        if (!right.isEmpty()) {
            nuevo.addAll(right);
            nuevo.add(node.getValue());
            return nuevo;
        }
        return nuevo;
    }

    public int cantidadUnHijo(Node node){
        if (node==null) return 0;
        if (node.isLeaf()) return 0;

        int left= cantidadUnHijo(node.getLeft());
        int right= cantidadUnHijo(node.getRight());
        if (node.hasOnlyOneSon())
            return left +right+1;

        return left+ right;
    }

    public int nodosDesbalanceados(Node node){
        if (node== null ) return 0;
//        if (node.isLeaf()) return 0;
        int left= nodosDesbalanceados(node.getLeft());
        int right= nodosDesbalanceados(node.getRight());
        int fe= depth(node.getRight())- depth(node.getLeft());
        int i =0;
        if (Math.abs(fe) >1)
            i=1;
        return i+left+right;
    }

    public static void main(String[] args) {
        BinaryTree t = new BinaryTree();
        ///CREO EL ARBOL
        t.putRoot(10);
        t.putLeft(10, 20);
        t.putRight(10, 30);
        t.putRight(20, 15);
        t.putLeft(20,8);
        t.putLeft(30, 25);
        t.putRight(30,12);
        t.putRight(12,67);
        t.putRight(15,7);
//        t.putRight(12,8);
//        t.insertByLevels(10,20,30,40,50, 60, 70, 80);
        ///

        ///SWAP
//        t.swap(20,25);
//                TBPrintUtil.print(t);
        /// print feo
        //t.print(t.root);

//        t.addBST(19,6,13,16,30,8,10,15,40,4);

        /// eliminar hojas y poner por niveles
//        t.deleteLeaves(t.root);
//               t.deleteByValue(12, t.root);

        /// IMPRIME CON LAS BARRITAS
        TBPrintUtil.print(t);
//
        System.out.println(" ");
//        System.out.println("nodos desbalanceados: "+t.nodosDesbalanceados(t.root));
//        t.mirror(t.root);
//        TBPrintUtil.print(t);

        t.insertByLevels(0);
        TBPrintUtil.print(t);
//        BinaryTree t= new BinaryTree();
//        t.addBST(16,10,4);
//        TBPrintUtil.print(t);
//        System.out.println("Modificado ");
//        t.rotateRight();
//        TBPrintUtil.print(t);
//        System.out.println();
//
//        t= new BinaryTree();
//        t.addBST(16,24,30);
//        TBPrintUtil.print(t);
//        t.rotateLeft();
//        System.out.println("Modificado ");
//        TBPrintUtil.print(t);

        System.out.println(STR."Valores encontrados: \{t.padreeHijos(t.root, 15,8,20)}");
        System.out.println("Ancestro: "+t.ancestros(8, t.root));
        System.out.println("Cantidadu n hijo: "+t.cantidadUnHijo(t.root));


//        System.out.println();
//        t.deleteBST(13);
//        TBPrintUtil.print(t);
//        System.out.println("Altura: "+t.depthRecursivo(t.root));
//        System.out.println("Si el valor existe o nao: "+ t.exists(20,t.root));
//        System.out.println("sizeRec: " + t.getSizeRecursivo(t.root));
//        System.out.println(t.suma(t.root));
//        System.out.println("Perfecto recursivo: "+t.isPerfectRecursivo(t.root));
//        //System.out.println("binaryTree");
//        System.out.println("Cantidad de hojas: " + t.getleaves(t.root));
//        System.out.println("¿Es lineal?: "+ t.isLineal(t.root));
//        System.out.println("Padre chino: " +t.padreOneChild(t.root));
////        System.out.println("Arbol binario lleno: "+ t.arbolLleno(t.root));
//        t.print(t.root);
//        Node maximo = t.max(t.root);
//        System.out.println("Valor máximo: " + maximo.getValue());
//        System.out.println(t.hermanitos(0, 15));

    }

}
