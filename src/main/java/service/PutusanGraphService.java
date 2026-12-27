
package service;

import datastructure.DynamicArray;
import graph.Graph;
import model.Putusan;

import java.util.Locale;

public class PutusanGraphService {

    // Membentuk Graph dari kumpulan putusan
    public Graph<Putusan> buildGraph(DynamicArray<Putusan> data) {

        if (data == null) {
            throw new IllegalArgumentException(
                    "Data putusan tidak boleh null"
            );
        }

        Graph<Putusan> graph =
                new Graph<>(Putusan::getCaseId);

        // Tahap 1: memasukkan seluruh putusan sebagai vertex
        for (int i = 0; i < data.size(); i++) {
            Putusan putusan = data.get(i);

            if (!graph.addVertex(putusan)) {
                throw new IllegalArgumentException(
                        "Putusan null atau caseId duplikat: "
                                + (putusan == null
                                ? "null"
                                : putusan.getCaseId())
                );
            }
        }

        // Tahap 2: menghubungkan putusan yang memiliki kesamaan
        for (int i = 0; i < data.size(); i++) {
            Putusan putusan1 = data.get(i);

            for (int j = i + 1; j < data.size(); j++) {
                Putusan putusan2 = data.get(j);

                boolean jenisSama = isSame(
                        putusan1.getJenisNarkotika(),
                        putusan2.getJenisNarkotika()
                );

                boolean pasalSama = isSame(
                        putusan1.getPasalTerbukti(),
                        putusan2.getPasalTerbukti()
                );

                if (jenisSama || pasalSama) {
                    graph.addEdge(
                            putusan1.getCaseId(),
                            putusan2.getCaseId()
                    );
                }
            }
        }

        return graph;
    }

    // Membandingkan dua atribut teks
    private boolean isSame(String value1, String value2) {

        if (value1 == null || value2 == null) {
            return false;
        }

        if (value1.isBlank() || value2.isBlank()) {
            return false;
        }

        return value1.trim().toLowerCase(Locale.ROOT)
                .equals(value2.trim().toLowerCase(Locale.ROOT));
    }
}
