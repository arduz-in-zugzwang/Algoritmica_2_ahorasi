# Guía de la interfaz de grafos

Paquete `com.bo.upb.algoritmica.graph.ui`. La ventana usa Swing, el dibujo usa JGraphX y la lectura y escritura de texto usan Apache Commons IO.

`GraphLA` guarda los vértices, las aristas y sus pesos. JGraphX guarda las celdas visibles y sus coordenadas. `MainForm` mantiene relacionados el modelo y el dibujo.

## MainForm.java

### Métodos de la ventana

| Método | Qué hace |
|---|---|
| `main(String[] args)` | Crea un `MainForm`. Es el punto de entrada para abrir la ventana. El ejemplo inicial aparece en pantalla y el listado en consola aparece al cargar un TXT. |
| `MainForm()` | Configura la ventana, el menú y el campo de texto. Coloca un `GraficadorPnl` dentro de `pnlGrafo`, crea y dibuja el ejemplo inicial, conecta los cuatro eventos de los botones y el menú, y muestra la ventana. Pasa `this` al panel para recibir sus avisos. |
| `createGraphDefault()` | Construye el ejemplo de los apuntes con los vértices `A` a `G` y aristas ponderadas en ambos sentidos. Ejecuta `prim()` y devuelve el modelo completo. Al iniciar se dibujan todas sus aristas, incluidas las que Prim dejó sin marcar. |
| `showGraphx(GraphLA g)` | Dibuja el ejemplo inicial. Le pasa a la otra versión de `showGraphx` un mapa de coordenadas fijas. Por ejemplo, `new Point(90, 28)` ubica el vértice `A` del ejemplo. |
| `showGraphx(GraphLA g, Map<String, Point> posiciones)` | Limpia el dibujo anterior. Inserta todos los vértices usando las coordenadas recibidas y luego dibuja sus aristas. Si hay una arista inversa, dibuja una sola línea con una punta en cada extremo. La comparación de nombres hace que esa línea se dibuje una sola vez. `GraphLA` conserva ambos sentidos. |
| `cargarGrafo(File file)` | Lee las líneas del archivo seleccionado. Interpreta la primera como nombres y coordenadas enteras, y las demás como aristas con peso opcional. Valida los nombres, destinos y pesos. Si encuentra el mismo par dirigido varias veces, conserva la primera arista. Una vez validado el TXT, crea el nuevo `GraphLA` y llama a `showGraphx(graphLA, posiciones)`. Luego imprime en consola el nombre del archivo y el grafo recién cargado. |
| `saveGraph(GraphLA g)` | Lee del panel las coordenadas actuales, incluidas las de los vértices que se hayan movido con el mouse. Lee del modelo las aristas y los pesos, arma el texto y lo escribe en `docs/grafoA1.txt`. Las aristas sin peso salen sin el separador y el peso. Si ya existe el archivo, lo sobrescribe. |
| `aristaInsertada(String vOrigen, String vDestino)` | Recibe del panel el aviso de una conexión manual. Llama a `graphLA.addAristas` para añadir al modelo la arista dirigida sin peso e imprime el resultado. |
| `graficarVertice(int x, int y, String value, Graphics2D g2d)` | Es una prueba de dibujo manual con Java 2D. Rellena un óvalo amarillo, dibuja un contorno y escribe el nombre. En el código actual el contorno usa `(x, x)` y la vista de grafos dibuja sus vértices con JGraphX. |
| `paint(Graphics g)` | Llama a `super.paint(g)` para que Swing pinte la ventana. El código actual no añade dibujo manual en este método. |

### Acciones registradas en el constructor

Cada fila corresponde a un `actionPerformed(ActionEvent e)` distinto.

| Control | Qué hace la acción |
|---|---|
| **insertar vértices** | Divide el texto por comas, quita espacios y agrega al modelo y al panel los vértices nuevos. Para esta inserción manual elige `x` e `y` al azar. También ejecuta una prueba de conexión entre `A` y `B` en el modelo y dibuja una arista entre las primeras dos celdas del panel. |
| **insertar aristas** | Imprime los componentes dibujados, muestra un mensaje y resalta los vértices escritos en el campo de texto. El comportamiento actual de este botón es de demostración. |
| **Archivos → Cargar Grafo** | Abre un selector de TXT en `CARPETA_GRAFOS`. Si confirmás el archivo, llama a `cargarGrafo(file)`. Ante un error de lectura o validación, muestra un diálogo. |
| **Archivos → Guardar Grafo** | Llama a `saveGraph(graphLA)` con el grafo actual. |

## GraficadorPnl.java

Es un panel de Swing que contiene un `mxGraphComponent`. Una `mxCell` representa un vértice o una arista del dibujo.

| Método | Qué hace |
|---|---|
| `GraficadorPnl(int width, int height, IEventosGraficador iEventosGraficador)` | Crea el componente visual, configura su tamaño preferido y el desplazamiento automático, y registra el listener del mouse. Guarda la referencia a quien recibe los avisos de conexión. |
| `getVertex(String vertexName)` | Busca una celda de vértice por el nombre que muestra. Ignora mayúsculas y minúsculas. Devuelve la celda o `null`. |
| `existVertex(String vertexName)` | Usa `getVertex` y devuelve si apareció una celda. |
| `getEdge(String vertexNameA, String vertexNameB)` | Busca la celda de una arista del origen al destino indicado. Devuelve la celda o `null`. La búsqueda respeta el sentido para una flecha simple. Para la doble, puede encontrar la misma celda buscando en cualquiera de los dos sentidos. |
| `existEdge(String vertexNameA, String vertexNameB)` | Usa `getEdge` para comprobar si esa arista está dibujada. |
| `addVertex(String nombre, int posx, int posy, int withpos, int heightpos)` | Crea una celda de vértice con su nombre, posición, ancho y alto. `posx` y `posy` ubican la esquina superior izquierda de la celda. |
| `limpiarGrafo()` | Quita las celdas visibles y limpia el origen y destino recordados por el mouse. |
| `addEdge(String vertexNameA, String vertexNameB, double peso)` | Delega a la versión de cuatro parámetros para dibujar una flecha de un solo sentido con peso. |
| `addEdge(String vertexNameA, String vertexNameB, Double peso, boolean reciproca)` | Convierte el peso en una etiqueta, que queda vacía si el peso es `null`, y delega a `dibujarArista`. El parámetro `reciproca` indica si la línea lleva dos puntas. |
| `dibujarArista(String origen, String destino, String etiqueta, boolean bidireccional)` | Busca ambos vértices e inserta una sola celda de arista con la etiqueta recibida. Aplica `ESTILO_BIDIRECCIONAL` cuando se piden dos puntas. Si falta un extremo, imprime un error y termina. |
| `addAristaDefault()` | Inserta una arista de ejemplo entre las dos primeras celdas del panel. La usa el botón de insertar vértices. |
| `iterateComponents()` | Recorre las celdas e imprime los nombres de los vértices o los extremos de cada arista. |
| `marcarVertice(String vertexName)` | Pide a `cambiarColorVertice` el color de resaltado. |
| `desmarcarVertice(String vertexName)` | Pide a `cambiarColorVertice` el color normal. |
| `cambiarColorVertice(String vertexName, String colorHex)` | Busca el vértice por su etiqueta y cambia el color de relleno de su celda. |

### Eventos del mouse

| Método | Qué hace |
|---|---|
| `mousePressed(MouseEvent e)` | Guarda en `mxVOrigen` la celda bajo el cursor al presionar el mouse y escribe un mensaje en consola. |
| `mouseReleased(MouseEvent e)` | Guarda la celda donde soltaste el mouse como `mxVDestino`. Si los extremos son dos vértices distintos, llama a `aristaInsertada`. Si soltás sobre una celda que no es un vértice después de partir de uno, intenta quitar la última arista del origen. |
| `mouseClicked(MouseEvent e)` | Guarda la celda bajo el cursor al hacer clic y muestra en consola qué encontró. |
| `mouseEntered(MouseEvent e)` | Registra en consola que el cursor entró al área del grafo. |
| `mouseExited(MouseEvent e)` | Registra en consola que el cursor salió. |
| `mouseMoved(MouseEvent e)` | Está escrito para actualizar la celda de origen durante el movimiento. El constructor registra el adaptador solo como listener de botones y entrada o salida, así que este método no se dispara con ese registro. |
| `mouseDragged(MouseEvent e)` | Está escrito para registrar el arrastre en consola. Este adaptador no se registra como listener de movimiento. |
| `mouseWheelMoved(MouseWheelEvent e)` | Está escrito para registrar la rueda en consola. Este adaptador no se registra como listener de rueda. |

## IEventosGraficador.java

| Método | Qué hace |
|---|---|
| `aristaInsertada(String vOrigen, String vDestino)` | Define el aviso que puede enviar el panel. `MainForm` implementa el método y decide cómo incorporar esa arista a `GraphLA`. |

## FileUtilsMy.java

`CARPETA_GRAFOS` indica la carpeta `algoritmica/docs`. La usa el selector al abrirse, el guardado de la ventana y la prueba de lectura y escritura.

| Método | Qué hace |
|---|---|
| `readContentFile(String pathFile)` | Lee el archivo de la ruta recibida en UTF-8, omite las líneas vacías y devuelve el resto como una lista. Puede lanzar una `IOException`. |
| `writeContentFile(String pathFile, String text)` | Escribe el texto en UTF-8 en la ruta indicada. Si hay un error de escritura, lo imprime en consola. |
| `main(String[] args)` | Prueba independiente. Lee `grafo-datos.txt`, imprime sus líneas, añade `linea x` y escribe `grafo-datos2.txt`. Solo se ejecuta si iniciás esta clase como programa. La ventana llama directamente a los métodos de lectura y escritura. |

## MainForm.form

Es la descripción del diseño de IntelliJ GUI Designer. Define el panel principal `pnlMain`, el área `pnlGrafo`, el campo `txtValues` y los botones `btnInsertarVertices` y `btnInsertarAristas`. El archivo se vincula a `MainForm.java`, donde se programan los eventos. El formulario declara componentes y posiciones, sin métodos Java propios.

## Ejemplo de carga, paso a paso

Guardá un TXT en `algoritmica/docs` con este contenido.

```text
A:90:30, B:330:30, C:210:200
A -> B|5
B -> A|5
B -> C
```

1. Abrí `MainForm` y elegí **Archivos → Cargar Grafo**.
2. El selector entrega el archivo a `cargarGrafo(file)`. `FileUtilsMy.readContentFile` devuelve sus líneas.
3. `cargarGrafo` obtiene `A=(90,30)`, `B=(330,30)` y `C=(210,200)`. Crea las tres aristas dirigidas en `GraphLA`.
4. `showGraphx(graphLA, posiciones)` manda las coordenadas y las aristas al panel. El panel dibuja `A ↔ B` con una sola etiqueta de peso y `B → C` sin etiqueta.
5. La consola muestra `Grafo cargado desde`, el nombre del archivo y el listado del grafo. En ese listado siguen apareciendo por separado `A → B` y `B → A`.

Las coordenadas fijas del ejemplo de inicio se usan en la llamada `showGraphx(graphLA)`. Al cargar un archivo, las coordenadas salen del TXT seleccionado.


## Dónde cambiar cada cosa

| Querés cambiar… | Dónde | Qué editar |
|---|---|---|
| Nombres, coordenadas y conexiones de tu grafo | Tu TXT en `algoritmica/docs` | Editá la primera línea con `nombre:x:y` y las siguientes con `origen -> destino`. Volvé a abrir el TXT desde el menú. |
| Coordenadas del ejemplo al iniciar | `MainForm.java`, `showGraphx(GraphLA g)` | Cambiá el `Point(x, y)` del vértice que querés mover. `x` aumenta hacia la derecha y `y` hacia abajo. |
| Vértices, aristas o pesos del ejemplo inicial | `MainForm.java`, `createGraphDefault()` | Editá los nombres del constructor y las llamadas a `addAristasBI`. Si cambiás los nombres de los vértices, actualizá las claves del mapa de coordenadas. El ejemplo llama a `prim()` y usa un grafo conectado con pesos. |
| Punta inicial y punta final de una arista doble | `GraficadorPnl.java`, `ESTILO_BIDIRECCIONAL` | `startArrow` controla el extremo de origen y `endArrow` el de destino. `classic` muestra una punta y `none` oculta la punta de ese extremo. |
| Estilo de las flechas simples | `GraficadorPnl.java`, `dibujarArista(...)` | El último argumento de `graph.insertEdge` vale `null` para las simples y usa el estilo por defecto de JGraphX. Para aplicar un estilo específico, ponelo en esa rama. |
| Cuándo compartir una línea y qué muestra su etiqueta | `MainForm.java`, `showGraphx(GraphLA g, Map<String, Point> posiciones)` | La variable `reciproca` detecta la arista inversa. Si los pesos coinciden, se muestra uno solo. Si ambos están ausentes, la etiqueta queda vacía. Si difieren, el texto indica cada sentido y su peso o dice «sin peso». |
| Tamaño de los vértices | `MainForm.java`, `WIDTH_VERTEX` | La constante vale `25` y se usa para el ancho y el alto de cada vértice del panel. |
| Forma o estilo de los vértices | `GraficadorPnl.java`, `addVertex(...)` | La llamada a `graph.insertVertex` usa el estilo original por defecto. Podés pasarle un argumento de estilo para aplicar una forma concreta. |
| Colores al resaltar o restaurar | `GraficadorPnl.java`, `COLOR_MARCADO` y `COLOR_NORMAL` | Cambiá los valores hexadecimales que reciben `marcarVertice` y `desmarcarVertice`. |
| Carpeta donde abre el selector | `FileUtilsMy.java`, `CARPETA_GRAFOS` | Cambiá la ruta. Se usa también para guardar. En una cadena Java, cada barra invertida de Windows se escribe como `\\`. |
| Nombre del TXT que se guarda | `MainForm.java`, `saveGraph(...)` | Cambiá `"grafoA1.txt"` en la creación de `archivo`. |
| Mensaje que sale en consola al cargar | `MainForm.java`, final de `cargarGrafo(...)` | El `println` muestra el nombre. El `print(graphLA)` muestra el listado que arma `GraphLA.toString()`. |
| Tamaño de ventana y ubicación de controles | `MainForm.java`, constructor, y `MainForm.form` | `setSize(760, 570)` fija el tamaño inicial. El formulario define dónde están el campo, los botones y el panel. |

### Ejemplo de cambio en las puntas

La configuración actual en `GraficadorPnl.java` es:

```java
private static final String ESTILO_BIDIRECCIONAL =
        "startArrow=classic;endArrow=classic";
```

Para mostrar las conexiones recíprocas como una línea sin puntas, usá `"startArrow=none;endArrow=none"`. Este cambio afecta el dibujo. Las dos aristas del modelo y el TXT guardado conservan sus sentidos.

El agrupamiento de aristas recíprocas se hace cuando se dibuja el grafo completo en `showGraphx`, al iniciar o al cargar un TXT. La conexión manual con el mouse actualiza `GraphLA` mediante `aristaInsertada` y puede imprimirse en consola. Para verla con la regla de puntas dobles, guardá y volvé a cargar el grafo.
