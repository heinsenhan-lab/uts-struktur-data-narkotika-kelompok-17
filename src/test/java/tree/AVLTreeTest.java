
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
}
