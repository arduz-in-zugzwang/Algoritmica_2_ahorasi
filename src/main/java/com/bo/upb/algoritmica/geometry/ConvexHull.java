package com.bo.upb.algoritmica.geometry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ConvexHull {
    public static List<Point> jarvis(List<Point> points){
        int posMinY = 0;
        for (int i = 1; i < points.size(); i++) {
            if (points.get(i).getY() < points.get(posMinY).getY()){
                posMinY =i;
            }
        }
        System.out.println("posMinY: "+posMinY);
        int p = posMinY;
        int r= (p+1) % points.size();
        List<Point> result = new ArrayList<>();
        result.add(points.get(p));

        do {
            for (int i = 0; i < points.size(); i++) {
                if (i==p || i==r) continue;
                Orientation3P o3p = GeometryUtil
                        .getOrietation3P(points.get(p), points.get(i),
                                points.get(r));
                if (o3p == Orientation3P.COUNTER_CLOCKWISE || o3p == Orientation3P.COLLINEAR){
                    r=i;
                }
            }
            result.add(points.get(r));
            points.get(r).setChecked(true);
            p=r;
            r= (p+1) % points.size();
        } while (p!= posMinY);

        return result;
    }

    private static void swap(List<Point> points, Point i, Point j) {
        Point aux = i;
        i = j;
        j = aux;
    }

    public static List<Point> grahamScan(List<Point> points){
        int posMinY = 0;
        for (int i = 1; i < points.size(); i++) {
            if (points.get(i).getY() < points.get(posMinY).getY()){
                posMinY =i;
            }
        }
        Point inicio = points.get(posMinY);

        List<Point> ordenados = new ArrayList<>(points);
        ordenados.remove(inicio);
        for (Point p : ordenados) {
            double rad = GeometryUtil.calcularAngulos(inicio,p);
            p.setAngle(rad);
        }
        inicio.setAngle(0.0);

        ordenados.sort(Comparator.comparing(Point::getAngle)
                .thenComparing(p -> GeometryUtil.distancePoints(inicio, p)));
        ordenados.add(0, inicio);


        List<Point> paraApilar= new ArrayList<>();

        for (int i = 0; i < ordenados.size(); i++) {
            ordenados.get(i).setName(i+"");
        }

        for (Point r : ordenados) {
            while (paraApilar.size() >= 2) {
                int ultimo = paraApilar.size() - 1;
                Point p = paraApilar.get(ultimo - 1);
                Point q = paraApilar.get(ultimo);

                Orientation3P o3p = GeometryUtil.getOrietation3P(p, q, r);

                if (o3p == Orientation3P.COUNTER_CLOCKWISE) {
                    break;
                }

                paraApilar.remove(ultimo);
            }

            paraApilar.add(r);
        }

        return paraApilar;
    }

    public static void main(String[] args) {
        List<Point> points= GenerationData.generatePoints();
//        List<Point> convexHull= ConvexHull.jarvis(points);
//        convexHull.forEach(p -> System.out.print(p.getName() + " "));
        List<Point> angulos = grahamScan(points);
        System.out.println(angulos);
    }
}
