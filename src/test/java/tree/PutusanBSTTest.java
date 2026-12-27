
package tree;

import model.Putusan;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PutusanBSTTest {

    private Putusan buatPutusan(String caseId) {
        return new Putusan(
                caseId,
                "123/Pid.Sus/2025/PN Malang",
                "PN Malang",
                null,
                "T-001",
                "Sabu",
                2.5,
                "Pasal 112",
                "Pasal 112",
                60,
                48,
                1000000,
                "Barang bukti narkotika",
                "Memberatkan",
                "Meringankan",
                "Halaman 1-5"
        );
    }

    @Test
    void testInsertAndSize() {
        PutusanBST tree = new PutusanBST();

        assertTrue(tree.insert(buatPutusan("P003")));
        assertTrue(tree.insert(buatPutusan("P001")));
        assertTrue(tree.insert(buatPutusan("P002")));

        assertEquals(3, tree.size());
    }

    @Test
    void testSearch() {
        PutusanBST tree = new PutusanBST();

        tree.insert(buatPutusan("P001"));
        tree.insert(buatPutusan("P002"));

        Putusan hasil = tree.search("P002");

        assertNotNull(hasil);
        assertEquals("P002", hasil.getCaseId());
        assertNull(tree.search("P999"));
    }

    @Test
    void testSearchCaseInsensitive() {
        PutusanBST tree = new PutusanBST();

        tree.insert(buatPutusan("ABC001"));

        assertNotNull(tree.search("abc001"));
    }

    @Test
    void testRejectDuplicateCaseId() {
        PutusanBST tree = new PutusanBST();

        assertTrue(tree.insert(buatPutusan("P001")));
        assertFalse(tree.insert(buatPutusan("P001")));

        assertEquals(1, tree.size());
    }

    @Test
    void testDelete() {
        PutusanBST tree = new PutusanBST();

        tree.insert(buatPutusan("P002"));
        tree.insert(buatPutusan("P001"));
        tree.insert(buatPutusan("P003"));

        assertTrue(tree.delete("P002"));
        assertNull(tree.search("P002"));
        assertEquals(2, tree.size());
    }

    @Test
    void testDeleteNonExistingData() {
        PutusanBST tree = new PutusanBST();

        tree.insert(buatPutusan("P001"));

        assertFalse(tree.delete("P999"));
        assertEquals(1, tree.size());
    }
}
