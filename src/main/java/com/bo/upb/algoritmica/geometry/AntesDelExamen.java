package com.bo.upb.algoritmica.geometry;

import com.bo.upb.algoritmica.geometry.graph.GraphPoints;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import static com.bo.upb.algoritmica.geometry.GeometryUtil.distancePoints;


public class AntesDelExamen {
    public static List<Point> pointsInter(List<Line> lines){
        List<Point> puntos= new ArrayList<>();
        for(int i=0;i<= lines.size()-1;i++){
            for (int j = i+1; j < lines.size() ; j++) {
                Point intersectado = getInterseccion(lines.get(i), lines.get(j));
                if (intersectado == null){
                    continue;
                } else {
                    puntos.add(intersectado);
                }
            }
        }
        return puntos;
    }

    private static boolean estaEntreExtremos(double x, double y, Point p1, Point p2) {
        return x >= Math.min(p1.getX(), p2.getX())
                && x <= Math.max(p1.getX(), p2.getX())
                && y >= Math.min(p1.getY(), p2.getY())
                && y <= Math.max(p1.getY(), p2.getY());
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
        if (!estaEntreExtremos(x, y, l1.getP(), l1.getQ())
                || !estaEntreExtremos(x, y, l2.getP(), l2.getQ())) {
            return null;
        }

        return new Point(x, y);
    }

    public static String izqder(Line line, Point p){
        double enX= line.calculateX(p.getY());
        double compararX= p.getX();
        if (enX > compararX) {
            return p.getName()+" es izquierda";
        } else if (enX == compararX){
            return p.getName()+" esta sobre la recta";
        } else if (Double.isNaN(enX)){
            return p.getName()+" no se puede comparar pq es vertical";
        } else {
            return p.getName()+" es derecha";
        }
    }

    public static boolean circulosInter(Circle c1, Circle c2){
        double radio1= c1.getRadius();
        double radio2= c2.getRadius();
        double distanciaRadios = distancePoints(new Point(c1.getCenterX(),c1.getCenterY())
                ,new Point(c2.getCenterX(),c2.getCenterY()));

        if (distanciaRadios + radio2 < radio1 || distanciaRadios + radio1 < radio2) {
            return false;
        }

        if (c1.equals(c2)) return true;
        //cuando los 2 tienen el mismo centro
        if (Objects.equals(c1.getCenterX(), c2.getCenterX()) && Objects.equals(c1.getCenterY(), c2.getCenterY())){
            return radio1 == radio2;
        }

        if(radio1+radio2 >= distanciaRadios){
            return true;
        }

        if (distanciaRadios + radio2 == radio1 || distanciaRadios + radio1 == radio2) {
            return true;
        }

        return false;
    }

    public static List<Point> cruces(List<Line> segmentos) {

        List<Point> chocan = new ArrayList<>();

        for (int i = 0; i < segmentos.size() - 1; i++) {
            Line l1 = segmentos.get(i);

            for (int j = i + 1; j < segmentos.size(); j++) {
                Line l2 = segmentos.get(j);

                Point intersectado = GeometryUtil.intersection(l1, l2);

                // Caso de extremos compartidos en rectas colineales
                if (intersectado == null) {

                    if (l1.getP().equalsXY(l2.getP()) ||
                            l1.getP().equalsXY(l2.getQ())) {

                        intersectado = l1.getP();

                    } else if (l1.getQ().equalsXY(l2.getP()) ||
                            l1.getQ().equalsXY(l2.getQ())) {

                        intersectado = l1.getQ();
                    }
                }

                // Si definitivamente no existe intersección
                if (intersectado == null) continue;

                // Verificar que pertenezca a ambos segmentos
                if (l1.estaEnRangoSegmento(intersectado.getX(),
                        intersectado.getY())
                        &&
                        l2.estaEnRangoSegmento(intersectado.getX(),
                                intersectado.getY())) {

                    // Verificar que no esté repetido
                    if (!contienePunto(chocan, intersectado)) {
                        chocan.add(new Point(intersectado.getX(),
                                intersectado.getY()));
                    }
                }
            }
        }

        // Ordenar por X y luego por Y
        chocan.sort(Comparator.comparing(Point::getX)
                .thenComparing(Point::getY));

        return chocan;
    }

    public static boolean contienePunto(List<Point> puntos, Point p) {

        for (Point punto : puntos) {
            if (punto.equalsXY(p)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Line l1 = new Line(new Point(8d, 1d), new Point(10d, 11d));
        Line l2 = new Line(new Point(5d, 1d), new Point(2d, 7d));
        Line l3 = new Line(new Point(0d, 6d), new Point(12d, 6d));

//// Caso 1. Tus dos segmentos no se cruzan.
//// Esperado: []
//        System.out.println(pointsInter(List.of(l1, l2)));
//
//// Caso 2. La horizontal l3 cruza los dos segmentos.
//// Esperado: (9, 6) y (2.5, 6), en cualquier orden.
//        System.out.println(pointsInter(List.of(l1, l2, l3)));
//
//// Caso 3. Dos segmentos se tocan justo en un extremo.
//// Esperado: (10, 11)
//        Line l4 = new Line(new Point(10d, 11d), new Point(14d, 11d));
//        System.out.println(pointsInter(List.of(l1, l4)));
//
//// Caso 4. Las rectas se cruzarían en (9, 6) al extenderlas.
//// La horizontal termina en x = 7, así que el cruce queda fuera.
//// Esperado: []
//        Line l5 = new Line(new Point(0d, 6d), new Point(7d, 6d));
//        System.out.println(pointsInter(List.of(l1, l5)));
//        Line recta = new Line(1d, 0d, -2d);
//
//        System.out.println(izqder(recta, new Point(0d, 3d))); // Izquierda
//        System.out.println(izqder(recta, new Point(4d, 3d))); // Derecha
//        System.out.println(izqder(recta, new Point(2d, 3d))); // Sobre la recta
        Circle c1 = new Circle("A", 0.0, 0.0, 5.0);

        // Caso 1: Se intersectan en dos puntos
        Circle c2 = new Circle("B", 6.0, 0.0, 5.0);
        System.out.println(circulosInter(c1, c2)); // true

        // Caso 2: Tangentes exteriormente
        Circle c3 = new Circle("C", 10.0, 0.0, 5.0);
        System.out.println(circulosInter(c1, c3)); // true

        // Caso 3: Circunferencias separadas
        Circle c4 = new Circle("D", 12.0, 0.0, 5.0);
        System.out.println(circulosInter(c1, c4)); // false

        // Caso 4: Una dentro de otra sin tocarse
        Circle c5 = new Circle("E", 1.0, 0.0, 2.0);
        System.out.println(circulosInter(c1, c5)); // false

        // Caso 5: Tangentes interiormente
        Circle c6 = new Circle("F", 3.0, 0.0, 2.0);
        System.out.println(circulosInter(c1, c6)); // true

        // Caso 6: Circunferencias coincidentes
        Circle c7 = new Circle("G", 0.0, 0.0, 5.0);
        System.out.println(circulosInter(c1, c7)); // true

        // Caso 7: Mismo centro, diferente radio
        Circle c8 = new Circle("H", 0.0, 0.0, 3.0);
        System.out.println(circulosInter(c1, c8)); // false

            // Caso 1: Tres segmentos concurrentes
            List<Line> caso1 = List.of(
                    new Line(new Point(0d, 0d), new Point(4d, 4d), true),
                    new Line(new Point(0d, 4d), new Point(4d, 0d), true),
                    new Line(new Point(2d, -1d), new Point(2d, 5d), true)
            );

            System.out.println(cruces(caso1));
            // Esperado: [(2,2)]


            // Caso 2: Extremos compartidos y contacto en T
            List<Line> caso2 = List.of(
                    new Line(new Point(0d, 0d), new Point(2d, 0d), true),
                    new Line(new Point(2d, 0d), new Point(5d, 0d), true),
                    new Line(new Point(1d, -1d), new Point(1d, 1d), true)
            );

            System.out.println(cruces(caso2));
            // Esperado: [(1,0),(2,0)]


            // Caso 3: Intersección con coordenadas decimales
            List<Line> caso3 = List.of(
                    new Line(new Point(0d, 0d), new Point(1d, 1d), true),
                    new Line(new Point(0d, 1d), new Point(1d, 0d), true)
            );

            System.out.println(cruces(caso3));
            // Esperado: [(0.5,0.5)]


            // Caso 4: Segmentos colineales separados
            List<Line> caso4 = List.of(
                    new Line(new Point(0d, 0d), new Point(1d, 0d), true),
                    new Line(new Point(2d, 0d), new Point(3d, 0d), true)
            );

            System.out.println(cruces(caso4));
            // Esperado: []


            // Caso 5: Varias intersecciones ordenadas
            List<Line> caso5 = List.of(
                    new Line(new Point(2d, 0d), new Point(2d, 4d), true),
                    new Line(new Point(0d, 3d), new Point(5d, 3d), true),
                    new Line(new Point(0d, 1d), new Point(5d, 1d), true)
            );

            System.out.println(cruces(caso5));
            // Esperado: [(2,1),(2,3)]


            // Caso 6: Lista vacía
            System.out.println(cruces(new ArrayList<>()));
            // Esperado: []

    }
}
