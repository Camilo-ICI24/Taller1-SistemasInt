import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Test {
    public static void main(String[] args) {
        Map<Integer, List<Integer>> grafo = new HashMap<>();
        String archivo = "taller1_nodos.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(" ");
                if (partes.length == 2) {
                    int origen = Integer.parseInt(partes[0]);
                    int destino = Integer.parseInt(partes[1]);

                    grafo.putIfAbsent(origen, new ArrayList<>());
                    grafo.get(origen).add(destino);

                    grafo.putIfAbsent(destino, new ArrayList<>());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }

        System.out.println("Grafo Dirigido:");
        for (var entry : grafo.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}