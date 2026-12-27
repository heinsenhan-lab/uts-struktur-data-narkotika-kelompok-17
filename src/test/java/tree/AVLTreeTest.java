
package tree;

import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class AVLTreeTest {

    private AVLTree<Integer> createTree() {
        return new AVLTree<Integer>(Comparator.<Integer>naturalOrder());
    }

    private void assertPreorder(AVLTree<Integer> tree, Integer... expected) {
        assertEquals(expected.length, tree.preorder().size());

        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], tree.preorder().get(i));
        }
    }

    @Test
    void testRotationLL() {
        AVLTree<Integer> tree = createTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(10);

        assertPreorder(tree, 20, 10, 30);
        assertEquals(2, tree.height());
    }

    @Test
    void testRotationRR() {
        AVLTree<Integer> tree = createTree();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);

        assertPreorder(tree, 20, 10, 30);
        assertEquals(2, tree.height());
    }

    @Test
    void testRotationLR() {
        AVLTree<Integer> tree = createTree();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertPreorder(tree, 20, 10, 30);
        assertEquals(2, tree.height());
    }

    @Test
    void testRotationRL() {
        AVLTree<Integer> tree = createTree();

        tree.insert(10);
        tree.insert(30);
        tree.insert(20);

        assertPreorder(tree, 20, 10, 30);
        assertEquals(2, tree.height());
    }

    @Test
    void testInsertAndSearch() {
        AVLTree<Integer> tree = createTree();

        assertTrue(tree.insert(20));
        assertTrue(tree.insert(10));
        assertTrue(tree.insert(30));

        assertEquals(3, tree.size());
        assertEquals(20, tree.search(20));
        assertEquals(10, tree.search(10));
        assertNull(tree.search(99));
    }

    @Test
    void testDuplicateInsert() {
        AVLTree<Integer> tree = createTree();

        assertTrue(tree.insert(20));
        assertFalse(tree.insert(20));

        assertEquals(1, tree.size());
    }

    @Test
    void testDelete() {
        AVLTree<Integer> tree = createTree();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);
        tree.insert(25);
        tree.insert(40);

        assertTrue(tree.delete(20));
        assertEquals(4, tree.size());
        assertNull(tree.search(20));
        assertEquals(25, tree.search(25));
    }

    @Test
    void testDeleteNonExistingData() {
        AVLTree<Integer> tree = createTree();

        tree.insert(20);
        tree.insert(10);

        assertFalse(tree.delete(99));
        assertEquals(2, tree.size());
    }

    @Test
    void testInorder() {
        AVLTree<Integer> tree = createTree();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertEquals(10, tree.inorder().get(0));
        assertEquals(20, tree.inorder().get(1));
        assertEquals(30, tree.inorder().get(2));
    }

    @Test
    void testClear() {
        AVLTree<Integer> tree = createTree();

        tree.insert(10);
        tree.insert(20);

        tree.clear();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
    }
    @Test
    void testKeseimbanganSetelahPenghapusan() {
        AVLTree<Integer> tree = createTree();

        int[] values = {
                50, 30, 70, 20, 40, 60, 80,
                10, 25, 35, 45, 55, 65, 75, 90
        };

        for (int value : values) {
            tree.insert(value);
        }

        // Periksa keseimbangan sebelum penghapusan.
        assertBalanced(tree);

        int[] deletedValues = {
                10, 25, 30, 70, 50, 90
        };

        for (int value : deletedValues) {
            assertTrue(tree.delete(value));

            // Periksa keseimbangan setelah setiap penghapusan.
            assertBalanced(tree);
        }

        assertEquals(9, tree.size());
    }

    @Test
    void testRotasiSetelahPenghapusan() {
        AVLTree<Integer> tree = createTree();

        tree.insert(4);
        tree.insert(2);
        tree.insert(6);
        tree.insert(1);
        tree.insert(3);
        tree.insert(5);
        tree.insert(7);
        tree.insert(8);

        assertTrue(tree.delete(1));
        assertTrue(tree.delete(3));

        assertBalanced(tree);

        assertEquals(6, tree.size());
    }
    private void assertBalanced(AVLTree<Integer> tree) {
        for (int i = 0; i < tree.inorder().size(); i++) {
            Integer value = tree.inorder().get(i);

            int balanceFactor = tree.getBalanceFactor(value);

            assertTrue(
                    balanceFactor >= -1 && balanceFactor <= 1,
                    "Node " + value +
                            " tidak seimbang. Balance factor: " +
                            balanceFactor
            );
        }
    }
}
