
package tree;

import model.Putusan;
import repository.CsvReader;
import datastructure.DynamicArray;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PutusanBSTIntegrationTest {

    @Test
    void testIntegrasiDengan50DataCSV() throws IOException {

        // Membaca dataset CSV
        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        // Memastikan dataset berisi 50 putusan
        assertEquals(50, data.size());

        // Memasukkan seluruh data ke BST
        PutusanBST bst = new PutusanBST();

        for (int i = 0; i < data.size(); i++) {
            assertTrue(
                    bst.insert(data.get(i)),
                    "Gagal memasukkan data ke-" + i
            );
        }

        // Memastikan seluruh data berhasil masuk
        assertEquals(50, bst.size());

        // Memastikan seluruh data dapat ditemukan kembali
        for (int i = 0; i < data.size(); i++) {
            Putusan putusan = data.get(i);

            Putusan hasil = bst.search(putusan.getCaseId());

            assertNotNull(
                    hasil,
                    "Data tidak ditemukan: " + putusan.getCaseId()
            );

            assertEquals(
                    putusan.getCaseId(),
                    hasil.getCaseId()
            );
        }

        // Menampilkan informasi pengujian
        System.out.println("=== HASIL INTEGRASI BST ===");
        System.out.println("Jumlah data CSV : " + data.size());
        System.out.println("Jumlah data BST : " + bst.size());
        System.out.println("Tinggi BST      : " + bst.height());
        System.out.println("Semua data berhasil ditemukan.");
    }
}
