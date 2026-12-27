
package tree;

import model.Putusan;
import repository.CsvReader;
import datastructure.DynamicArray;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TreePerformanceTest {

    private static final int JUMLAH_PENGULANGAN = 1000;

    @Test
    void testPerformaTree() throws IOException {

        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        assertEquals(50, data.size());

        int[] ukuranDataset = {10, 25, 50};

        System.out.println("\n===== ANALISIS PERFORMA TREE =====");

        for (int jumlah : ukuranDataset) {

            BinarySearchTree<Putusan> bst =
                    new BinarySearchTree<>(
                            (a, b) -> a.getCaseId()
                                    .compareToIgnoreCase(b.getCaseId())
                    );

            // Memasukkan data sesuai urutan CSV
            for (int i = 0; i < jumlah; i++) {
                assertTrue(bst.insert(data.get(i)));
            }

            // Target pencarian adalah data terakhir
            String target = data.get(jumlah - 1).getCaseId();

            // Menghitung perbandingan Linear Search
            int linearComparisons = 0;
            Putusan hasilLinear = null;

            for (int i = 0; i < jumlah; i++) {
                linearComparisons++;

                if (data.get(i).getCaseId()
                        .equalsIgnoreCase(target)) {
                    hasilLinear = data.get(i);
                    break;
                }
            }

            // Menghitung perbandingan BST
            bst.resetComparisons();

            Putusan hasilBST = bst.search(
                    buatKunci(data.get(jumlah - 1))
            );

            int bstComparisons = bst.getComparisons();

            assertNotNull(hasilLinear);
            assertNotNull(hasilBST);

            // Mengukur waktu Linear Search
            long mulaiLinear = System.nanoTime();

            for (int i = 0; i < JUMLAH_PENGULANGAN; i++) {
                for (int j = 0; j < jumlah; j++) {
                    if (data.get(j).getCaseId()
                            .equalsIgnoreCase(target)) {
                        break;
                    }
                }
            }

            long waktuLinear =
                    System.nanoTime() - mulaiLinear;

            // Mengukur waktu BST Search
            long mulaiBST = System.nanoTime();

            for (int i = 0; i < JUMLAH_PENGULANGAN; i++) {
                bst.search(buatKunci(data.get(jumlah - 1)));
            }

            long waktuBST =
                    System.nanoTime() - mulaiBST;

            // Menampilkan hasil
            System.out.println("\nJumlah data       : " + jumlah);
            System.out.println("Tinggi BST        : " + bst.height());
            System.out.println("Linear Search     : "
                    + linearComparisons + " perbandingan");
            System.out.println("BST Search        : "
                    + bstComparisons + " perbandingan");
            System.out.println("Waktu Linear      : "
                    + waktuLinear / JUMLAH_PENGULANGAN + " ns/search");
            System.out.println("Waktu BST         : "
                    + waktuBST / JUMLAH_PENGULANGAN + " ns/search");
        }
    }

    private Putusan buatKunci(Putusan putusan) {
        return putusan;
    }
}
