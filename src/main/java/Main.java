import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        GrafoListaAdyacencia grafo = GrafoListaAdyacencia.crearGrafo();
        menu();
    }

    public static void menu() {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n#---GRAPH ANALYZER---");
            System.out.println("1. Nodo con mayor cantidad de conexiones");
            System.out.println("2. Recorrido de un nodo");
            System.out.println("3. Existencia de caminos entre nodos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    mostrarNodoConMasConexiones();
                    break;
                case 2:
                    recorridoDesdeNodo(5);
                case 4:
                    System.out.println("Adiós!!!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 4);

        scanner.close();
    }

    public static void mostrarNodoConMasConexiones() {
        int nodo = nodoConMasConexiones();
        System.out.println("Nodo con más conexiones: " + nodo);
        System.out.println("Cantidad de conexiones: " +
                GrafoListaAdyacencia.listaAdyacencia[nodo].size());
    }

    public static int nodoConMasConexiones() {
        int maxConexiones = -1;
        int nodoMax = -1;

        for (int v = 0; v < GrafoListaAdyacencia.vertices; v++) {
            int conexiones = GrafoListaAdyacencia.listaAdyacencia[v].size();
            if (conexiones > maxConexiones) {
                maxConexiones = conexiones;
                nodoMax = v;
            }
        }
        return nodoMax;
    }

    public static void recorridoDesdeNodo(int inicio) {
        boolean[] visitado = new boolean[GrafoListaAdyacencia.vertices];
        Queue<Integer> cola = new LinkedList<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.print("Recorrido BFS: ");

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.print(actual + " ");

            for (int vecino : GrafoListaAdyacencia.listaAdyacencia[actual]) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        System.out.println();
    }

    public static boolean existeCamino(int origen, int destino) {
        boolean[] visitado = new boolean[GrafoListaAdyacencia.vertices];
        Queue<Integer> cola = new LinkedList<>();

        visitado[origen] = true;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            if (actual == destino) {
                return true;
            }

            for (int vecino : GrafoListaAdyacencia.listaAdyacencia[actual]) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }

        return false;
    }
}