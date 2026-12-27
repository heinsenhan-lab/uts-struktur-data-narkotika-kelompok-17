
package tree;

import model.Putusan;
import repository.CsvReader;
import datastructure.DynamicArray;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PerbandinganPencarianTest {

    @Test
    void bandingkanLinearSearchDanBST() throws IOException {

        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        PutusanBST bst = new PutusanBST();

        // Memasukkan seluruh data ke BST
        for (int i = 0; i < data.size(); i++) {
            bst.insert(data.get(i));
        }

        // Menggunakan data terakhir sebagai target pencarian
        String target = data.get(data.size() - 1).getCaseId();

        // Linear Search
        int linearComparisons = 0;
        Putusan hasilLinear = null;

        for (int i = 0; i < data.size(); i++) {
            linearComparisons++;

            if (data.get(i).getCaseId().equalsIgnoreCase(target)) {
                hasilLinear = data.get(i);
                break;
            }
        }

        // BST Search
        bst.resetComparisons();
        Putusan hasilBST = bst.search(target);

        int bstComparisons = bst.getComparisons();

        // Memastikan hasil pencarian sama
        assertNotNull(hasilLinear);
        assertNotNull(hasilBST);

        assertEquals(
                hasilLinear.getCaseId(),
                hasilBST.getCaseId()
        );

        // Menampilkan hasil perbandingan
        System.out.println("\n=== PERBANDINGAN PENCARIAN ===");
        System.out.println("Jumlah data       : " + data.size());
        System.out.println("Target pencarian  : " + target);
        System.out.println("Linear Search     : "
                + linearComparisons + " perbandingan");
        System.out.println("BST Search        : "
                + bstComparisons + " perbandingan");
        System.out.println("Tinggi BST        : " + bst.height());
    }
}
