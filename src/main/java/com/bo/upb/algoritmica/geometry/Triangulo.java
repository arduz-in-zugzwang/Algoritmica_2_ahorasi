package com.bo.upb.algoritmica.geometry;

import java.util.ArrayList;
import java.util.List;

public class Triangulo {
    public static double[] obtenerExtremos(List<Point> points) {
        double minX = points.getFirst().getX(), maxX = minX;
        double minY = points.getFirst().getY(), maxY = minY;
        for (Point p : points) {
            minX = Math.min(minX, p.getX());
            maxX = Math.max(maxX, p.getX());
            minY = Math.min(minY, p.getY());
            maxY = Math.max(maxY, p.getY());
        }
        return new double[]{minX, maxX, minY, maxY};
    }

    // Devuelve los 3 vértices en sentido antihorario: base izq, base der, punta
    public static List<Point> getTriangulo(List<Point> points) {
        return getTriangulo(points, 1.5, 0.5);
    }

    // s: pendiente de los lados, margen: separación mínima de los puntos
    public static List<Point> getTriangulo(List<Point> points, double s, double margen) {
        double minY = Double.MAX_VALUE;
        double c = Double.MAX_VALUE;   // lado izquierdo:  x - y/s = c
        double d = -Double.MAX_VALUE;  // lado derecho:    x + y/s = d

        for (Point p : points) {
            minY = Math.min(minY, p.getY());
            c = Math.min(c, p.getX() - p.getY() / s);
            d = Math.max(d, p.getX() + p.getY() / s);
        }

        double y0 = minY - margen;
        c -= margen;
        d += margen;

        List<Point> vertices = new ArrayList<>();
        vertices.add(new Point("T1", c + y0 / s, y0));            // base izquierda
        vertices.add(new Point("T2", d - y0 / s, y0));            // base derecha
        vertices.add(new Point("T3", (c + d) / 2, s * (d - c) / 2)); // punta
        return vertices;
    }

    // Une cada vértice con el siguiente y el último con el primero
    public static List<Line> lineasDePoligono(List<Point> vertices) {
        List<Line> lineas = new ArrayList<>();
        for (int i = 0; i < vertices.size(); i++) {
            Point a = vertices.get(i);
            Point b = vertices.get((i + 1) % vertices.size());
            lineas.add(new Line(a, b));
        }
        return lineas;
    }

    // Un punto está dentro si no queda a la derecha (CLOCKWISE) de ningún lado,
    // recorriendo el triángulo en sentido antihorario
    public static boolean contiene(List<Point> t, Point p) {
        for (int i = 0; i < 3; i++) {
            Point a = t.get(i);
            Point b = t.get((i + 1) % 3);
            if (GeometryUtil.getOrietation3P(a, b, p) == Orientation3P.CLOCKWISE)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        // prueba con generatePoints
        List<Point> points = GenerationData.generatePoints();
        List<Point> t = getTriangulo(points);
        t.forEach(p -> System.out.println(p.getName() + ": " + p.getX() + ", " + p.getY()));

        // prueba con todos los casos estáticos
        List<String> casos = GenerationData.getPuntosEstaticos();
        for (int i = 0; i < casos.size(); i++) {
            List<Point> pts = GeometryUtil.mapToPoints(casos.get(i));
            List<Point> tri = getTriangulo(pts);
            boolean ok = pts.stream().allMatch(p -> contiene(tri, p));
            System.out.println("Caso " + i + ": " + (ok ? "OK" : "FALLA"));
        }
    }
}
