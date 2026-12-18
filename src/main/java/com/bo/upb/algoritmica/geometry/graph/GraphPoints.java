package com.bo.upb.algoritmica.geometry.graph;

import com.bo.upb.algoritmica.geometry.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static com.bo.upb.algoritmica.geometry.GeometryUtil.*;


/**
 * GraphPoints
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GraphPoints {

    @Getter
    private List<Point> points; // cada punto es un vertice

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

        Orientation3P o1 = getOrietation3P(p1, q1, p2);
        Orientation3P o2 = getOrietation3P(p1, q1, q2);
        Orientation3P o3 = getOrietation3P(p2, q2, p1);
        Orientation3P o4 = getOrietation3P(p2, q2, q1);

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
        insertarAristasEspecial(p);
    }
    public void insertarAristasEspecial(Point p) {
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
        return estaDentroDeCirculo(p, q, r);
    }

    public boolean estaDentroDeCirculo(Point p, Point q, Point r) {
        Circle circle = GeometryUtil.createCircle(p, q, r);
        for (Point point : points) {
            if (point.equalsXY(p) || point.equalsXY(q) || point.equalsXY(r))
                continue;
            double d = GeometryUtil.distancePoints(point.getX(), point.getY(), circle.getCenterX(), circle.getCenterY());
            if (d < circle.getRadius())
                return true;
        }
        return false;
    }

    public void triangulosValidos(String valuePoint) {
        Point p = points.stream().filter(p1 -> p1.getName().equalsIgnoreCase(valuePoint))
                .findFirst().orElse(null);
        triangulosValidos(p);
    }
    public void triangulosValidos(Point p) {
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
                            String str = p.getName() + q.getName() + r.getName();
//                            if (str.equals("GAE") || str.equals("GEA"))
//                                System.out.println("caso que no esta cumpliendo: " + str);
                            if (!estaDentroDeCirculo(p, q, r)) {
                                System.out.println(String.format("triangulo valido: %s %s %s"
                                        , p.getName(), q.getName(), r.getName()));
                                e1.marcarCheckBI(true);
                                e2.marcarCheckBI(true);
                                e3.marcarCheckBI(true);
                            }
                        }
                    }
                }
            }
        }
    }

    public void triangulacionDelaunay() {
        convexHull();
        List<Point> pointsSortedX = points.stream().filter(p -> !p.isChecked())
                .sorted(Comparator.comparing(Point::getX)).toList();
        for (Point p : pointsSortedX) {
            System.out.println("point: " + p.getName());
            insertarAristasEspecial(p);
            triangulosValidos(p);
            eliminarAristasNoMarcadas(p);
            p.setChecked(true);
        }
    }

    public void eliminarAristasNoMarcadas(Point p) {
        for (Edge e : p.getEdges()) {
            if (e.isChecked()) continue;
            Point q = e.getTarget();

            List<Edge> aristasEntrantes = q.getEdges().stream()
                    .filter(e2 -> !e2.getTarget().equalsXY(p)).toList();
            q.setEdges(new ArrayList<>(aristasEntrantes));
        }

        List<Edge> aristasSalientes = p.getEdges().stream()
                .filter(e2 -> e2.isChecked()).toList();
        p.setEdges(new ArrayList<>(aristasSalientes));
    }

    public static Point getInterseccion(Line l1, Line l2) {
        double a1 = l1.getA();
        double b1 = l1.getB();
        double c1 = l1.getC();

        double a2 = l2.getA();
        double b2 = l2.getB();
        double c2 = l2.getC();
        double determinante = a1 * b2 - a2 * b1;

        if (determinante == 0) {
            return null;
        }
        double x = (b1 * c2 - b2 * c1) / determinante;
        double y = (a2 * c1 - a1 * c2) / determinante;
        return new Point(x, y);
    }

    private static Point puntoMedio(Line l) {
        double x = (l.getP().getX() + l.getQ().getX()) / 2;
        double y = (l.getP().getY() + l.getQ().getY()) / 2;
        return new Point(x, y);
    }

    public static Line obtenerPerpendiculares(Line l) {
        return l.getRectaPerpendicular(puntoMedio(l));
    }

    public static List<Line> perpendicularesInter(Line l1, Line l2, Line l3) {
        List<Line> resultado = new ArrayList<>();

        Point centro = GeometryUtil.intersection(obtenerPerpendiculares(l1), obtenerPerpendiculares(l2));
        if (centro == null) return resultado; // puntos colineales

        List<Line> lados = List.of(l1, l2, l3);
        for (int i = 0; i < 3; i++) {
            Line lado = lados.get(i);
            Line otro = lados.get((i + 1) % 3);

            Point opuesto = verticeOpuesto(lado, otro);
            Point extremo = extremoRayo(lado, opuesto, centro);
            resultado.add(new Line(centro, extremo));
        }
        return resultado;
    }

    public static List<Line> perpendicularesInterEsteSi(List<Line> lineas) {
        return perpendicularesInter(lineas.get(0), lineas.get(1), lineas.get(2));
    }

    // devuelve el extremo de "otro" que NO pertenece a "lado"
    private static Point verticeOpuesto(Line lado, Line otro) {
        Point candidato = otro.getP();
        if (candidato.equalsXY(lado.getP()) || candidato.equalsXY(lado.getQ())) {
            return otro.getQ();
        }
        return candidato;
    }

    private static Point extremoRayo(Line lado, Point opuesto, Point centro) {
        double a = lado.getA();
        double b = lado.getB();

        double valor = a * opuesto.getX() + b * opuesto.getY() + lado.getC();
        double signo = valor > 0 ? -1 : 1; // alejarse del vértice opuesto
        double t = 100; // suficiente para salirse de la ventana

        double x = centro.getX() + signo * a * t;
        double y = centro.getY() + signo * b * t;
        return new Point(x, y);
    }

    public static List<String> circulosInternos(List<Circle> circles) {
        List<String> result = new ArrayList<>();
        for (Circle chiquito : circles) {
            for (Circle grande : circles) {
                if (chiquito == grande) continue;
                double d = GeometryUtil.distancePoints(chiquito.getCenterX()
                        , chiquito.getCenterY(),
                        grande.getCenterX(), grande.getCenterY());
                if (d + chiquito.getRadius() <= grande.getRadius()) {
                    result.add(chiquito.getName());
                }
            }
        }
        return result;
    }

    //2025
    public void cercanos(List<Point> points){
        double disMin = Double.MAX_VALUE;
        Point p1 = null;
        Point p2 = null;

        for (int i = 0; i < points.size() - 1; i++){
            for (int j = i + 1; j < points.size(); j++){
                double distancia = GeometryUtil.distancePoints(points.get(i), points.get(j));
                if (distancia < disMin){
                    disMin = distancia;
                    p1 = points.get(i);
                    p2 = points.get(j);
                }
            }
        }

        if (p1 != null)
            System.out.println(p1.getName() + " " + p2.getName());
    }

    public boolean esConvexo(List<Point> points) {
        int n = points.size();
        if (n < 3) return false; // no es un polígono

        Orientation3P referencia = Orientation3P.COLLINEAR; // aún no hay referencia

        for (int i = 0; i < n; i++) {
            int q = (i + 1) % n;
            int r = (i + 2) % n;

            Orientation3P o3p = GeometryUtil
                    .getOrietation3P(points.get(i), points.get(q), points.get(r));

            if (o3p == Orientation3P.COLLINEAR) continue;

            if (referencia == Orientation3P.COLLINEAR) {
                referencia = o3p;   // primer giro encontrado
            } else if (o3p != referencia) {
                return false;       // giró hacia el otro lado
            }
        }
        return true;
    }



    public static void main(String[] args) {
//        GraphPoints g;
//        g = GenerationData.generateGrafo();
//        g.convexHull();
//        g.enlazarConMarcados("H");
//        System.out.println(g);

        GraphPoints g = new GraphPoints();

        System.out.println("Prueba 1:");
        g.cercanos(List.of(
                new Point("A", 0, 0),
                new Point("B", 1, 100),
                new Point("C", 2, 0)));

        System.out.println("Prueba 2:");
        g.cercanos(List.of(
                new Point("A", 0, 0),
                new Point("B", 3, 3),
                new Point("C", 1, 50),
                new Point("D", 50, 1)));

        List<Point> puntos = Arrays.asList(new Point(4d, 7d)
                , new Point(11d, 6d)
                , new Point(4d, 7d)
                , new Point(14d, 6d)
                , new Point(10d, 6d));
        List<Circle> circulos = Arrays.asList(
                new Circle("C1", 4d, 7d, 1d)
                , new Circle("C2", 11d, 6d, 3d)
                , new Circle("C3", 4d, 7d, 2d)
                , new Circle("C4", 14d, 6d, 2d)
                , new Circle("C5", 10d, 6d, 1d));

        System.out.println(circulosInternos(circulos));

//        generarAristas("C");

//        marcarConvexHull(g);

//        System.out.println("Triángulos válidos desde H:");
//        for (List<Point> t : g.trianguloValidos("H")) {
//            System.out.println(t.get(0).getName() + "-" + t.get(1).getName() + "-" + t.get(2).getName());
//        }
    }
}
