package com.bo.upb.algoritmica.geometry;

import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Line
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
public class Line { // ax + by + c = 0

    private String name;
    private Double a; // constante de x
    private Double b; // constante de y
    private Double c; // constante

    private Double m; // pendiente

    private Point p;
    private Point q;

    private boolean segment;

    public Line(Point p, Point q) {
        this.p = p;
        this.q = q;
        calculateConstants(p, q);
    }
    public Line(String name, Point p, Point q) {
        this.name = name;
        this.p = p;
        this.q = q;
        calculateConstants(p, q);
    }

    public void calculateConstants(Point p, Point q) {
        double x1 = p.getX();
        double y1 = p.getY();
        double x2 = q.getX();
        double y2 = q.getY();

        double deltaX = x2 - x1;
        double deltaY = y2 - y1;

        this.a = deltaY;
        this.b = -deltaX;
        this.c = (-deltaY * x1) + (deltaX * y1);
        //pendiente
        if (b.equals(0.0) || b.equals(-0.0)){
            m= Double.NaN; //para infinito, en realidad si existe
                            // el infinito pero no se usara en este caso
        }else if (a.equals(0.0) || a.equals(-0.0)){
            m=0.0;
        } else {
            this.m = -(a/b);
        }
    }

    public Line(Double a, Double b, Double c) {
        Double por1 = a < 0 ? -1d : 1d;
        this.a = a * por1;
        this.b = b * por1;
        this.c = c * por1;
        calcularPendiente();
    }

    public void setConstants(Double a, Double b, Double c) {
        Double por1 = a < 0 ? -1d : 1d;
        this.a = a * por1;
        this.b = b * por1;
        this.c = c * por1;
    }

    public Double calculateY(Double x) {
        //que pasa cuando b=0
        if (b.equals(0.0) || b.equals(-0.0)) {
            return Double.NaN;
        }
        return -(a*x+c)/b;
    }

    public Double calculateX(Double y) {
        //que pasa cuando a=0
        if (a.equals(0.0) || a.equals(-0.0)) {
            return Double.NaN;
        }
        return -(b*y+c)/a;
    }

    public Double getPendiente() {
        return m;
    }

    private void calcularPendiente(){
        //pendiente
        if (b.equals(0.0) || b.equals(-0.0)){
            m= Double.NaN; //para infinito, en realidad si existe
            // el infinito pero no se usara en este caso
        }else if (a.equals(0.0) || a.equals(-0.0)){
            m=0.0;
        } else {
            this.m = -(a/b);
        }
    }

    public Double getPendientePerpendicular() {
        if(m.equals(0.0) || m.equals(-0.0)) {
            return Double.NaN;
        } else if (m.equals(Double.NaN)) {
            return 0.0;
        }else {
            return -(1/m);}
    }

    public Line getRectaPerpendicular(Point p) {
        Double mp = getPendientePerpendicular();

        if (mp.equals(Double.NaN)) {
            return new Line(1d, 0d, -p.getX());

        } else {
            double a = mp;
            double b = -1d;
            double c = -mp * p.getX() + p.getY();
            return new Line(a, b, c);
        }
    }

    public List<Point> puntosEnRecta(List<Point> p){
        List<Point> listaPuntos=new ArrayList<>();
        for (int i = 0; i < p.size(); i++) {
            if(perteneceRecta(p.get(i))){
                listaPuntos.add(p.get(i));
            }
        }
        return listaPuntos;
    }

    //ojo tomar en cuenta que es Double talvez sea mejor
    //return Math.abs(operacion)<0.000001;
    public boolean perteneceRecta(Point p) {
        return Math.abs(a*p.getX()+b*p.getY()+c)==0;
    }


    @Override
    public String toString() {
        return "" +
                new BigDecimal(a).toPlainString() + "x" +
                " " + (b >= 0 ? "+" : "") + new BigDecimal(b).toPlainString() + "y" +
                " " + (c > 0 ? "+" : "") + new BigDecimal(c).toPlainString() +
                " = 0";
    }

    public static void main(String[] args) {
        Line l1 = new Line(new Point(8d, 1d), new Point(10d, 11d));
        Line l2 = new Line(new Point(5d, 1d), new Point(2d, 7d));
        System.out.println(l1);
        System.out.println(l2);

        Line h  = new Line(0d, -5d, 40d);                            // horizontal
        Line v  = new Line(6d, 0d, -42d);                            // vertical
        System.out.println(l1.getPendientePerpendicular()); // -0.2
        System.out.println(h.getPendientePerpendicular());  // NaN (vertical)
        System.out.println(v.getPendientePerpendicular());  // 0.0 (horizontal)
    }

}
