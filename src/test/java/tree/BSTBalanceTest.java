
package tree;

import model.Putusan;
import repository.CsvReader;
import datastructure.DynamicArray;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BSTBalanceTest {

    @Test
    void bandingkanUrutanPenyisipan() throws IOException {

        CsvReader reader = new CsvReader();
        DynamicArray<Putusan> data =
                reader.readCsv("data/putusan-50.csv");

        assertEquals(50, data.size());

        Comparator<Putusan> comparator =
                (a, b) -> a.getCaseId()
                        .compareToIgnoreCase(b.getCaseId());

        // BST pertama: urutan asli CSV
        BinarySearchTree<Putusan> bstAsli =
                new BinarySearchTree<>(comparator);

        for (int i = 0; i < data.size(); i++) {
            bstAsli.insert(data.get(i));
        }

        // Salin data dan urutkan berdasarkan caseId
        List<Putusan> dataUrut = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            dataUrut.add(data.get(i));
        }

        dataUrut.sort(comparator);

        // BST kedua: penyisipan dengan metode median
        BinarySearchTree<Putusan> bstSeimbang =
                new BinarySearchTree<>(comparator);

        insertMedian(bstSeimbang, dataUrut, 0,
                dataUrut.size() - 1);

        System.out.println("\n=== PERBANDINGAN BENTUK BST ===");

        System.out.println("Jumlah data       : " + data.size());

        System.out.println("\nBST urutan asli:");
        System.out.println("Jumlah node       : " + bstAsli.size());
        System.out.println("Tinggi pohon      : " + bstAsli.height());

        System.out.println("\nBST urutan median:");
        System.out.println("Jumlah node       : " + bstSeimbang.size());
        System.out.println("Tinggi pohon      : " + bstSeimbang.height());

        assertEquals(50, bstAsli.size());
        assertEquals(50, bstSeimbang.size());
        assertEquals(
                bstAsli.inorder().size(),
                bstSeimbang.inorder().size()
        );
    }

    private void insertMedian(
            BinarySearchTree<Putusan> tree,
            List<Putusan> data,
            int awal,
            int akhir
    ) {
        if (awal > akhir) {
            return;
        }

        int tengah = (awal + akhir) / 2;

        tree.insert(data.get(tengah));

        insertMedian(tree, data, awal, tengah - 1);
        insertMedian(tree, data, tengah + 1, akhir);
    }
}
