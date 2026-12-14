package com.bo.upb.algoritmica.geometry;

import lombok.Data;

/**
 * Circle
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
public class Circle {
    private String name;
    private Double centerX;
    private Double centerY;
    private Double radius;
    //me puedo hacer otros contructores si yo quiero

    public Circle(Point center, Double radius) {
        this.centerX = center.getX();
        this.centerY = center.getY();
        this.radius = radius;
    }
    public Circle(Double centerX, Double centerY, Double radius) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }
    public Circle(String name, Double centerX, Double centerY, Double radius) {
        this.name = name;
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }
}
