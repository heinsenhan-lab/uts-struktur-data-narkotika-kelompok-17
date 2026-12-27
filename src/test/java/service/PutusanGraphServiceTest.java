
package service;

import graph.GraphTraversal;
import datastructure.DynamicArray;
import graph.Graph;
import model.Putusan;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import repository.CsvReader;

import static org.junit.jupiter.api.Assertions.*;

class PutusanGraphServiceTest {

    @Test
    void testBuildGraphFrom50Decisions() throws IOException {

        CsvReader reader = new CsvReader();

        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        PutusanGraphService service =
                new PutusanGraphService();

        Graph<Putusan> graph =
                service.buildGraph(data);

        assertEquals(50, data.size());
        assertEquals(50, graph.getVertexCount());

        assertTrue(graph.getEdgeCount() >= 0);

        System.out.println("=== HASIL INTEGRASI GRAPH ===");
        System.out.println("Jumlah putusan : " + data.size());
        System.out.println("Jumlah vertex  : " + graph.getVertexCount());
        System.out.println("Jumlah edge    : " + graph.getEdgeCount());

        System.out.println("\n=== DAFTAR HUBUNGAN GRAPH ===");

        for (int i = 0; i < graph.getVertexCount(); i++) {
            Putusan putusan = graph.getVertices().get(i);

            System.out.print(putusan.getCaseId() + " -> ");

            for (int j = 0; j < graph.getNeighbors(putusan.getCaseId()).size(); j++) {
                Putusan tetangga =
                        graph.getNeighbors(putusan.getCaseId()).get(j);

                System.out.print(tetangga.getCaseId() + " ");
            }

            System.out.println();
        }
    }

    @Test
    void testBFSdanDFS50Data() throws IOException {
        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        PutusanGraphService service = new PutusanGraphService();
        Graph<Putusan> graph = service.buildGraph(data);

        GraphTraversal<Putusan> traversal =
                new GraphTraversal<>();

        String startKey = data.get(0).getCaseId();

        DynamicArray<Putusan> bfs =
                traversal.bfs(graph, startKey);

        DynamicArray<Putusan> dfs =
                traversal.dfs(graph, startKey);

        System.out.println("\n=== HASIL BFS DAN DFS DATA ASLI ===");
        System.out.println("Titik awal       : " + startKey);
        System.out.println("Jumlah vertex    : " + graph.getVertexCount());
        System.out.println("Jumlah edge      : " + graph.getEdgeCount());
        System.out.println("Vertex BFS       : " + bfs.size());
        System.out.println("Vertex DFS       : " + dfs.size());

        assertTrue(bfs.size() >= 1);
        assertTrue(dfs.size() >= 1);
        assertEquals(bfs.size(), dfs.size());
    }
}