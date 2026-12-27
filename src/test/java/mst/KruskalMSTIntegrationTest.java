package mst;

import graph.Graph;
import model.Putusan;
import repository.CsvReader;
import service.PutusanGraphService;
import datastructure.DynamicArray;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class KruskalMSTIntegrationTest {

    @Test
    void testKruskalPada50DataPutusan() throws IOException {
        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        PutusanGraphService service = new PutusanGraphService();
        Graph<Putusan> graph = service.buildGraph(data);

        KruskalResult<Putusan> result =
                new KruskalMST().findMST(graph);

        System.out.println("=== HASIL KRUSKAL MST ===");
        System.out.println("Jumlah vertex       : " + graph.getVertexCount());
        System.out.println("Jumlah edge awal    : " + graph.getEdgeCount());
        System.out.println("Edge terpilih       : " + result.getSelectedEdges().size());
        System.out.println("Edge ditolak        : " + result.getRejectedEdges().size());
        System.out.println("Total bobot MST     : " + result.getTotalWeight());
        System.out.println("Jumlah komponen     : " + result.getComponentCount());

        System.out.println("\n=== EDGE TERPILIH ===");
        for (int i = 0; i < result.getSelectedEdges().size(); i++) {
            System.out.println(result.getSelectedEdges().get(i));
        }

        System.out.println("\n=== EDGE DITOLAK ===");
        for (int i = 0; i < result.getRejectedEdges().size(); i++) {
            System.out.println(result.getRejectedEdges().get(i));
        }

        assertEquals(50, graph.getVertexCount());

        assertEquals(
                graph.getVertexCount() - result.getComponentCount(),
                result.getSelectedEdges().size()
        );

        assertTrue(result.getTotalWeight() >= 0);
    }
}