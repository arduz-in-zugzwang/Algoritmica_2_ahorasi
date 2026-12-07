package com.bo.upb.algoritmica.geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * GeometryUtil
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GeometryUtil {

    public static Double distancePoints(Point p, Point q) {
        return Math.abs(Math.sqrt(Math.pow(p.getX() - q.getX(), 2) + Math.pow(p.getY() - q.getY(), 2)));
    }
    public static Double distancePoints(Double x1, Double y1, Double x2, Double y2) {
        return Math.sqrt(Math.pow(Math.abs(x1 - x2), 2) + Math.pow(Math.abs(y1 - y2), 2));
    }

	// pointsSrt="[A|11.0|1.0, B|2.0|1.0, C|11.0|10.0, D|2.0|10.0, E|6.0|5.0]"
    public static List<Point> mapToPoints(String pointsSrt) {
        //implementar
		return new ArrayList<>();
    }
}
