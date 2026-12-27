
package service;

import datastructure.DynamicArray;
import model.Putusan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PutusanDataManagerTest {

    private Putusan buatPutusan(
            String caseId,
            String narkotika,
            String pasal,
            int vonis
    ) {
        return new Putusan(
                caseId,
                "001/Pid.Sus/2025/PN",
                "Pengadilan Negeri",
                LocalDate.of(2025, 1, 1),
                "Terdakwa-" + caseId,
                narkotika,
                10.0,
                pasal,
                pasal,
                20,
                vonis,
                1000000,
                "Barang bukti",
                "Keadaan memberatkan",
                "Keadaan meringankan",
                "Halaman 1"
        );
    }

    private DynamicArray<Putusan> buatData() {
        DynamicArray<Putusan> data = new DynamicArray<>();

        data.add(buatPutusan("P001", "Ganja", "Pasal 111", 10));
        data.add(buatPutusan("P002", "Ganja", "Pasal 112", 20));
        data.add(buatPutusan("P003", "Kokain", "Pasal 111", 40));

        return data;
    }

    @Test
    void testIntegrasiSeluruhStrukturData() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        assertEquals(3, manager.size());

        assertEquals(3, manager.getBinaryTree().size());
        assertEquals(3, manager.getBst().size());
        assertEquals(3, manager.getAvlTree().size());

        assertEquals(3, manager.getGraph().getVertexCount());

        assertNotNull(manager.getMstResult());
        assertEquals(1, manager.getMstResult().getComponentCount());
        assertEquals(2,
                manager.getMstResult().getSelectedEdges().size());
        assertEquals(40, manager.getMstResult().getTotalWeight());
    }

    @Test
    void testBFS() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        DynamicArray<Putusan> hasil = manager.bfs("P001");

        assertEquals(3, hasil.size());
        assertEquals("P001", hasil.get(0).getCaseId());
    }

    @Test
    void testDFS() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        DynamicArray<Putusan> hasil = manager.dfs("P001");

        assertEquals(3, hasil.size());
        assertEquals("P001", hasil.get(0).getCaseId());
    }

    @Test
    void testDataKosong() {
        DynamicArray<Putusan> data = new DynamicArray<>();

        PutusanDataManager manager =
                new PutusanDataManager(data);

        assertEquals(0, manager.size());
        assertEquals(0, manager.getGraph().getVertexCount());
        assertEquals(0, manager.getMstResult().getSelectedEdges().size());
    }

    @Test
    void testGetDataTidakMengubahDataInternal() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        // Ambil salinan data dari manager.
        DynamicArray<Putusan> dataSalinan = manager.getData();

        // Ubah objek pada data salinan.
        dataSalinan.get(0).setCaseId("P999");

        // Pastikan data internal manager tidak berubah.
        DynamicArray<Putusan> dataAsli = manager.getData();

        assertEquals("P001", dataAsli.get(0).getCaseId());
        assertEquals(3, manager.size());
    }

    @Test
    void testConstructorTidakMenggunakanReferensiDataLuar() {
        DynamicArray<Putusan> dataAwal = buatData();

        PutusanDataManager manager =
                new PutusanDataManager(dataAwal);

        // Ubah objek dari data awal setelah manager dibuat.
        dataAwal.get(0).setCaseId("P999");

        // Data internal manager seharusnya tetap sama.
        assertEquals("P001", manager.getData().get(0).getCaseId());
    }


    @Test
    void testGetterStrukturTidakMengubahDataInternal() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        // Ubah objek melalui Binary Tree.
        manager.getBinaryTree()
                .levelOrder()
                .get(0)
                .setCaseId("P999");

        // Ubah objek melalui Graph.
        manager.getGraph()
                .getVertices()
                .get(0)
                .setCaseId("P888");

        // Ubah objek melalui BFS.
        manager.bfs("P001")
                .get(0)
                .setCaseId("P777");

        // Pastikan data internal tetap utuh.
        assertEquals("P001", manager.getData().get(0).getCaseId());
        assertEquals(3, manager.size());
    }

    @Test
    void testGetterBstDanAvlTidakMengubahDataInternal() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        manager.getBst()
                .search("P001")
                .setCaseId("P999");

        manager.getAvlTree()
                .search(buatPutusan("P001", "Ganja", "Pasal 111", 10))
                .setCaseId("P888");

        assertEquals("P001", manager.getData().get(0).getCaseId());
    }

    @Test
    void testDFSResultTidakMengubahDataInternal() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        manager.dfs("P001")
                .get(0)
                .setCaseId("P999");

        assertEquals("P001", manager.getData().get(0).getCaseId());
    }

    @Test
    void testTambahPutusanMemperbaruiSeluruhStruktur() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        Putusan baru = buatPutusan(
                "P004", "Kokain", "Pasal 112", 30
        );

        assertTrue(manager.tambahPutusan(baru));

        assertEquals(4, manager.size());
        assertEquals(4, manager.getData().size());
        assertEquals(4, manager.getBinaryTree().size());
        assertEquals(4, manager.getBst().size());
        assertEquals(4, manager.getAvlTree().size());
        assertEquals(4, manager.getGraph().getVertexCount());

        assertNotNull(manager.getBst().search("P004"));
    }

    @Test
    void testTambahPutusanMenolakCaseIdDuplikat() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        Putusan duplikat = buatPutusan(
                "P001", "Kokain", "Pasal 999", 50
        );

        assertFalse(manager.tambahPutusan(duplikat));

        assertEquals(3, manager.size());
        assertEquals(3, manager.getGraph().getVertexCount());
    }

    @Test
    void testHapusPutusanMemperbaruiSeluruhStruktur() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        assertTrue(manager.hapusPutusan("P002"));

        assertEquals(2, manager.size());
        assertEquals(2, manager.getBinaryTree().size());
        assertEquals(2, manager.getBst().size());
        assertEquals(2, manager.getAvlTree().size());
        assertEquals(2, manager.getGraph().getVertexCount());

        assertNull(manager.getBst().search("P002"));
        assertEquals(1, manager.getMstResult().getSelectedEdges().size());
        assertEquals(30, manager.getMstResult().getTotalWeight());
    }

    @Test
    void testUbahPutusanMemperbaruiGraphDanMST() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        Putusan perubahan = buatPutusan(
                "P002", "Heroin", "Pasal 999", 50
        );

        assertTrue(manager.ubahPutusan("P002", perubahan));

        assertEquals(3, manager.size());
        assertEquals(3, manager.getGraph().getVertexCount());

        // P002 tidak lagi terhubung dengan putusan lain.
        assertEquals(2, manager.getMstResult().getComponentCount());
        assertEquals(1, manager.getMstResult().getSelectedEdges().size());
        assertEquals(30, manager.getMstResult().getTotalWeight());

        assertEquals(
                "Heroin",
                manager.getData().get(1).getJenisNarkotika()
        );
    }

    @Test
    void testUbahPutusanMenolakCaseIdDuplikat() {
        PutusanDataManager manager =
                new PutusanDataManager(buatData());

        Putusan perubahan = buatPutusan(
                "P002", "Heroin", "Pasal 999", 50
        );

        // Mengubah P002 menjadi P001 harus ditolak.
        Putusan duplikat = buatPutusan(
                "P001", "Heroin", "Pasal 999", 50
        );

        assertFalse(manager.ubahPutusan("P002", duplikat));

        assertEquals(3, manager.size());
        assertEquals("P002", manager.getData().get(1).getCaseId());
    }


}
