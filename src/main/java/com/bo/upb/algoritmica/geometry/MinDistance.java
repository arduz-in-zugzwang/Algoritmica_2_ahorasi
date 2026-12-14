package com.bo.upb.algoritmica.geometry;

import java.util.Comparator;
import java.util.List;

public class MinDistance {

    public static Double minDistance(List<Point> points){
        //ordenar respecto a x
        points= points.stream().sorted(Comparator.comparing(Point::getX)).toList();
        return minDistance(points,0, points.size());
    }

    //pi incluyente | pf excluyente -- (la cantidad de puntos a tomar)
    private static Double minDistance(List<Point> points, int pi, int pf){
        if (pf - pi == 3) {
            Double d1=GeometryUtil.distancePoints(points.get(pi), points.get(pi+1));
            Double d2=GeometryUtil.distancePoints(points.get(pi), points.get(pi+2));
            Double d3=GeometryUtil.distancePoints(points.get(pi+1), points.get(pi+2));
            return Math.min(Math.min(d1,d2),d3);
        } else if (pf - pi == 2) {
            return GeometryUtil.distancePoints(points.get(pi), points.get(pi+1));
        }
        //mitad del rango
        int half = (pi + pf)/2;
        Double dLeft= minDistance(points,pi,half);
        Double dRight= minDistance(points,half,pf);

        Double d= Math.min(dLeft,dRight);
        //la distancia entre los puntos que tengo en la coordenada x
        Double halfX= points.get(half).getX();
        List<Point> pointsStrip = points.stream()
                .filter(p -> Math.abs(p.getX() - halfX) < d).toList();
        return distanceStrip(pointsStrip,d);
    }

    //le pasamos el valor minimo que tenemos hasta ahora
    public static Double distanceStrip(List<Point> points, Double dStrip){
        points= points.stream()
                .sorted(Comparator.comparing(Point::getY)).toList();
        for (int i = 0; i < points.size() -1; i++) {
            //agarrar los sgtes 5 puntos
            int limite= i+5;
            for (int j = i+1; j < points.size() -1 ; j++) {
                Double difY = Math.abs(points.get(j).getY() - points.get(i).getY());
                if (difY < dStrip) {
                    Double d = GeometryUtil.distancePoints(points.get(i), points.get(j));
                    dStrip= Math.min(dStrip,d);
                }
            }
        }
        return dStrip;
    }
}
