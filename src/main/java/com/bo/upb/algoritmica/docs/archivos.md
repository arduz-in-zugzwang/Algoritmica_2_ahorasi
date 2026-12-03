Vos le das al programa una hoja con instrucciones y él la convierte en un dibujo. Esa hoja es tu archivo .txt.
1. Abrís la ventana. Aparece el grafo de ejemplo porque el programa ya trae sus nombres, posiciones y conexiones. Ese dibujo es lo primero que ves mientras elegís tu archivo.
2. Elegís tu TXT. Entrás a Archivos → Cargar Grafo, seleccionás grafo-chico.txt y pulsás Abrir. El programa lee justo el archivo que elegiste.
3. El programa lee dónde va cada cuadrito. La primera línea dice los nombres y sus posiciones. Por ejemplo, 1:90:120 significa que el cuadrito 1 va a 90 hacia la derecha y 120 hacia abajo, contando desde la esquina superior izquierda del dibujo.
4. Lee las flechas. Cada línea siguiente dice desde dónde sale una flecha y adónde llega. 2 -> 1 dibuja una flecha del 2 al 1. Si el archivo trae los dos sentidos, el programa muestra una sola línea con una punta en cada extremo. Si ambos sentidos tienen el mismo peso, escribe ese número una sola vez.
5. Cambia lo que ves. Tu grafo reemplaza al anterior en la ventana. Abajo, en la consola de IntelliJ, aparece el nombre del archivo y la lista de sus conexiones, para que puedas revisar qué leyó.
   Si movés un cuadrito con el mouse y usás Guardar Grafo, el programa escribe sus nuevas posiciones y las conexiones en docs/grafoA1.txt. Si preferís escribir otro grafo a mano, guardalo como otro TXT y volvé a elegirlo desde Cargar Grafo. No tenés que cambiar el código cada vez.


##FileUtilsMy
El flujo al abrir un TXT es FileUtilsMy lee las líneas → MainForm interpreta los datos → GraphLA guarda las conexiones → GraficadorPnl las dibuja.
FileUtilsMy.java · Lee y escribe archivos

| Método | Qué hace |
|---|---|
| `readContentFile(ruta)` | Lee el TXT en UTF-8 y devuelve una lista de líneas. Omite las líneas vacías. Usa Apache Commons IO. |
| `writeContentFile(ruta, texto)` | Escribe el texto en la ruta indicada. Si ocurre un error, lo imprime en consola. |
| `main()` | Es una prueba aparte. Lee `grafo-datos.txt`, imprime su contenido, agrega `linea x` y escribe el resultado en `grafo-datos2.txt`. De ahí sale esa línea extra. |


##MainForm
Es el archivo que IntelliJ GUI Designer usa para crear y acomodar los componentes. Define pnlMain como panel principal, txtValues como campo de texto, los dos botones y pnlGrafo como el espacio donde aparece el dibujo. MainForm.java usa esos mismos nombres para asociarles acciones.
MainForm.java · Conecta la ventana, el TXT y el grafo

| Método o acción | Qué hace |
|---|---|
| `MainForm()` | Prepara la ventana y el menú, crea el panel del grafo, dibuja el ejemplo inicial y conecta los botones. |
| Botón **insertar vértices** | Lee nombres separados por comas y agrega los nuevos en posiciones aleatorias. También contiene una instrucción de demostración que intenta conectar `A` con `B`. |
| Botón **insertar aristas** | En el código actual, imprime los componentes, muestra un mensaje y resalta los vértices escritos en el campo. |
| **Cargar Grafo** | Abre el selector de archivos. Antes solo imprimía la ruta seleccionada. Ahora llama a `cargarGrafo(file)` y muestra un mensaje si el archivo tiene un error. |
| `cargarGrafo(file)` | Lee y valida las coordenadas y aristas. Después construye el `GraphLA`, limpia el panel anterior y dibuja los vértices antes de conectar las aristas. |
| `createGraphDefault()` | Construye el ejemplo de `A` a `G`, conecta pares con pesos, ejecuta `prim()` e imprime el grafo. |
| `showGraphx(g)` | Dibuja el ejemplo inicial. Aquí estaban los `random.nextInt(300)` que elegían sus coordenadas. |
| `saveGraph(g)` | Toma del panel las posiciones actuales y del modelo las aristas y pesos. Arma el texto, pero el método original termina sin escribirlo al disco. |
| `aristaInsertada(origen, destino)` | Recibe el aviso del panel cuando conectas dos vértices con el mouse, agrega la arista al modelo e imprime el grafo. |
| `graficarVertice(...)` y `paint(g)` | Son código de dibujo manual. El primero dibuja un círculo y un texto, y el segundo llama al pintado normal de Swing. Los vértices del grafo se dibujan mediante JGraphX. |
| `main()` | Abre la ventana creando un `MainForm`. |


##GraficadorPnl(...) dibuja el grafo no ma

| Método | Qué hace |
|---|---|
| `GraficadorPnl(...)` | Crea el componente visual de JGraphX y registra los eventos del mouse. `mousePressed` y `mouseClicked` detectan la celda bajo el cursor. `mouseReleased` comprueba dónde soltaste el mouse y avisa a la ventana si detecta una conexión entre dos vértices distintos. |
| `getVertex(nombre)` / `existVertex(nombre)` | Busca el vértice dibujado por nombre. `existVertex` devuelve si lo encontró. |
| `getEdge(origen, destino)` / `existEdge(...)` | Busca una arista dibujada en ese sentido. `A → B` y `B → A` se buscan por separado. |
| `addVertex(nombre, x, y, ancho, alto)` | Coloca el vértice en esas coordenadas. Este método ya aceptaba posiciones exactas. |
| `addEdge(origen, destino, peso)` | Dibuja la flecha entre dos vértices existentes. La variante que usa el importador admite una etiqueta vacía y desvía las flechas recíprocas hacia lados opuestos. |
| `limpiarGrafo()` | Quita del panel los vértices y aristas del dibujo anterior al cargar otro archivo. |
| `addAristaDefault()` | Dibuja una arista de ejemplo entre los dos primeros elementos del panel. |
| `iterateComponents()` | Imprime qué vértices y aristas están dibujados. |
| `marcarVertice()` / `desmarcarVertice()` / `cambiarColorVertice()` | Resaltan un vértice, restauran su color o aplican el color indicado. |

IEventosGraficador.java · Lleva un aviso del panel a la ventana
Su único método es aristaInsertada(origen, destino). El panel lo llama cuando detecta una conexión y MainForm lo implementa para actualizar GraphLA.
GraphLA.java · El grafo que usas en clase
Cada Vertice tiene una lista de aristas que salen de él. Si guardas A → B|5, la arista queda en la lista de A, con destino B y peso 5. Si también guardas B → A|5, esa segunda arista queda en la lista de B.

| Métodos | Qué hacen |
|---|---|
| `GraphLA(String... vertices)` | Crea el grafo con los nombres indicados. Es el constructor que usa la carga. El constructor `GraphLA()` original intenta acceder a la primera posición de una lista recién creada y falla. |
| `addVertice`, `addVertices`, `existVertice`, `getVertice`, `getCantVertices`, `removeVertice` | Agregan, buscan, cuentan o eliminan vértices del modelo. `getVertice` permite buscar por nombre o por posición en la lista. |
| `addAristas` | Agrega flechas que salen de un origen. Acepta un destino como `B` o `B\|5`. |
| `addAristasBI` / `addAristasPesos` | El primero agrega ambos sentidos. El segundo agrega aristas con peso en el sentido que indicas. |
| `print` / `toString` / `contarAristas` / `cantAristas` | Imprimen, arman el texto del grafo o cuentan las aristas almacenadas. Dos sentidos cuentan como dos aristas. |
| `dfs`, `dfsRec`, `dfsES`, `aqsaNoMarcados` | Recorren y marcan vértices. `dfsRec` sigue las salidas. `dfsES` intenta considerar entradas y salidas, y `aqsaNoMarcados` busca vértices sin marcar que apuntan al destino indicado. |
| `desmarcarTodos`, `desmarcarVertices`, `desmarcarAristas`, `desmarcarTodosAristas`, `marcarAristasBI`, `invertirMarcados`, `invertirMarcadosRec` | Limpian, activan o invierten las marcas que usan los algoritmos. Las marcas del modelo son distintas del color de los vértices en pantalla. |
| `hayCircuitoCompleto` / `hayCircuitoCompletoRec` | Intentan recorrer todos los vértices y volver al inicial. |
| `existeCircuitoCompleto` / `existeCircuitoCompletoMasc` / `circuitoRec` | Son ejercicios de circuitos basados en aristas. La variante `Masc` usa `circuitoRec` para probar si se puede volver al inicio usando todas las aristas. |
| `generaCircuito`, `hayCaminoMarcado`, `hayCicloMarcado`, `cicloRec` | Buscan caminos o ciclos usando las aristas marcadas. |
| `countCaminoMasLargo` / `countCaminoMasLargoRec` | Exploran rutas para contar la longitud del camino más largo entre dos vértices. |
| `dijktra` / `verticeMenorPesoAcum` | Calculan distancias acumuladas desde un origen y eligen el siguiente vértice por el menor costo conocido. |
| `getShortWay` | Busca el camino con menos aristas entre dos vértices. Su versión recursiva descarta aristas de peso cero. |
| `prim`, `getAristaMenorPeso`, `getArbolPrim` | `prim` marca conexiones de menor peso para formar un árbol de expansión. `getAristaMenorPeso` busca la siguiente conexión candidata. `getArbolPrim` es un intento de representar el resultado como árbol. |
| `flujoMaximo`, `copiarPesoaPesoAux`, `getAristasMayorPesoFF` | Copian capacidades a un peso auxiliar, buscan rutas por donde todavía puede pasar flujo y descuentan lo enviado. |
| `obtenerSolitarios`, `esGrafoNoDirigido`, `hayCamino(String, String)`, `estanTodosJuntos`, `getCaminoDijkstra` | En esta versión devuelven valores fijos o `null`. Son métodos pendientes. |
| `main()` | Contiene pruebas de los algoritmos para ejecutarlas desde consola. |