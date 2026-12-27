
package graph;

import model.Putusan;
import org.junit.jupiter.api.Test;
import datastructure.DynamicArray;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GraphTraversalTest {

    private Putusan buatPutusan(String id) {
        return new Putusan(
                id,
                "001/Pid.Sus/2025",
                "Pengadilan Negeri",
                LocalDate.of(2025, 1, 1),
                "Terdakwa-" + id,
                "Sabu",
                10.0,
                "Pasal 112",
                "Pasal 112",
                60,
                48,
                1000000,
                "Barang bukti",
                "-",
                "-",
                "1"
        );
    }

    private Graph<Putusan> buatGraph() {
        Graph<Putusan> graph = new Graph<>(Putusan::getCaseId);

        graph.addVertex(buatPutusan("A"));
        graph.addVertex(buatPutusan("B"));
        graph.addVertex(buatPutusan("C"));
        graph.addVertex(buatPutusan("D"));
        graph.addVertex(buatPutusan("E"));

        // Komponen pertama: A, B, C, D
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");

        // E merupakan vertex terisolasi

        return graph;
    }

    private String hasilTraversal(DynamicArray<Putusan> hasil) {
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < hasil.size(); i++) {
            if (i > 0) {
                output.append(" -> ");
            }

            output.append(hasil.get(i).getCaseId());
        }

        return output.toString();
    }

    @Test
    void testBFS() {
        Graph<Putusan> graph = buatGraph();
        GraphTraversal<Putusan> traversal = new GraphTraversal<>();

        DynamicArray<Putusan> hasil = traversal.bfs(graph, "A");

        assertEquals("A -> B -> C -> D", hasilTraversal(hasil));

        System.out.println("Hasil BFS : " + hasilTraversal(hasil));
    }

    @Test
    void testDFS() {
        Graph<Putusan> graph = buatGraph();
        GraphTraversal<Putusan> traversal = new GraphTraversal<>();

        DynamicArray<Putusan> hasil = traversal.dfs(graph, "A");

        assertEquals("A -> B -> D -> C", hasilTraversal(hasil));

        System.out.println("Hasil DFS : " + hasilTraversal(hasil));
    }

    @Test
    void testTraversalDariVertexTerisolasi() {
        Graph<Putusan> graph = buatGraph();
        GraphTraversal<Putusan> traversal = new GraphTraversal<>();

        DynamicArray<Putusan> bfs = traversal.bfs(graph, "E");
        DynamicArray<Putusan> dfs = traversal.dfs(graph, "E");

        assertEquals(1, bfs.size());
        assertEquals(1, dfs.size());

        assertEquals("E", hasilTraversal(bfs));
        assertEquals("E", hasilTraversal(dfs));
    }

    @Test
    void testStartVertexTidakDitemukan() {
        Graph<Putusan> graph = buatGraph();
        GraphTraversal<Putusan> traversal = new GraphTraversal<>();

        assertEquals(0, traversal.bfs(graph, "Z").size());
        assertEquals(0, traversal.dfs(graph, "Z").size());
    }
}
