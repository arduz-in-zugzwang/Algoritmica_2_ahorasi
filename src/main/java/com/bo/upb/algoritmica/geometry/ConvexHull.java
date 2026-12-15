package com.bo.upb.algoritmica.geometry;

import java.util.ArrayList;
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

    public static void main(String[] args) {
        List<Point> points= GenerationData.generatePoints();
        List<Point> convexHull= ConvexHull.jarvis(points);
        convexHull.forEach(p -> System.out.print(p.getName() + " "));
    }
}
