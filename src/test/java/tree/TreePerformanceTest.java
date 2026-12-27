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

            AVLTree<Putusan> avl =
                    new AVLTree<>(
                            (a, b) -> a.getCaseId()
                                    .compareToIgnoreCase(b.getCaseId())
                    );

            // Memasukkan data ke BST dan AVL
            for (int i = 0; i < jumlah; i++) {
                assertTrue(bst.insert(data.get(i)));
                assertTrue(avl.insert(data.get(i)));
            }

            // Target pencarian
            Putusan target = data.get(jumlah - 1);

            // Linear Search
            int linearComparisons = 0;
            Putusan hasilLinear = null;

            for (int i = 0; i < jumlah; i++) {
                linearComparisons++;

                if (data.get(i).getCaseId()
                        .equalsIgnoreCase(target.getCaseId())) {
                    hasilLinear = data.get(i);
                    break;
                }
            }

            // BST Search
            bst.resetComparisons();

            Putusan hasilBST = bst.search(target);
            int bstComparisons = bst.getComparisons();

            // AVL Search
            avl.resetComparisons();

            Putusan hasilAVL = avl.search(target);
            int avlComparisons = avl.getComparisons();

            // Validasi pencarian
            assertNotNull(hasilLinear);
            assertNotNull(hasilBST);
            assertNotNull(hasilAVL);

            // Mengukur waktu Linear Search
            long mulaiLinear = System.nanoTime();

            for (int i = 0; i < JUMLAH_PENGULANGAN; i++) {
                for (int j = 0; j < jumlah; j++) {
                    if (data.get(j).getCaseId()
                            .equalsIgnoreCase(target.getCaseId())) {
                        break;
                    }
                }
            }

            long waktuLinear = System.nanoTime() - mulaiLinear;

            // Mengukur waktu BST Search
            long mulaiBST = System.nanoTime();

            for (int i = 0; i < JUMLAH_PENGULANGAN; i++) {
                bst.search(target);
            }

            long waktuBST = System.nanoTime() - mulaiBST;

            // Mengukur waktu AVL Search
            long mulaiAVL = System.nanoTime();

            for (int i = 0; i < JUMLAH_PENGULANGAN; i++) {
                avl.search(target);
            }

            long waktuAVL = System.nanoTime() - mulaiAVL;

            // Menampilkan hasil
            System.out.println("\nJumlah data       : " + jumlah);

            System.out.println("--- Binary Search Tree ---");
            System.out.println("Tinggi BST        : " + bst.height());
            System.out.println("Perbandingan BST  : "
                    + bstComparisons);
            System.out.println("Waktu BST         : "
                    + waktuBST / JUMLAH_PENGULANGAN + " ns/search");

            System.out.println("--- AVL Tree ---");
            System.out.println("Tinggi AVL        : " + avl.height());
            System.out.println("Perbandingan AVL  : "
                    + avlComparisons);
            System.out.println("Rotasi AVL        : "
                    + avl.getTotalRotations());
            System.out.println("Waktu AVL         : "
                    + waktuAVL / JUMLAH_PENGULANGAN + " ns/search");

            System.out.println("--- Linear Search ---");
            System.out.println("Perbandingan      : "
                    + linearComparisons);
            System.out.println("Waktu Linear      : "
                    + waktuLinear / JUMLAH_PENGULANGAN + " ns/search");
        }
    }
}