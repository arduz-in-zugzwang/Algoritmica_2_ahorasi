package com.bo.upb.algoritmica.geometry.graph;

import com.bo.upb.algoritmica.geometry.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


/**
 * GraphPoints
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GraphPoints {

    @Getter
    private static List<Point> points; // cada punto es un vertice

    @Getter @Setter
    private boolean showLinesEdges = true;

    public GraphPoints() {
        points = new ArrayList<>();
    }

    public void clear() {
        for (Point p : points) {
            p.getEdges().clear();
        }
        points.clear();
        showLinesEdges = true;
    }

    public List<Point> getPoints() {
        return points;
    }

    public Point getPoint(String name) {
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i).getName().equalsIgnoreCase(name))
                return points.get(i);
        }
        return null;
    }

    public void insertarVertice(String vertice, Double x, Double y) {
        points.add(new Point(vertice, x, y));
    }
    public void insertarVertice(Point point) {
        points.add(point);
    }
    public void insertarVertices(List<Point> points) {
        this.points.addAll(points);
    }

    public void insertarArista(String verticeOrigen, String verticeDestino, boolean checked) {
        Point source = getPoint(verticeOrigen);
        Point target = getPoint(verticeDestino);
        if (source == null || target == null) {
            System.err.println("No existe alguno de los puntos");
            return;
        }

        if (!hayArista(source, target)) {
            Line line = new Line(source, target);
            line.setSegment(true);
            Edge edge = new Edge(source, target, line, checked);
            source.getEdges().add(edge);
        }
    }
    public void insertarArista(String verticeOrigen, String verticeDestino) {
        insertarArista(verticeOrigen, verticeDestino, false);
    }
    public static void insertarArista(Point source, Point target, boolean checked) {
        if (!hayArista(source, target)) {
            Line line = new Line(source, target);
            line.setSegment(true);
            Edge edge = new Edge(source, target, line, checked);
            source.getEdges().add(edge);
        }
    }

    public static boolean hayArista(Point source, Point target) {
        for (Edge edge : source.getEdges()) {
            if (edge.getTarget().equals(target))
                return true;
        }
        return false;
    }

    public void insertarAristaBI(String verticeOrigen, String verticeDestino, boolean checked) {
        insertarArista(verticeOrigen, verticeDestino, checked);
        insertarArista(verticeDestino, verticeOrigen, checked);
    }
    public void insertarAristaBI(String verticeOrigen, String verticeDestino) {
        insertarArista(verticeOrigen, verticeDestino);
        insertarArista(verticeDestino, verticeOrigen);
    }
    public static void insertarAristaBI(Point source, Point target, boolean checked) {
        insertarArista(source, target, checked);
        insertarArista(target, source, checked);
    }

    @Override
    public String toString() {
        String result = "";
        for (Point point : points) {
            String aristasSrt = "";
            for (Edge edge : point.getEdges()) {
                aristasSrt += " -> " + edge.getTarget().getName();
            }
            result+="["+point.getName()+"]" + aristasSrt + "\n";
        }
        return "\n"+result;
    }

    public void convexHull() {
        List<Point> pointsHull= ConvexHull.jarvis(points);
        for (int i = 0; i < pointsHull.size(); i++) {
            insertarAristaBI(pointsHull.get(i),pointsHull.get(i+1),true);
        }
        for (Point point : pointsHull) {
            if(!point.isChecked()){
                point.setChecked(true);
                System.out.println(point.getName());
            }
        }
    }

    private boolean seCruzan(Point p1, Point q1, Point p2, Point q2) {
        // comparten un extremo: se tocan, pero no se cruzan
        if (p1.equals(p2) || p1.equals(q2) || q1.equals(p2) || q1.equals(q2))
            return false;

        Orientation3P o1 = GeometryUtil.getOrietation3P(p1, q1, p2);
        Orientation3P o2 = GeometryUtil.getOrietation3P(p1, q1, q2);
        Orientation3P o3 = GeometryUtil.getOrietation3P(p2, q2, p1);
        Orientation3P o4 = GeometryUtil.getOrietation3P(p2, q2, q1);

        return o1 != o2 && o3 != o4;
    }

    public void enlazarConMarcados(String nombre) {
        Point origen = getPoint(nombre);
        for (Point destino : points) {
            if (!destino.isChecked()) continue;   // solo destinos marcados
            boolean hayCruce = false;
            for (Point point : points) {
                for (Edge edge : point.getEdges()) {
                    if (edge.isChecked() && seCruzan(origen, destino, edge.getSource(), edge.getTarget())) {
                        hayCruce = true;
                    }
                }
            }

            if (!hayCruce) {
                insertarAristaBI(origen, destino, false);
            }
        }
    }

    public void insertarAristasEspecial(String valuePoint) {
        Point p = points.stream().filter(p1 -> p1.getName().equalsIgnoreCase(valuePoint))
                .findFirst().orElse(null);
        if (p == null) return;
        for (Point point : points) {
            if (point.isChecked()) {
                Line l = new Line(p, point, true);
                System.out.println(point.getName() + " linea nueva se intersecta: " + intersectaConAlgunaArista(l));
                if (!intersectaConAlgunaArista(l)) {
                    p.getEdges().add(new Edge(p, point, l));
                    point.getEdges().add(new Edge(point, p, l));
                }
            }
        }
    }

    public boolean intersectaConAlgunaArista(Line l) {
        for (Point point : points) {
            for (Edge edge : point.getEdges()) {
                if (GeometryUtil.seIntersectanSegmentos(l, edge.getLine(), true))
                    return true;
            }
        }
        return false;
    }

    public boolean estaDentroDeCirculo(String v1, String v2, String v3) {
        Point p = points.stream().filter(p1 -> p1.getName().equalsIgnoreCase(v1))
                .findFirst().orElse(null);
        Point q = points.stream().filter(p1 -> p1.getName().equalsIgnoreCase(v2))
                .findFirst().orElse(null);
        Point r = points.stream().filter(p1 -> p1.getName().equalsIgnoreCase(v3))
                .findFirst().orElse(null);
        Circle circle = GeometryUtil.createCircle(p, q, r);
        for (Point point : points) {
            double d = GeometryUtil.distancePoints(point.getX(), point.getY(), circle.getCenterX(), circle.getCenterY());
            if (d < circle.getRadius())
                return true;
        }
        return false;
    }

    public static boolean estaDentroDeCirculo(Point p, Point q, Point r) {
        Circle circle = GeometryUtil.createCircle(p, q, r);
        for (Point point : points) {
            double d = GeometryUtil.distancePoints(point.getX(), point.getY(), circle.getCenterX(), circle.getCenterY());
            if (d < circle.getRadius())
                return true;
        }
        return false;
    }

    public List<List<Point>> trianguloValidos(String nombre) {
        Point origen = getPoint(nombre);
        List<Point> destinos = new ArrayList<>();

        for (Edge edge : origen.getEdges()) {
            destinos.add(edge.getTarget());
        }

        List<List<Point>> validos = new ArrayList<>();

        for (int i = 0; i < destinos.size(); i++) {
            for (int j = i + 1; j < destinos.size(); j++) {
                Point b = destinos.get(i);
                Point c = destinos.get(j);

                if (hayArista(b, c) && circuloVacio(origen, b, c)) {
                    validos.add(List.of(origen, b, c));
                }
            }
        }
        System.out.println(validos);
        return validos;
    }

    private boolean circuloVacio(Point a, Point b, Point c) {
        Circle circle= GeometryUtil.createCircle(a,b,c);
        Point centro = new Point(circle.getCenterX(), circle.getCenterY());

        double radio = circle.getRadius();

        for (Point p : points) {
            if (p == a || p == b || p == c) continue;
            double distancia = GeometryUtil.distancePoints(centro, p);
            if (distancia < radio - 1e-9) return false;
        }
        return true;
    }

    public  static  List<Line> generarLineasTriangulo3Puntos(Point a, Point b, Point c){
        List<Line> lineas= new ArrayList<>();
        Line l1= new Line(a,b);
        Line l2= new Line(b,c);
        Line l3= new Line(a,c);
        lineas.add(l1);
        lineas.add(l2);
        lineas.add(l3);
        return lineas;
    }
    //lo del inge
    public void trianguloValido(String valuePoint) {
        Point p = points.stream().filter(p1 -> p1.getName().equalsIgnoreCase(valuePoint))
                .findFirst().orElse(null);
        p.getEdges().forEach(e -> e.marcarCheck2BI(false));
        for (Edge e1 : p.getEdges()) {
            Point q = e1.getTarget();
            e1.marcarCheck2BI(true);
            for (Edge e2 : q.getEdges()) {
                if (p.equalsXY(e2.getTarget())) // arista bidireccional
                    continue;
                Point r = e2.getTarget();
                for (Edge e3 : r.getEdges()) {
                    if (e3.getTarget().equalsXY(p)) {
                        if (!e3.isChecked2()) {
                            if (!estaDentroDeCirculo(p, q, r))
                                System.out.println(String.format("triangulo valido: %s %s %s"
                                        , p.getName(), q.getName(), r.getName()));
                        }
                    }
                }
            }
        }
    }

    public void delaunay(){
        convexHull();
        for (Point point : points) {
            while (!point.isChecked()){
                generarAristas(verticeXMin());
                point.setChecked(true);
            }
        }
    }

    public Point verticeXMin(){
        Point minX=null;
        for (int i = 0; i < points.size(); i++) {
            if (!points.get(i).isChecked() ){
                if(minX == null || points.get(i).getX()<minX.getX()){
                    minX=points.get(i);
                }
            }
        }
        return minX;
    }


    public void generarAristas(Point p){
        p.getEdges().forEach(e -> e.marcarCheck2BI(false));
        for (Edge e1 : p.getEdges()) {
            Point q = e1.getTarget();
            e1.marcarCheck2BI(true);
            for (Edge e2 : q.getEdges()) {
                if (p.equalsXY(e2.getTarget())) // arista bidireccional
                    continue;
                Point r = e2.getTarget();
                for (Edge e3 : r.getEdges()) {
                    if (e3.getTarget().equalsXY(p)) {
                        if (!e3.isChecked2()) {
                            if (!estaDentroDeCirculo(p, q, r) && e3.isChecked()) {
                                p.setChecked(true);
                                insertarAristaBI(p, q, true);
                                insertarAristaBI(p, r, true);
                                System.out.println(p.getName() + q.getName() + r.getName());
                            }
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        GraphPoints g;
        g = GenerationData.generateGrafo();
//        g.convexHull();
//        g.enlazarConMarcados("H");
        System.out.println(g);

//        generarAristas("C");

//        marcarConvexHull(g);

//        System.out.println("Triángulos válidos desde H:");
//        for (List<Point> t : g.trianguloValidos("H")) {
//            System.out.println(t.get(0).getName() + "-" + t.get(1).getName() + "-" + t.get(2).getName());
//        }
    }
}
