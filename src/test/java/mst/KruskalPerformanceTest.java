
package mst;

import datastructure.DynamicArray;
import graph.Graph;
import model.Putusan;
import org.junit.jupiter.api.Test;
import repository.CsvReader;
import service.PutusanGraphService;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class KruskalPerformanceTest {

    @Test
    void testPerformaKruskal() throws IOException {

        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        assertEquals(50, data.size());

        int[] ukuranDataset = {10, 25, 50};

        System.out.println("\n===== ANALISIS PERFORMA KRUSKAL MST =====");

        for (int jumlah : ukuranDataset) {

            DynamicArray<Putusan> subset = new DynamicArray<>();

            for (int i = 0; i < jumlah; i++) {
                subset.add(data.get(i));
            }

            PutusanGraphService service =
                    new PutusanGraphService();

            Graph<Putusan> graph = service.buildGraph(subset);

            KruskalMST kruskal = new KruskalMST();

            long mulai = System.nanoTime();

            KruskalResult<Putusan> hasil =
                    kruskal.findMST(graph);

            long selesai = System.nanoTime();

            int vertex = graph.getVertexCount();
            int edge = graph.getEdgeCount();
            int terpilih = hasil.getSelectedEdges().size();
            int ditolak = hasil.getRejectedEdges().size();
            int komponen = hasil.getComponentCount();

            assertEquals(jumlah, vertex);
            assertEquals(vertex - komponen, terpilih);
            assertEquals(edge, terpilih + ditolak);

            System.out.println("\nJumlah data       : " + jumlah);
            System.out.println("Jumlah vertex     : " + vertex);
            System.out.println("Jumlah edge       : " + edge);
            System.out.println("Edge terpilih     : " + terpilih);
            System.out.println("Edge ditolak      : " + ditolak);
            System.out.println("Jumlah komponen   : " + komponen);
            System.out.println("Total bobot MST   : " + hasil.getTotalWeight());
            System.out.println("Waktu eksekusi    : " + (selesai - mulai) + " ns");
        }
    }
}
