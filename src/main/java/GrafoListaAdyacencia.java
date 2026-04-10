import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GrafoListaAdyacencia {
    static int vertices;
    static List<Integer>[] listaAdyacencia;

    public GrafoListaAdyacencia(int vert) {
        this.vertices = vert;
        listaAdyacencia = new ArrayList[vert];
        for (int v = 0; v < vert; v++) {
            listaAdyacencia[v] = new ArrayList<>();
        }
    }

    public static void agregarConexion(int nodoInicio, int nodoFinal) {
        listaAdyacencia[nodoInicio].add(nodoFinal); // Es grafo dirigido, así que va en una sola dirección
    }

    public static void cargarGrafoDesdeArchivo(String archivo) {
        // Primero se va a leer el archivo txt con la lista de adyacencia de los nodos
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {

            // El archivo no empieza con los nodos, sino que tiene texto inicialmente
            // Se necesita skippear -saltar- la primera línea para despues imprimir las relaciones entre nodos
            lector.readLine();
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] arista = linea.split(" ");
                int inicio = Integer.parseInt(arista[1]); // Se empieza con 1 porque la posición 0 en el texto es el número de la arista que tiene el grafo
                int fin = Integer.parseInt(arista[2]);
                agregarConexion(inicio, fin);
            }
    } catch (IOException errorInterrupcion) { // El proceso puede interrumpirse antes
        errorInterrupcion.printStackTrace();
        }
    }

    public static void imprimirGrafo() {
        for (int v = 0; v < vertices; v++) {
            System.out.print("Nodo " + v + ":");
            for (int nodoAdyacente : listaAdyacencia[v]) {
                System.out.print(" -> " + nodoAdyacente);
            }
            System.out.println("");
        }
    }

    public static GrafoListaAdyacencia crearGrafo() {
        int verticesGrafo = 150;
        GrafoListaAdyacencia grafo = new GrafoListaAdyacencia(verticesGrafo);
        grafo.cargarGrafoDesdeArchivo("taller1_nodos.txt");
        grafo.imprimirGrafo();
        return grafo;
    }
}