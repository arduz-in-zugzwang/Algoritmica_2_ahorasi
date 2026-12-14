package com.bo.upb.algoritmica.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * GeometryUtil
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GeometryUtil {
    private static final double EPS = 1e-9;

    private static boolean esCero(double v) {
        return Math.abs(v) < EPS;
    }

    /**
     * Intersección de dos rectas ax + by + c = 0.
     * Retorna null si son paralelas o coincidentes.
     */
    public static Point intersection(Line l1, Line l2) {
        double a1 = l1.getA(), b1 = l1.getB(), c1 = l1.getC();
        double a2 = l2.getA(), b2 = l2.getB(), c2 = l2.getC();

        double det = a1 * b2 - a2 * b1;
        if (esCero(det)) {
            // paralelas (sin intersección) o coincidentes (infinitos puntos)
            return null;
        }

        double x, y;
        if (esCero(b1)) {               // l1 vertical: x es fijo
            x = -c1 / a1;
            y = l2.calculateY(x);
        } else if (esCero(b2)) {        // l2 vertical: x es fijo
            x = -c2 / a2;
            y = l1.calculateY(x);
        } else {                        // caso general (incluye horizontales): Cramer
            x = (b1 * c2 - b2 * c1) / det;
            y = (a2 * c1 - a1 * c2) / det;
        }

        // + 0.0 convierte -0.0 en 0.0
        return new Point(x + 0.0, y + 0.0);
    }

    public static boolean sonCoincidentes(Line l1, Line l2) {
        return esCero(l1.getA() * l2.getB() - l2.getA() * l1.getB())
                && esCero(l1.getA() * l2.getC() - l2.getA() * l1.getC())
                && esCero(l1.getB() * l2.getC() - l2.getB() * l1.getC());
    }
/// -------------------distancias con puntos
    public static Double distancePoints(Point p, Point q) {
        return Math.abs(Math.sqrt(Math.pow(p.getX() - q.getX(), 2) + Math.pow(p.getY() - q.getY(), 2)));
    }
    public static Double distancePoints(Double x1, Double y1, Double x2, Double y2) {
        return Math.sqrt(Math.pow(Math.abs(x1 - x2), 2) + Math.pow(Math.abs(y1 - y2), 2));
    }

    public static Orientation3P getOrietation3P(Point p,Point q,Point r){
        Double val= (q.getY() - p.getY())*(r.getX()-q.getX())
                -(r.getY()-q.getY())*(q.getX()-p.getX());
        val = val.equals(-0.0) ? 0.0 : val;
        return val.equals(0.0) ? Orientation3P.COLLINEAR :
                (val >0 ? Orientation3P.CLOCKWISE : Orientation3P.COUNTER_CLOCKWISE);
    }

	// pointsSrt="[A|11.0|1.0, B|2.0|1.0, C|11.0|10.0, D|2.0|10.0, E|6.0|5.0]"
    public static List<Point> mapToPoints(String pointsSrt) {
        String nuevo= pointsSrt
                .replace('[',' ')
                .replace(']',' ').trim();

        List<String> separado = Arrays.stream(nuevo.split(",")).toList();
        List<Point> losPuntos= new ArrayList<>();
        for (String s : separado) {
            List<String> valores = new ArrayList<>(List.of(s.split("\\|")));
            Double enX = Double.valueOf(valores.get(1).trim());
            Double enY = Double.valueOf(valores.get(2).trim());
            Point aux = new Point(valores.get(0), enX, enY);
            losPuntos.add(aux);
            valores.clear();
        }
		return losPuntos;
    }
}
