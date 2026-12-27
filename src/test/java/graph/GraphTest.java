
package graph;

import model.Putusan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    private Graph<Putusan> graph;

    private Putusan buatPutusan(String caseId) {
        return new Putusan(
                caseId,
                "123/Pid.Sus/2025",
                "PN Malang",
                LocalDate.of(2025, 1, 1),
                "Terdakwa-" + caseId,
                "Sabu",
                10.0,
                "Pasal 112",
                "Pasal 112",
                60,
                48,
                100000000,
                "Sabu",
                "-",
                "-",
                "1"
        );
    }

    @BeforeEach
    void setUp() {
        graph = new Graph<>(Putusan::getCaseId);

        graph.addVertex(buatPutusan("P001"));
        graph.addVertex(buatPutusan("P002"));
        graph.addVertex(buatPutusan("P003"));
        graph.addVertex(buatPutusan("P004"));
    }

    @Test
    void testAddVertex() {
        assertEquals(4, graph.getVertexCount());

        assertTrue(graph.addVertex(buatPutusan("P005")));
        assertEquals(5, graph.getVertexCount());
    }

    @Test
    void testRejectDuplicateVertex() {
        assertFalse(graph.addVertex(buatPutusan("P001")));
        assertEquals(4, graph.getVertexCount());
    }

    @Test
    void testRejectNullVertex() {
        assertFalse(graph.addVertex(null));
        assertEquals(4, graph.getVertexCount());
    }

    @Test
    void testAddEdge() {
        assertTrue(graph.addEdge("P001", "P002"));

        assertEquals(1, graph.getEdgeCount());
        assertEquals(1, graph.getNeighbors("P001").size());
        assertEquals(1, graph.getNeighbors("P002").size());
    }

    @Test
    void testEdgeIsUndirected() {
        graph.addEdge("P001", "P002");

        assertEquals(
                "P002",
                graph.getNeighbors("P001").get(0).getCaseId()
        );

        assertEquals(
                "P001",
                graph.getNeighbors("P002").get(0).getCaseId()
        );
    }

    @Test
    void testRejectDuplicateEdge() {
        assertTrue(graph.addEdge("P001", "P002"));

        assertFalse(graph.addEdge("P001", "P002"));

        assertEquals(1, graph.getEdgeCount());
    }

    @Test
    void testRejectSelfLoop() {
        assertFalse(graph.addEdge("P001", "P001"));
        assertEquals(0, graph.getEdgeCount());
    }

    @Test
    void testRejectEdgeWithMissingVertex() {
        assertFalse(graph.addEdge("P001", "P999"));
        assertEquals(0, graph.getEdgeCount());
    }

    @Test
    void testRemoveEdge() {
        graph.addEdge("P001", "P002");

        assertTrue(graph.removeEdge("P001", "P002"));

        assertEquals(0, graph.getEdgeCount());
        assertEquals(0, graph.getNeighbors("P001").size());
        assertEquals(0, graph.getNeighbors("P002").size());
    }

    @Test
    void testRemoveVertex() {
        graph.addEdge("P001", "P002");
        graph.addEdge("P001", "P003");

        assertTrue(graph.removeVertex("P001"));

        assertEquals(3, graph.getVertexCount());
        assertEquals(0, graph.getEdgeCount());
        assertNull(graph.search("P001"));
    }

    @Test
    void testSearchVertex() {
        Putusan result = graph.search("P001");

        assertNotNull(result);
        assertEquals("P001", result.getCaseId());
    }

    @Test
    void testSearchMissingVertex() {
        assertNull(graph.search("P999"));
    }

    @Test
    void testIsolatedVertex() {
        assertEquals(0, graph.getNeighbors("P004").size());
        assertEquals(4, graph.getVertexCount());
    }

    @Test
    void testRemoveMissingVertex() {
        assertFalse(graph.removeVertex("P999"));
        assertEquals(4, graph.getVertexCount());
    }

    @Test
    void testEmptyGraph() {
        Graph<Putusan> emptyGraph =
                new Graph<>(Putusan::getCaseId);

        assertTrue(emptyGraph.isEmpty());
        assertEquals(0, emptyGraph.getVertexCount());
        assertEquals(0, emptyGraph.getEdgeCount());
    }
}
