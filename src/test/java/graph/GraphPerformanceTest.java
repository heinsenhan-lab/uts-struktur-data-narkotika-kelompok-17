package graph;

import datastructure.DynamicArray;
import model.Putusan;
import org.junit.jupiter.api.Test;
import repository.CsvReader;
import service.PutusanGraphService;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GraphPerformanceTest {

    @Test
    void testPerformaGraph() throws IOException {

        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        assertEquals(50, data.size());

        int[] ukuranDataset = {10, 25, 50};

        System.out.println("\n===== ANALISIS PERFORMA GRAPH =====");

        for (int jumlah : ukuranDataset) {

            DynamicArray<Putusan> subset = new DynamicArray<>();

            for (int i = 0; i < jumlah; i++) {
                subset.add(data.get(i));
            }

            PutusanGraphService service =
                    new PutusanGraphService();

            Graph<Putusan> graph = service.buildGraph(subset);

            assertEquals(jumlah, graph.getVertexCount());

            String startKey = subset.get(0).getCaseId();

            GraphTraversal<Putusan> traversal =
                    new GraphTraversal<>();

            DynamicArray<Putusan> hasilBFS =
                    traversal.bfs(graph, startKey);

            int bfsVertices = traversal.getVisitedVertexCount();
            int bfsEdges = traversal.getExaminedEdgeCount();

            DynamicArray<Putusan> hasilDFS =
                    traversal.dfs(graph, startKey);

            int dfsVertices = traversal.getVisitedVertexCount();
            int dfsEdges = traversal.getExaminedEdgeCount();

            assertEquals(hasilBFS.size(), bfsVertices);
            assertEquals(hasilDFS.size(), dfsVertices);

            System.out.println("\nJumlah data       : " + jumlah);
            System.out.println("Jumlah vertex     : " + graph.getVertexCount());
            System.out.println("Jumlah edge       : " + graph.getEdgeCount());

            System.out.println("--- BFS ---");
            System.out.println("Vertex dikunjungi : " + bfsVertices);
            System.out.println("Edge diperiksa    : " + bfsEdges);
            System.out.println("Hasil traversal   : " + hasilBFS.size());

            System.out.println("--- DFS ---");
            System.out.println("Vertex dikunjungi : " + dfsVertices);
            System.out.println("Edge diperiksa    : " + dfsEdges);
            System.out.println("Hasil traversal   : " + hasilDFS.size());
        }
    }
}