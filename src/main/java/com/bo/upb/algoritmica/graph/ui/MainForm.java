package com.bo.upb.algoritmica.graph.ui;

import com.bo.upb.algoritmica.graph.la.Arista;
import com.bo.upb.algoritmica.graph.la.GraphLA;
import com.bo.upb.algoritmica.graph.la.Vertice;
import com.mxgraph.model.mxCell;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

import static com.bo.upb.algoritmica.graph.la.GraphLA.asignarPesos;

/**
 * MainForm
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class MainForm extends JFrame implements IEventosGraficador {

    public static final int WIDTH_VERTEX = 25;

    private JPanel pnlMain;
    private JPanel pnlGrafo;
    private GraficadorPnl graficadorPnl;

    private JTextField txtValues;
    private JButton btnInsertarVertices;
    private JButton btnInsertarAristas;
    private JMenuBar menuBar = new JMenuBar(); // Window menu bar

    private GraphLA graphLA;

    public MainForm() throws HeadlessException {
        this.setTitle("Grafos");
        this.setContentPane(pnlMain);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(760, 570);

        this.setJMenuBar(menuBar);
        JMenu jmArchivos = new JMenu("Archivos"); // Create File menu
        menuBar.add(jmArchivos); // Add the file menu

        JMenuItem jmCargarGrafo = new JMenuItem("Cargar Grafo");
        jmArchivos.add(jmCargarGrafo);

        JMenuItem jmGuardarGrafo = new JMenuItem("Guardar Grafo");
        jmArchivos.add(jmGuardarGrafo);

        Font font1 = new Font("SansSerif", Font.PLAIN, 16); //Font.BOLD
        txtValues.setFont(font1);
        txtValues.setText("A,B,C");

        graficadorPnl = new GraficadorPnl(740, 440, this);
        pnlGrafo.setLayout(new BorderLayout());
        pnlGrafo.add(graficadorPnl, BorderLayout.CENTER);

        //graphLA = new GraphLA();
        graphLA = createGraphDefault();
        showGraphx(graphLA);

//        graficadorPnl.insertVertices("A", "B", "C");
//        graficadorPnl.addVertice("A", 5, 5, WIDTH_VERTEX, WIDTH_VERTEX);
//        graficadorPnl.addVertice("B", 250, 5, WIDTH_VERTEX, WIDTH_VERTEX);

//        String valor = JOptionPane.showInputDialog("Ingrese un valor");
//        System.out.println("valor ingresado: " + valor);
//        JOptionPane.showMessageDialog(this,"valor ingresado: " + valor);

        btnInsertarVertices.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] values = txtValues.getText().split(",");
                for (String value : values) {
                    value = value.trim();
                    if (!graphLA.existVertice(value)) {
                        int x = new Random().nextInt(300);
                        int y = new Random().nextInt(300);
                        graphLA.addVertice(value);
                        graficadorPnl.addVertex(value, x, y, WIDTH_VERTEX, WIDTH_VERTEX);
                    } else {
                        System.out.println("ya existe");
                    }
                }
                if (graphLA.getCantVertices() > 1) {
                    graphLA.addAristas("A", "B");
                    graficadorPnl.addAristaDefault();
                }
            }
        });
        btnInsertarAristas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // insertar aristas
                graficadorPnl.iterateComponents();
                JOptionPane.showMessageDialog(null, "Saludos StackOverflow! " + txtValues.getText());
                String[] values = txtValues.getText().split(",");
                for (String value : values) {
                    value = value.trim();
                    graficadorPnl.marcarVertice(value);
                }
            }
        });

        JFrame jFrame = this;
        jmCargarGrafo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //JOptionPane.showMessageDialog(null, "clic cargar arbol");

                JFileChooser jf = new JFileChooser(FileUtilsMy.CARPETA_GRAFOS);
                jf.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt"));
                int returnVal = jf.showOpenDialog(jFrame);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    File file = jf.getSelectedFile();
                    try {
                        cargarGrafo(file);
                    } catch (IOException | IllegalArgumentException ex) {
                        JOptionPane.showMessageDialog(jFrame, ex.getMessage(),
                                "Error al cargar el grafo", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        jmGuardarGrafo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveGraph(graphLA);
            }
        });

        setVisible(true);
        getContentPane().repaint();
        getContentPane().revalidate();
    }

    private void cargarGrafo(File file) throws IOException {
        List<String> lines = FileUtilsMy.readContentFile(file.getPath());
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("El archivo está vacío.");
        }

        Map<String, Point> posiciones = new LinkedHashMap<>();
        Map<String, String> nombres = new LinkedHashMap<>();
        for (String entrada : lines.get(0).trim().split(",")) {
            String[] campos = entrada.trim().split(":", -1);
            if (campos.length != 3 || campos[0].trim().isEmpty()) {
                throw new IllegalArgumentException("Coordenada inválida: " + entrada);
            }
            String nombre = campos[0].trim();
            String clave = nombre.toLowerCase(Locale.ROOT);
            if (nombres.putIfAbsent(clave, nombre) != null) {
                throw new IllegalArgumentException("Vértice repetido: " + nombre);
            }
            try {
                int x = Integer.parseInt(campos[1].trim());
                int y = Integer.parseInt(campos[2].trim());
                posiciones.put(nombre, new Point(x, y));
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Coordenada inválida: " + entrada);
            }
        }
        if (posiciones.isEmpty()) {
            throw new IllegalArgumentException("El archivo debe declarar al menos un vértice.");
        }

        Map<String, Map<String, Double>> aristas = new LinkedHashMap<>();
        for (String nombre : posiciones.keySet()) {
            aristas.put(nombre, new LinkedHashMap<>());
        }
        for (int i = 1; i < lines.size(); i++) {
            String linea = lines.get(i);
            String[] extremos = linea.split("->", -1);
            if (extremos.length != 2) {
                throw new IllegalArgumentException("Arista inválida: " + linea);
            }
            String[] destinoPeso = extremos[1].split("\\|", -1);
            String origen = nombres.get(extremos[0].trim().toLowerCase(Locale.ROOT));
            String destino = nombres.get(destinoPeso[0].trim().toLowerCase(Locale.ROOT));
            if (origen == null || destino == null || destinoPeso.length > 2) {
                throw new IllegalArgumentException("Arista inválida: " + linea);
            }

            Double peso = null;
            if (destinoPeso.length == 2) {
                try {
                    peso = Double.parseDouble(destinoPeso[1].trim());
                    if (!Double.isFinite(peso)) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Peso inválido: " + linea);
                }
            }
            // GraphLA conserva la primera arista de cada par dirigido.
            Map<String, Double> salientes = aristas.get(origen);
            if (!salientes.containsKey(destino)) {
                salientes.put(destino, peso);
            }
        }

        graphLA = new GraphLA(posiciones.keySet().toArray(new String[0]));
        aristas.forEach((origen, salientes) -> salientes.forEach((destino, peso) ->
                graphLA.addAristas(origen, peso == null ? destino : destino + "|" + peso)));
        showGraphx(graphLA, posiciones);
        System.out.println("Grafo cargado desde " + file.getName());
        System.out.print(graphLA);
    }

    private GraphLA createGraphDefault(){
//        GraphLA g;
//        g = new GraphLA("A", "B", "C", "D", "E", "F", "G");
//        g.addAristasBI("A", "B|5", "C|8", "D|7");
//        g.addAristasBI("B", "D|9", "F|3");
//        g.addAristasBI("C", "D|6", "G|4");
//        g.addAristasBI("D", "E|3", "F|6", "G|5");
//        g.addAristasBI("E", "F|5", "G|9");
//        g.prim();
//        return g;

        GraphLA g1 = new GraphLA("A", "B", "C", "D", "E", "F");
        g1.addAristas("A","B","C");
        g1.addAristas("B","C");
        g1.addAristas("C", "D","F");
        g1.addAristas("D","A","E");
        g1.addAristas("E","F");
        g1.addAristas("F","A","D");
        System.out.println(asignarPesos("A"));
        return g1;
    }

    private void showGraphx(GraphLA g) {
        showGraphx(g, Map.of(
                "A", new Point(90, 120), "B", new Point(175, 25), "F", new Point(90, 255),
                "C", new Point(250, 120), "D", new Point(250, 255), "E", new Point(175, 345),
                "G", new Point(330, 348)));
    }

    private void showGraphx(GraphLA g, Map<String, Point> posiciones) {
        graficadorPnl.limpiarGrafo();
        Map<String, Map<String, Double>> conexiones = new LinkedHashMap<>();
        for (int i = 0; i < g.getCantVertices(); i++) {
            Vertice vertice = g.getVertice(i);
            String nombre = vertice.getValue();
            Point posicion = posiciones.get(nombre);
            graficadorPnl.addVertex(nombre, posicion.x, posicion.y, WIDTH_VERTEX, WIDTH_VERTEX);

            Map<String, Double> salientes = new LinkedHashMap<>();
            for (Arista arista : vertice.getAristas()) {
                salientes.put(arista.getDestino().getValue(), arista.getPeso());
            }
            conexiones.put(nombre, salientes);
        }

        conexiones.forEach((origen, salientes) -> salientes.forEach((destino, peso) -> {
            Map<String, Double> inversas = conexiones.get(destino);
            boolean reciproca = !origen.equals(destino) && inversas.containsKey(origen);
            if (!reciproca) {
                graficadorPnl.addEdge(origen, destino, peso, false);
            } else if (origen.compareTo(destino) < 0) {
                Double pesoInverso = inversas.get(origen);
                String etiqueta = peso == null ? "" : peso.toString();
                if (!Objects.equals(peso, pesoInverso)) {
                    etiqueta = origen + " -> " + destino + ": " + (peso == null ? "sin peso" : peso)
                            + " / " + destino + " -> " + origen + ": "
                            + (pesoInverso == null ? "sin peso" : pesoInverso);
                }
                graficadorPnl.dibujarArista(origen, destino, etiqueta, true);
            }
        }));
    }

    public void saveGraph(GraphLA g){
        List<String> lines= new ArrayList<>();
        String line ="";
        for (int i = 0; i < g.getCantVertices(); i++) {
            String value= g.getVertice(i).getValue();
            mxCell vertexUI = graficadorPnl.getVertex(value);
            int x=(int) vertexUI.getGeometry().getX();
            int y=(int) vertexUI.getGeometry().getY();
            line += value+":"+x+":"+y+", ";
        }
        lines.add(line);
        System.out.println(line);
        for (int i = 0; i < g.getCantVertices(); i++) {
            Vertice u = g.getVertice(i);
            for (Arista a : u.getAristas()) {
                String peso = a.getPeso() == null ? "" : "|" + a.getPeso();
                lines.add(u.getValue() + " -> " + a.getDestino().getValue() + peso);
            }
        }
        File archivo = new File(FileUtilsMy.CARPETA_GRAFOS, "grafoA1.txt");
        String contentFile = String.join("\n", lines);
        FileUtilsMy.writeContentFile(archivo.getPath(), contentFile);
    }

    @Override
    public void aristaInsertada(String vOrigen, String vDestino) {
        System.out.println("aristaInsertada from");
        graphLA.addAristas(vOrigen, vDestino);
        System.out.println(graphLA);
    }

    public void graficarVertice(int x, int y, String value, Graphics2D g2d) {
        g2d.setColor(Color.yellow);
        g2d.fillOval(x, y, WIDTH_VERTEX, WIDTH_VERTEX); // rellenando circulo 1
        g2d.setPaint(Color.black); // color del borde
        g2d.drawOval(x, x, WIDTH_VERTEX, WIDTH_VERTEX); // dibujando circulo 1
        Font font1 = new Font("SansSerif", Font.PLAIN, 16); //Font.BOLD
        g2d.setFont(font1);
        g2d.drawString(""+value, x + 18, y + 33);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // dibujos nativos
    }

    public static void main(String[] args) {
        MainForm form = new MainForm();
    }

}
