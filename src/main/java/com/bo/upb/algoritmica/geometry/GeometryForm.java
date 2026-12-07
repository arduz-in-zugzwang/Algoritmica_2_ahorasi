package com.bo.upb.algoritmica.geometry;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * GeometryForm
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GeometryForm extends JFrame {

    private JPanel pnlMain;
    private JMenuBar menuBar = new JMenuBar(); // Window menu bar

    private int widthPoint = 4; // 4 8
    private int sizeGrid = 30; // 50 25

    private int originX = 200; // 200
    private int originY = 500; // 520

    List<Point> points = new ArrayList<>();
    
    public GeometryForm() throws HeadlessException {
        this.setTitle("Geometry");
        this.setContentPane(pnlMain);
        this.setVisible(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(850, 800);

        this.setJMenuBar(menuBar);
        JMenu jmOpciones = new JMenu("Figuras");
        menuBar.add(jmOpciones); // Add the file options

        JMenuItem jmEstaticPoints = new JMenuItem("Next Points Estaticos");
        jmOpciones.add(jmEstaticPoints);
//        JMenuItem jmRandomPoints = new JMenuItem("Random Points");
//        jmOpciones.add(jmRandomPoints);
        JMenuItem jmConvexHull = new JMenuItem("Convex Hull");
        jmOpciones.add(jmConvexHull);

        jmEstaticPoints.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                points.clear();
//                pointsHull.clear();
//
//                List<String> puntosEstaticosListStr = GenerationData.getPuntosEstaticos();
//                if (nroCaso < puntosEstaticosListStr.size()) {
//                    String pointsSrt = puntosEstaticosListStr.get(nroCaso);
//                    System.out.println(pointsSrt);
//                    nroCaso = (nroCaso + 1) % puntosEstaticosListStr.size();
//                    points = GeometryUtil.mapToPoints(pointsSrt);
//                }
//                repaint();
            }
        });

        jmConvexHull.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
            }
        });

//        points = GenerationData.generatePoints();
        repaint();
    }

    private int ajusteXForm(Double pointX, String name) {
        int x = pointX.intValue() * sizeGrid;
        x = originX + x;

        double decX = DoubleUtils.getParteDecimal1erDigito(pointX);
        if (decX > 0) {
            //System.out.println("x: " + x + " decX: " + pointX);
            x += (pointX < 0 ? -1 : 1) * decX * ((double) sizeGrid / 10d);
            //System.out.println(name + " +x: " + ((pointX < 0 ? -1 : 1) * decX * ((double)SIZE_BETWEEN_POINTS / 10)));
        }
        return x;
    }
    private int ajusteYForm(Double pointY, String name) {
        int y = pointY.intValue() * sizeGrid;
        y = originY - y;

        double decY = DoubleUtils.getParteDecimal1erDigito(pointY);
        if (decY > 0) {
            //System.out.println("y: " + y + " decY: " + pointY);
            y += (pointY > 0 ? -1 : 1) * decY * ((double) sizeGrid / 10d);
            //System.out.println(name + " +y: " + ((pointY < 0 ? -1 : 1) * decY * ((double)SIZE_BETWEEN_POINTS / 10)));
        }
        return y;
    }

    private void drawPoints(List<Point> points, Graphics2D g2d, Color color) {
        for (Point point : points) {
            drawPoint(point, g2d, color);
        }
    }
    private void drawPoint(Point point, Graphics2D g2d, Color color) {
        g2d.setColor(color); // color relleno
        g2d.setPaint(color); // color del borde

        int x = ajusteXForm(point.getX(), point.getName());
        int y = ajusteYForm(point.getY(), point.getName());

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f

        g2d.fillOval(x - (widthPoint / 2), y - (widthPoint / 2), widthPoint, widthPoint); // rellenando circulo
        g2d.drawOval(x - (widthPoint / 2), y - (widthPoint / 2), widthPoint, widthPoint); // dibujando circulo
        if (point.getName() != null)
            g2d.drawString(point.getName(), x + widthPoint + 2, y + widthPoint);
    }

    private void drawLine(Point p, Point q, Graphics2D g2d, Color color) {
        g2d.setColor(color);

        int x = ajusteXForm(p.getX(), p.getName());
        int y = ajusteYForm(p.getY(), p.getName());

        int x2 = ajusteXForm(q.getX(), q.getName());
        int y2 = ajusteYForm(q.getY(), q.getName());

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f
        g2d.drawLine(x, y, x2, y2);
    }

    public void drawPolygons(List<Point> points, Graphics2D g2d, Color color) {
        if (points.isEmpty())
            return;

        g2d.setColor(color);

        int[] pointX = new int[points.size()];
        int[] pointY = new int[points.size()];
        int i = 0;
        for (Point point : points) {
            pointX[i] = ajusteXForm(point.getX(), point.getName());
            pointY[i] = ajusteYForm(point.getY(), point.getName());
            i++;
        }

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f
        g2d.drawPolygon(pointX, pointY, points.size());
    }

    private void drawGrid(Graphics2D g2d) {
        //System.out.println("width: "+ getWidth() + ", height: " + getHeight());
        Stroke originalStroke = g2d.getStroke();

        // CUADRICULAS
        int nroX = (-1) * (originX / sizeGrid); // x menor negativo
        int x = originX - Math.abs(nroX) * sizeGrid;
        while (x < getWidth()) {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.drawLine(x, 0, x, getHeight()); // lineas verticales en eje x

            g2d.setColor(Color.BLACK);
            g2d.drawString(String.valueOf(nroX), x, originY + 15); // numeros para eje x
            x += sizeGrid;
            nroX++;
        }

        int nroY = (originY / sizeGrid); // y mayor positivo
        int y = originY - Math.abs(nroY) * sizeGrid;
        while (y < getHeight()) {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.drawLine(0, y, getWidth(), y);// lineas horizontales en eje y

            g2d.setColor(Color.BLACK);
            g2d.drawString(String.valueOf(nroY), originX - 15, y); // numeros para eje y
            y += sizeGrid;
            nroY--;
        }

        // EJES X, Y
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(originX, 0, originX, getHeight()); // Eje Y
        g2d.drawLine(0, originY, getWidth(), originY); // Eje X
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2d = (Graphics2D) pnlMain.getGraphics();

        drawDefaultFigures(g2d);

//        drawGrid(g2d);
//        drawPoints(points, g2d, Color.BLACK);
//        drawPolygons(pointsHull, g2d, Color.RED);
    }

    private void drawDefaultFigures(Graphics2D g2d) {
//        g2d.setStroke(new BasicStroke(2)); // ancho del borde

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f

        // circle
        g2d.setColor(Color.black);
        int width = 1; // 1 4 8
        g2d.fillOval(200, 50, width, width); // rellenando circulo
        g2d.drawOval(200, 50, width, width); // dibujando circulo

        g2d.drawOval(0, 0, 200, 200); // dibujando circulo

        // text
        g2d.setColor(Color.red);
        g2d.drawString("A", 200, 50);
        //g2d.drawString("A", 200 + width + 2, 50);

        // line
        g2d.setColor(Color.blue);
        g2d.drawLine(200, 150, 400, 300);

        // polygone
        int[] valuesX = {200, 400, 500, 300};
        int[] valuesY = {500, 600, 400, 420};
        g2d.setColor(Color.orange);
        g2d.drawPolygon(valuesX, valuesY, valuesX.length);
    }
	
    public static void main(String[] args) {
        GeometryForm form = new GeometryForm();
    }
}
