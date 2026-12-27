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
}