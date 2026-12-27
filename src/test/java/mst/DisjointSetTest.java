package mst;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DisjointSetTest {

    @Test
    void testUnionDanConnected() {
        DisjointSet ds = new DisjointSet(5);

        assertFalse(ds.connected(0, 1));

        assertTrue(ds.union(0, 1));
        assertTrue(ds.connected(0, 1));

        assertTrue(ds.union(1, 2));
        assertTrue(ds.connected(0, 2));
    }

    @Test
    void testUnionTidakMenggabungkanDuaKomponenYangSama() {
        DisjointSet ds = new DisjointSet(3);

        assertTrue(ds.union(0, 1));
        assertFalse(ds.union(1, 0));
    }

    @Test
    void testKomponenTerpisah() {
        DisjointSet ds = new DisjointSet(4);

        ds.union(0, 1);
        ds.union(2, 3);

        assertTrue(ds.connected(0, 1));
        assertTrue(ds.connected(2, 3));
        assertFalse(ds.connected(0, 2));
    }

    @Test
    void testIndeksTidakValid() {
        DisjointSet ds = new DisjointSet(3);

        assertThrows(IndexOutOfBoundsException.class,
                () -> ds.find(5));
    }
}