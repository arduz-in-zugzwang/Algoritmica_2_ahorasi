package com.bo.upb.algoritmica.geometry;

import com.bo.upb.algoritmica.geometry.graph.Edge;
import com.bo.upb.algoritmica.geometry.graph.GraphPoints;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static com.bo.upb.algoritmica.geometry.ConvexHull.jarvis;
import static com.bo.upb.algoritmica.geometry.GeometryUtil.mapToPoints;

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
    //escala
    private int sizeGrid = 30; // 50 25

    /// --------------coordenadas para el origen en el plano cartesiano
    private int originX = 200; // 200
    private int originY = 500; // 520

    List<Line> lines= new ArrayList<>();
    List<Point> intersections = new ArrayList<>();

    /// esto se pinta por default
    /// para la tarea hacer un points2 para pintar los puntos
    List<Point> points = new ArrayList<>();

    List<Point> pointsHull= new ArrayList<>(); //jarvis
    int nroCaso=0;

    List<String> pointsStr = GenerationData.getPuntosEstaticos();
    int posNextPoints = -1;

    private Point interseccion;
    private List<Line> linesInterseccion = new ArrayList<>();

    private List<Line> lineasPerpendiculares=new ArrayList<>();

    List<String> pointsEstaticos= GenerationData.getPuntosEstaticos();
    int indexPointsEstaticos=0;

    //preexamen
    List<Point> puntos = Arrays.asList(new Point(4d, 7d)
            , new Point(11d, 6d)
            , new Point(4d, 7d)
            , new Point(14d, 6d)
            , new Point(10d, 6d));
    List<Circle> circulos = Arrays.asList(
            new Circle("C1", 4d, 7d, 1d)
            , new Circle("C2", 11d, 6d, 5d)
            , new Circle("C3", 4d, 7d, 2d)
            , new Circle("C4", 14d, 6d, 2d)
            , new Circle("C5", 10d, 6d, 1d));

    //practica
    List<Point> pointsEnRecta = new ArrayList<>();

    /// TODO para el triangulo
    List<Point> pointsTriangulo = new ArrayList<>();
    List<Line> lineasTriangulo = new ArrayList<>();

    List<Circle> circles= new ArrayList<>();

    GraphPoints grafo= GenerationData.generateGrafo();

    GraphPoints graph=GenerationData.generateGrafo();

    List<List<Line>> escenarios= GenerationData.getLineas();

    private List<Line> ladosTriangulo = new ArrayList<>();
    private List<Line> lineasCentro = new ArrayList<>();
    private int nroTriangulo = 0;

    public GeometryForm() throws HeadlessException {
        this.setTitle("Geometry");
        this.setContentPane(pnlMain);
        this.setVisible(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(850, 800);

///-----------------------las opciones de los menus
        this.setJMenuBar(menuBar);
        JMenu jmOpciones = new JMenu("Figuras");
        menuBar.add(jmOpciones); // Add the file options

        JMenuItem jmEstaticPoints = new JMenuItem("Next Points Estaticos");
        jmOpciones.add(jmEstaticPoints);
//        JMenuItem jmRandomPoints = new JMenuItem("Random Points");
//        jmOpciones.add(jmRandomPoints);
        JMenuItem jmConvexHull = new JMenuItem("Convex Hull");
        jmOpciones.add(jmConvexHull);

        JMenuItem jmpuntosEnRecta = new JMenuItem("Puntos en Recta");
        jmOpciones.add(jmpuntosEnRecta);

        /// todo para el triangulo
        JMenuItem jmTriangulo = new JMenuItem("Triangulo");
        jmOpciones.add(jmTriangulo);

        JMenuItem jmTarea1 = new JMenuItem("Tarea 1");
        jmOpciones.add(jmTarea1);

        JMenuItem jmNextPoints = new JMenuItem("=>");

        JMenuItem jmCirculos = new JMenuItem("Encontrar Circulos");
        jmOpciones.add(jmCirculos);

        jmCirculos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                points.clear();
                pointsHull.clear();
                pointsTriangulo.clear();
                lineasTriangulo.clear();
                pointsEnRecta.clear();

                JOptionPane.showMessageDialog(null,  GraphPoints.circulosInternos(circulos));

                repaint();
            }
        });

        JMenuItem jmInterseccionP = new JMenuItem("Intersección triangulos");
        jmOpciones.add(jmInterseccionP);

        jmInterseccionP.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                points.clear();
                pointsHull.clear();
                pointsTriangulo.clear();
                lineasTriangulo.clear();
                pointsEnRecta.clear();

                List<List<Line>> escenarios = GenerationData.getLineas();
                ladosTriangulo = escenarios.get(nroTriangulo);
                lineasCentro = GraphPoints.perpendicularesInterEsteSi(ladosTriangulo);
                nroTriangulo = (nroTriangulo + 1) % escenarios.size();

                repaint();
            }
        });

        JMenuItem jmDelaunay = new JMenuItem("Delaunay");
        jmOpciones.add(jmDelaunay);

        jmDelaunay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                graph.insertarAristasEspecial("H");
                //System.out.println(graph.estaDentroDeCirculo("H", "J", "K"));
                System.out.println(graph.estaDentroDeCirculo("H", "A", "K"));
                repaint();
            }
        });
//        jmOpciones.add(jmNextPoints);
        menuBar.add(jmNextPoints);

        jmEstaticPoints.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                points.clear();
                pointsHull.clear();
                // TODO para el triangulo
                pointsTriangulo.clear();
                lineasTriangulo.clear();
                //-------
                pointsEnRecta.clear();

                List<String> puntosEstaticosListStr = GenerationData.getPuntosEstaticos();
                if (nroCaso < puntosEstaticosListStr.size()) {
                    String pointsSrt = puntosEstaticosListStr.get(nroCaso);
                    System.out.println(pointsSrt);
                    nroCaso = (nroCaso + 1) % puntosEstaticosListStr.size();
                    points = GeometryUtil.mapToPoints(pointsSrt);
                }
                repaint();
            }
        });

        jmConvexHull.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (points.size() < 3) {
                    JOptionPane.showMessageDialog(GeometryForm.this,
                            "Se necesitan al menos 3 puntos para calcular el Convex Hull.",
                            "Puntos insuficientes", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pointsHull = jarvis(points);
                repaint();
            }
        });

        /// no me sirvio xd
        jmNextPoints.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                posNextPoints = (posNextPoints + 1) % pointsStr.size();
                points = GeometryUtil.mapToPoints(pointsStr.get(posNextPoints));
                pointsHull.clear();
                // TODO para el triangulo
                pointsTriangulo.clear();
                lineasTriangulo.clear();
                //-----------
                pointsEnRecta.clear();
                repaint();
            }
        });

        // TODO para el triangulo
        jmTriangulo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (points.isEmpty()) {
                    JOptionPane.showMessageDialog(GeometryForm.this,
                            "Primero genera los puntos.",
                            "Sin puntos", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pointsTriangulo = Triangulo.getTriangulo(points);
                lineasTriangulo = Triangulo.lineasDePoligono(pointsTriangulo);
                repaint();
            }
        });

        jmpuntosEnRecta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (points.size() < 2) {
                    return;
                }
                Line line = new Line(points.get(0), points.get(1));
                pointsEnRecta = line.puntosEnRecta(points);
                repaint();
            }
        });

        jmTarea1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                graph.insertarAristasEspecial("H");
                //System.out.println(graph.estaDentroDeCirculo("H", "J", "K"));
                System.out.println(graph.estaDentroDeCirculo("H", "A", "K"));
                repaint();
            }
        });

        jmDelaunay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                graph.insertarAristasEspecial("H");
                //System.out.println(graph.estaDentroDeCirculo("H", "J", "K"));
                System.out.println(graph.estaDentroDeCirculo("H", "A", "K"));
                repaint();
            }
        });

        points = GenerationData.generatePoints();
//        Double minDistance = MinDistance.minDistance(points);
//        System.out.println("minDistance: "+ minDistance);
//        pointsHull= jarvis(points);
        Line l1 = new Line(new Point(8d, 1d), new Point(10d, 11d));
        lines.add(l1);
        Line l2 = new Line(new Point(5d, 1d), new Point(2d, 7d));
        lines.add(l2);
        Line l3 = new Line(7d, -5d, 2d);
        lines.add(l3);
        Line l4 = new Line(0d, -5d, 40d);
        lines.add(l4);
        Line l5 = new Line(6d, 0d, -42d);
        lines.add(l5);

        int[] extremosXY = getExtremosXY();
        System.out.println(Arrays.toString(extremosXY));

        //        List<Line> lista= obtenerListaRectaPerpe(l4);
//        for (Line line : lista) {
//            lineasPerpendiculares.add(line);
//        }

//        linesInterseccion.add(l4);
//        linesInterseccion.add(l5);

//        interseccion = getInterseccion(l4, l5);

//        Double minDistancia= MnDistance.minDistancia(points);
//        System.out.println("Distancia minima: "+ minDistancia);

        lineasPerpendiculares.add(l4);
        lineasPerpendiculares.add(getRectaPerpeUnRandomPunto(l4));
//        List<Line> triangulo= lineasdelTRiangulo(pointsTriangulo);

        Circle c = new Circle(6d, 6d, 4d);
        circles.add(c);

        grafo.enlazarConMarcados("G");
//        graph = GenerationData.generateGrafo();

        repaint();
    }

    public void drawGraph(GraphPoints graph, Graphics2D g2d, Color colorPoints, Color colorEdges) {
        for (Point p : graph.getPoints()) {
            for (Edge edge : p.getEdges()) {
                drawLine(edge.getSource(), edge.getTarget(), g2d, edge.isChecked() ? Color.RED : colorEdges);
            }
        }

        drawPoints(graph.getPoints(), g2d, colorPoints);
    }

    private List<Point> obtener5Randoms(Line l1) {
        List<Point> puntos = new ArrayList<>();
        Random random = new Random();
        Point p = l1.getP();
        Point q = l1.getQ();
        if (p == null || q == null) {
            int[] extremosXY = getExtremosXY();

            if (l1.getPendiente().equals(Double.NaN)) {
                //recta vertical.
                double y1 = extremosXY[2];
                double y2 = extremosXY[3];
                double x1 = l1.calculateX(y1);
                double x2 = l1.calculateX(y2);

                p = new Point(x1, y1);
                q = new Point(x2, y2);

            } else {
                // horizontal
                double x1 = extremosXY[0];
                double x2 = extremosXY[1];
                double y1 = l1.calculateY(x1);
                double y2 = l1.calculateY(x2);

                p = new Point(x1, y1);
                q = new Point(x2, y2);
            }
        }
        for (int i = 0; i < 5; i++) {
            double t = random.nextDouble();
            double x = p.getX() + t * (q.getX() - p.getX());
            double y = p.getY() + t * (q.getY() - p.getY());

            puntos.add(new Point(x, y));
        }
        return puntos;
    }

    private void drawInterseccion(Graphics2D g2d) {

        if (interseccion != null) {

            int x = ajusteXForm(
                    interseccion.getX(),
                    interseccion.getName()
            );

            int y = ajusteYForm(
                    interseccion.getY(),
                    interseccion.getName()
            );

            g2d.setColor(Color.RED);

            g2d.fillOval(x - 5, y - 5, 10, 10);

//            g2d.drawString(
//                    "(" + interseccion.getX() + ", "
//                            + interseccion.getY() + ")",
//                    x + 10,
//                    y - 10
//            );
        }
    }

    private int ajusteXForm(Double pointX, String name) {
        int x = pointX.intValue() * sizeGrid;
        //para decir que empiece desde el x definido y no el x de la esquina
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
            drawPoint(point, g2d, point.isChecked()? Color.RED : color);
        }
    }
    private void drawPoint(Point point, Graphics2D g2d, Color color) {
        g2d.setColor(color); // color relleno
        g2d.setPaint(color); // color del borde

        int x = ajusteXForm(point.getX(), point.getName());
        int y = ajusteYForm(point.getY(), point.getName());

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f

///-----------ajuste del pintado
        g2d.fillOval(x - (widthPoint / 2), y - (widthPoint / 2), widthPoint, widthPoint); // rellenando circulo
        g2d.drawOval(x - (widthPoint / 2), y - (widthPoint / 2), widthPoint, widthPoint); // dibujando circulo
        if (point.getName() != null)
            g2d.drawString(point.getName(), x + widthPoint + 2, y + widthPoint);
    }

    private void drawLines(List<Line> lines, Graphics2D g2d, Color color) {
        int[] extremosXY = getExtremosXY();
        for (Line line : lines) {
            if (line.getP() != null && line.getQ() != null) {
                drawLine(line.getP(), line.getQ(), g2d, color);
            } else if (line.getP() == null && line.getQ() == null) {
                if (line.getPendiente().equals(Double.NaN)) { // recta vertical
                    System.out.println("recta vertical");
                    Double y1 = (double) extremosXY[2];
                    Double x1 = line.calculateX(y1);
                    Double y2 = (double) extremosXY[3];
                    Double x2 = line.calculateX(y2);
                    drawLine(new Point(x1, y1), new Point(x2, y2), g2d, color);
                } else { // recta horizontal y recta valida
                    Double x1 = (double) extremosXY[0];
                    Double y1 = line.calculateY(x1);
                    Double x2 = (double) extremosXY[1];
                    Double y2 = line.calculateY(x2);
                    drawLine(new Point(x1, y1), new Point(x2, y2), g2d, color);
                }
            }
        }
    }

//    private void drawLine(Line line, Graphics2D g2d, Color color) {
//        drawLine();
//    }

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
        //llevas los puntos a un arreglo
        for (Point point : points) {
            pointX[i] = ajusteXForm(point.getX(), point.getName());
            pointY[i] = ajusteYForm(point.getY(), point.getName());
            i++;
        }

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f
        g2d.drawPolygon(pointX, pointY, points.size());
    }

    public void drawCircles(List<Circle> circles, Graphics2D g2d, Color color){
        for (Circle circle : circles) {
            drawCircle(circle,g2d,color);
        }
    }

    public void drawCircle(Circle circle, Graphics2D g2d, Color color){
        int x = ajusteXForm(circle.getCenterX(), "");
        x= (int) (x-(circle.getRadius() * sizeGrid));
        int y = ajusteYForm(circle.getCenterY(),"" );
        y= (int) (y-(circle.getRadius() * sizeGrid));
        Double width= (circle.getRadius() * 2)*sizeGrid;

        //los puntos de x y y se refiere a la grafica, no al plano cartesiano
        g2d.drawOval(x, y, width.intValue(), width.intValue());
        g2d.setColor(color);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(originX, 0, originX, getHeight()); // Eje Y
        g2d.drawLine(0, originY, getWidth(), originY); // Eje X
    }

    //el arreglo de resultados
    //result[-x,+x,-y,+y]
    private int[] getExtremosXY() {
        int[] result = new int[4];

        int nroX = (-1) * (originX / sizeGrid); // x menor negativo
        result[0] = nroX;
        int x = originX - Math.abs(nroX) * sizeGrid; // aqui inicia -6, dnd empieza todo
        nroX = ((getWidth() - x) / sizeGrid) + nroX;
        result[1] = nroX;

        int nroY = (originY / sizeGrid); // y mayor positivo
        result[3] = nroY;
        int y = originY - Math.abs(nroY) * sizeGrid;
        //System.out.println("y menor" + ((getHeight() - y) / sizeGrid));
        nroY = ((getHeight() - y) / sizeGrid) - nroY;
        result[2] = (-1) * nroY;

        return result;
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

///-----------------------------las figuras por default
//        drawDefaultFigures(g2d);
/// ----------------------plano cartesiano
        drawGrid(g2d);
        //lo mormal
        drawPoints(ConvexHull.grahamScan(points), g2d, Color.BLACK);
        ///lo de la tarea
//        drawPoints(points2, g2d, Color.BLACK);
/// ---------------------jarvis
        drawPolygons(pointsHull, g2d, Color.RED);
/// ---------------------pendientes
//        drawLines(lines, g2d, Color.BLUE);
        // TODO para el triangulo
        //los puntos del triangulo
//        drawPoints(pointsTriangulo, g2d, Color.MAGENTA);
        ///as lineas del triangulo
//        drawLines(lineasTriangulo, g2d, Color.BLUE);
//        //---------------
////        drawPoints(intersections, g2d, new Color(0, 150, 0));
//
//        drawPoints(pointsEnRecta, g2d, Color.GREEN);
//        drawPolygons(pointsEnRecta, g2d, Color.BLUE);

        // Pintar las rectas de la intersección
//        drawLines(linesInterseccion, g2d, Color.PINK);

//        drawLines(lineasPerpendiculares,g2d,Color.GREEN);
//
//        // Pintar el punto de intersección
//        drawInterseccion(g2d);
//
//        //circulos
//        drawCircles(circles,g2d,Color.GREEN);
        drawCircles(circulos,g2d,Color.PINK);
        drawPoints(puntos,g2d,Color.BLACK);


//        drawGraph(grafo,g2d,Color.BLACK,Color.DARK_GRAY);
//        drawGraph(graph, g2d, Color.BLACK, Color.BLACK);
//        drawLines(ladosTriangulo, g2d, Color.BLUE);
//        drawLines(lineasCentro, g2d, Color.GREEN);
//
//        for (Line lado : ladosTriangulo) {
//            drawPoint(lado.getP(), g2d, Color.BLUE);
//            drawPoint(lado.getQ(), g2d, Color.BLUE);
//        }
//
//        if (!lineasCentro.isEmpty()) {
//            drawPoint(lineasCentro.get(0).getQ(), g2d, Color.RED); // el centro
//        }
    }

    private void drawDefaultFigures(Graphics2D g2d) {
/// -------------------ancho y pixelado
        g2d.setStroke(new BasicStroke(2)); // ancho del borde

/// -------------------pixelado
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f

        // punto
        g2d.setColor(Color.black);
        int width = 1; // 1 4 8
        g2d.fillOval(200, 50, width, width); // rellenando circulo
        g2d.drawOval(200, 50, width, width); // dibujando circulo
        //circulo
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

///el punto de la interseccion dado 2 líneas
    public static Point getInterseccion(Line l1, Line l2) {
        double a1 = l1.getA();
        double b1 = l1.getB();
        double c1 = l1.getC();

        double a2 = l2.getA();
        double b2 = l2.getB();
        double c2 = l2.getC();
        double determinante = a1 * b2 - a2 * b1;

        if (determinante == 0) {
            return null;
        }
        double x = (b1 * c2 - b2 * c1) / determinante;
        double y = (a2 * c1 - a1 * c2) / determinante;
        return new Point(x, y);
    }

    public static Line obtenerRectaPerpendicularPuntoEspecifico(Line l1){
        return l1.getRectaPerpendicular(l1.getP());
    }

    public Point obtenerPuntoRandom(Line line) {
        Random random = new Random();
        double x;
        double y;
        //segmento, es decir tenemos los dos puntos de la linea
        if (line.getP() != null && line.getQ() != null) {
            Point p = line.getP();
            Point q = line.getQ();
            double t = random.nextDouble();
            x = p.getX() + t * (q.getX() - p.getX());
            y = p.getY() + t * (q.getY() - p.getY());
        } else {
            int[] extremosXY = getExtremosXY();
            //recta vertical cuando b = 0
            if (line.getB() == 0.0) {
                y = extremosXY[2] + random.nextDouble() * (extremosXY[3] - extremosXY[2]);
                x = line.calculateX(y);
            } else {
                //recta horizontal
                x = extremosXY[0] + random.nextDouble() * (extremosXY[1] - extremosXY[0]);
                y = line.calculateY(x);
            }
        }
        return new Point(x, y);
    }

    public Line getRectaPerpeUnRandomPunto(Line l1){
        Point punto= obtenerPuntoRandom(l1);
        return l1.getRectaPerpendicular(punto);
    }
	
    public static void main(String[] args) {
        GeometryForm form = new GeometryForm();
    }
}
