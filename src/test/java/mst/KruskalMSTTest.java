package mst;

import graph.Graph;
import model.Putusan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class KruskalMSTTest {

    private Putusan buatPutusan(String id, int vonis) {
        return new Putusan(
                id,
                "001/Pid.Sus/2026/PN",
                "PN Malang",
                LocalDate.of(2026, 1, 1),
                "Terdakwa-" + id,
                "Sabu",
                10.0,
                "Pasal 112",
                "Pasal 112",
                vonis,
                vonis,
                1000000L,
                "Barang bukti",
                "Keadaan memberatkan",
                "Keadaan meringankan",
                "1"
        );
    }

    @Test
    void testKruskalMemilihEdgeDenganBobotMinimum() {
        Putusan a = buatPutusan("A", 10);
        Putusan b = buatPutusan("B", 20);
        Putusan c = buatPutusan("C", 30);
        Putusan d = buatPutusan("D", 50);

        Graph<Putusan> graph = new Graph<>(Putusan::getCaseId);

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");

        KruskalResult<Putusan> result =
                new KruskalMST().findMST(graph);

        assertEquals(3, result.getSelectedEdges().size());
        assertEquals(2, result.getRejectedEdges().size());
        assertEquals(40, result.getTotalWeight());
        assertEquals(1, result.getComponentCount());
    }

    @Test
    void testGraphDenganVertexTerisolasi() {
        Putusan a = buatPutusan("A", 10);
        Putusan b = buatPutusan("B", 20);
        Putusan c = buatPutusan("C", 30);

        Graph<Putusan> graph = new Graph<>(Putusan::getCaseId);

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);

        graph.addEdge("A", "B");

        KruskalResult<Putusan> result =
                new KruskalMST().findMST(graph);

        assertEquals(1, result.getSelectedEdges().size());
        assertEquals(0, result.getRejectedEdges().size());
        assertEquals(2, result.getComponentCount());
    }

    @Test
    void testGraphKosong() {
        Graph<Putusan> graph = new Graph<>(Putusan::getCaseId);

        KruskalResult<Putusan> result =
                new KruskalMST().findMST(graph);

        assertEquals(0, result.getSelectedEdges().size());
        assertEquals(0, result.getTotalWeight());
        assertEquals(0, result.getComponentCount());
    }
    @Test
    void testMSTDenganEnamVertexDanPembuktianBobotMinimum() {
        Putusan a = buatPutusan("A", 10);
        Putusan b = buatPutusan("B", 20);
        Putusan c = buatPutusan("C", 30);
        Putusan d = buatPutusan("D", 40);
        Putusan e = buatPutusan("E", 50);
        Putusan f = buatPutusan("F", 60);

        Graph<Putusan> graph = new Graph<>(Putusan::getCaseId);

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);
        graph.addVertex(e);
        graph.addVertex(f);

        // Edge utama dengan bobot 10.
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");
        graph.addEdge("D", "E");
        graph.addEdge("E", "F");

        // Edge tambahan untuk menguji pembentukan siklus.
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "E");
        graph.addEdge("D", "F");
        graph.addEdge("A", "F");

        KruskalResult<Putusan> result =
                new KruskalMST().findMST(graph);

        assertEquals(6, graph.getVertexCount());
        assertEquals(10, graph.getEdgeCount());

        assertEquals(5, result.getSelectedEdges().size());
        assertEquals(5, result.getRejectedEdges().size());
        assertEquals(50, result.getTotalWeight());
        assertEquals(1, result.getComponentCount());

        // Pembuktian manual:
        // Graph memiliki 6 vertex sehingga MST membutuhkan 5 edge.
        // Setiap edge memiliki bobot minimal 10.
        // Maka batas minimum bobot adalah 5 x 10 = 50.
        // Kruskal menghasilkan total bobot 50.
        assertEquals(
                5 * 10,
                result.getTotalWeight()
        );
    }

    @Test
    void testMinimumSpanningForestDenganDuaKomponen() {
        Putusan a = buatPutusan("A", 10);
        Putusan b = buatPutusan("B", 20);
        Putusan c = buatPutusan("C", 30);
        Putusan d = buatPutusan("D", 40);
        Putusan e = buatPutusan("E", 50);
        Putusan f = buatPutusan("F", 60);

        Graph<Putusan> graph = new Graph<>(Putusan::getCaseId);

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);
        graph.addVertex(e);
        graph.addVertex(f);

        graph.addEdge("A", "B");
        graph.addEdge("B", "C");

        graph.addEdge("D", "E");
        graph.addEdge("E", "F");

        KruskalResult<Putusan> result =
                new KruskalMST().findMST(graph);

        assertEquals(2, result.getComponentCount());
        assertEquals(4, result.getSelectedEdges().size());

        // Rumus forest: jumlah edge = n - k
        // n = 6 vertex, k = 2 komponen.
        assertEquals(
                graph.getVertexCount() - result.getComponentCount(),
                result.getSelectedEdges().size()
        );

        assertEquals(40, result.getTotalWeight());
    }
}