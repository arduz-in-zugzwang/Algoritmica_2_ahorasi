package com.bo.upb.algoritmica.graph.ui;

import com.mxgraph.model.mxCell;
import com.mxgraph.model.mxGeometry;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.util.mxConstants;
import com.mxgraph.util.mxPoint;
import com.mxgraph.view.mxGraph;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

/**
 * Graficador
 *
 * @author marcos
 */
public class GraficadorPnl extends JPanel {

    protected static mxGraph graph = new mxGraph();
    private mxGraphComponent graphComponent;

    private Object mxVOrigen = null;
    private Object mxVDestino = null;

    private IEventosGraficador iEventosGraficador;

    public GraficadorPnl(int width, int height, IEventosGraficador iEventosGraficador) {
        super(new BorderLayout());
        this.iEventosGraficador = iEventosGraficador;

        graphComponent = new mxGraphComponent(graph);
        graphComponent.setPreferredSize(new Dimension(width, height));
        add(graphComponent, BorderLayout.CENTER);

        //definirComponentes();
        graphComponent.getGraphControl().setAutoscrolls(false);
        graphComponent.setAutoScroll(false);
        graphComponent.setAutoExtend(false);
        graphComponent.setAutoscrolls(false);
        graphComponent.getGraphControl().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {//Es igual al evento mouseUp

                mxVDestino = graphComponent.getCellAt(e.getX(), e.getY());
                if (mxVDestino != null)
                    System.out.println("mouseReleased: " + ((mxCell) mxVDestino).getValue());
                boolean v1;
                boolean v2;
                if (mxVOrigen != null && mxVDestino != null) {
                    v1 = ((mxCell) (mxVOrigen)).isVertex();
                    v2 = ((mxCell) (mxVDestino)).isVertex();
                    if (!v1 && !v2) {
                        System.out.println("alguno no es vertice");
                        //graph.getModel().remove(vertice2); // para eliminar un vertice
                        return;
                    } else if (v1 && v2) {
                        if (!(((mxCell) (mxVOrigen)).getValue().equals(((mxCell) mxVDestino).getValue()))) {
                            System.out.println("distintos vertices");
                            String origenStr = (String) ((mxCell) (mxVOrigen)).getValue();
                            String destinoStr = (String) ((mxCell) (mxVDestino)).getValue();
                            iEventosGraficador.aristaInsertada(origenStr, destinoStr);
                        } else {
                            System.out.println("mismo vertice");
                        }
                    } else if (v1 && !v2) {
                        System.out.println("vertice 2 no es valido");
                        int l = ((mxCell) (mxVOrigen)).getEdgeCount();
                        graph.getModel().remove(((mxCell) mxVOrigen).getEdgeAt(l - 1));
                    } else {
                        System.out.println("vino aqui");
                    }
                } else {
                    System.out.println("Algun componente es null");
                }
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                mxVOrigen = graphComponent.getCellAt(e.getX(), e.getY());
                if (mxVOrigen != null) {
                    System.out.println("mouseClicked: " + ((mxCell) mxVOrigen).getValue());
                } else {
                    System.out.println("mouseClicked desconocido");
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {//Es igual al evento mouseDown
                mxVOrigen = graphComponent.getCellAt(e.getX(), e.getY());
                if (mxVOrigen != null) {
                    System.out.println("mousePressed: " + ((mxCell) mxVOrigen).getValue());
                } else {
                    System.out.println("mousePressed desconocido");
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                System.out.println("mouseExited");
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                System.out.println("mouseWheelMoved");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("mouseEntered");
            }
            @Override
            public void mouseDragged(MouseEvent e) {
                //super.mouseDragged(e);
                System.out.println("mouseDragged");
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                //super.mouseMoved(e);
                mxVOrigen = graphComponent.getCellAt(e.getX(), e.getY());
                if (mxVOrigen != null)
                    System.out.println("mouseMoved");
            }
        });

//        graphComponent.getGraphControl().addMouseMotionListener(new MouseMotionAdapter() {
//            @Override
//            public void mouseDragged(MouseEvent e) {
//                //super.mouseDragged(e);
//                System.out.println("mouseDragged");
//            }
//
//            @Override
//            public void mouseMoved(MouseEvent e) {
//                //super.mouseMoved(e);
//                //System.out.println("mouseMoved");
//            }
//        });
//        graphComponent.getGraphControl().addMouseWheelListener(new MouseAdapter() {
//        });
    }

    public boolean existVertex(String vertexName) {
        return getVertex(vertexName) != null;
    }
    public mxCell getVertex(String vertexName) {
        mxCell defaultParent = (mxCell) graph.getDefaultParent();
        for (int i = 0; i < defaultParent.getChildCount(); i++) {
            mxCell component = (mxCell) defaultParent.getChildAt(i);
            if (component.isVertex() && component.getValue().toString().equalsIgnoreCase(vertexName)) {
                return component;
            }
        }
        return null;
    }

    public boolean existEdge(String vertexNameA, String vertexNameB) {
        return getEdge(vertexNameA, vertexNameB) != null;
    }
    public mxCell getEdge(String vertexNameA, String vertexNameB) {
        System.out.println("cambiarColorArista.............");
        mxCell defaultParent = (mxCell) graph.getDefaultParent();
        for (int i = 0; i < defaultParent.getChildCount(); i++) {
            mxCell component = (mxCell) defaultParent.getChildAt(i);
            if (component.isEdge()) {
                String vOrigen = (String) component.getSource().getValue();
                String vDestino = (String) component.getTarget().getValue();
                System.out.println("arista: " + vOrigen + " -> " + vDestino);
                if (vOrigen.equals(vertexNameA) && vDestino.equalsIgnoreCase(vertexNameB)) {
                    return component;
                }
            }
        }
        return null;
    }

    public void addVertex(String nombre, int posx, int posy, int withpos, int heightpos) {
        graph.getModel().beginUpdate();
        mxCell defaultParent = (mxCell) graph.getDefaultParent();
        Object v1 = graph.insertVertex(defaultParent, null, nombre, posx, posy, withpos, heightpos);
        graph.getModel().endUpdate();
    }

    public void limpiarGrafo() {
        graph.removeCells(graph.getChildCells(graph.getDefaultParent(), true, true));
        mxVOrigen = null;
        mxVDestino = null;
    }

    public void addEdge(String vertexNameA, String vertexNameB, double peso) {
        addEdge(vertexNameA, vertexNameB, peso, false);
    }

    public void addEdge(String vertexNameA, String vertexNameB, Double peso, boolean reciproca) {
        mxCell vertexA = getVertex(vertexNameA);
        mxCell vertexB = getVertex(vertexNameB);
        if (vertexA == null || vertexB == null) {
            System.err.println("Uno de los vertex no fue encontrado");
            return;
        }

        graph.getModel().beginUpdate();
        try {
            Object arista = graph.insertEdge(graph.getDefaultParent(), null,
                    peso == null ? "" : peso.toString(), vertexA, vertexB,
                    reciproca ? "noEdgeStyle=1" : null);
            if (reciproca) {
                mxGeometry a = vertexA.getGeometry();
                mxGeometry b = vertexB.getGeometry();
                double dx = b.getCenterX() - a.getCenterX();
                double dy = b.getCenterY() - a.getCenterY();
                double distancia = Math.hypot(dx, dy);
                if (distancia > 0) {
                    // Cada sentido se desvía hacia un lado distinto.
                    mxPoint punto = new mxPoint(a.getCenterX() + dx / 2 - 18 * dy / distancia,
                            a.getCenterY() + dy / 2 + 18 * dx / distancia);
                    mxGeometry geometria = (mxGeometry) graph.getModel().getGeometry(arista).clone();
                    geometria.setPoints(java.util.Collections.singletonList(punto));
                    graph.getModel().setGeometry(arista, geometria);
                }
            }
        } finally {
            graph.getModel().endUpdate();
        }
    }

    public void addAristaDefault() { // ejemplo entre el vertice 0 y vertice 1
        graph.getModel().beginUpdate();
        mxCell defaultParent = (mxCell) graph.getDefaultParent();
        Object e1 = graph.insertEdge(defaultParent, null, "", defaultParent.getChildAt(0), defaultParent.getChildAt(1));
        graph.getModel().endUpdate();
    }

    public void iterateComponents() {
        System.out.println("iterateComponents.............");
        mxCell defaultParent = (mxCell) graph.getDefaultParent();
        for (int i = 0; i < defaultParent.getChildCount(); i++) {
            mxCell component = (mxCell) defaultParent.getChildAt(i);
            if (component.isVertex()) {
                System.out.println("vertice: " + component.getValue());
            } else {
                String vOrigen = (String) component.getSource().getValue();
                String vDestino = (String) component.getTarget().getValue();
                System.out.println("arista: " + vOrigen + " -> " + vDestino);
            }
        }
    }

    private static final String COLOR_MARCADO = "#9FE2BF"; // verde pastel: #9FE2BF,  rojo pastel: #F1948A
    private static final String COLOR_NORMAL = "#EEEEEE";

    public void marcarVertice(String vertexName) {
        cambiarColorVertice(vertexName, COLOR_MARCADO);
    }
    public void desmarcarVertice(String vertexName) {
        cambiarColorVertice(vertexName, COLOR_NORMAL);
    }

    private void cambiarColorVertice(String vertexName, String colorHex) {
        System.out.println("cambiarColorVertice.............");
        mxCell defaultParent = (mxCell) graph.getDefaultParent();
        for (int i = 0; i < defaultParent.getChildCount(); i++) {
            mxCell component = (mxCell) defaultParent.getChildAt(i);
            if (component.isVertex() && component.getValue().equals(vertexName)) {
                graph.setCellStyles(mxConstants.STYLE_FILLCOLOR, colorHex, new Object[]{component});
                return ;
            }
        }
    }

}
