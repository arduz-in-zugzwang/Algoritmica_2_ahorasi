package com.bo.upb.algoritmica.geometry;

//import com.bo.upb.algoritmica.geometry.graph.Edge;
import lombok.Data;

import java.util.Objects;

/**
 * PointK
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
public class Point {
    private String name;
    private Double x;
    private Double y;
    private boolean checked;

    public Point(Double x, Double y) {
        this.x = x;
        this.y = y;
    }
    public Point(String name, Double x, Double y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public Point(String name, Integer x, Integer y) {
        this.name = name;
        this.x = x.doubleValue();
        this.y = y.doubleValue();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Objects.equals(name, point.name) && Objects.equals(x, point.x) && Objects.equals(y, point.y);
    }

    public boolean equalsXY(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Objects.equals(x, point.x) && Objects.equals(y, point.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, x, y);
    }

    @Override
    public String toString() {
        return "Point{" +
                (name != null ? "name='" + name + '\'' + ", " : "") +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
