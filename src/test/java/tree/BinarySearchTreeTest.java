
package tree;

import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    private BinarySearchTree<Integer> createTree() {
        return new BinarySearchTree<>(
                (a, b) -> Integer.compare(a, b)
        );
    }

    @Test
    void testInsertAndSearch() {
        BinarySearchTree<Integer> tree = createTree();

        assertTrue(tree.insert(50));
        assertTrue(tree.insert(30));
        assertTrue(tree.insert(70));
        assertTrue(tree.insert(20));
        assertTrue(tree.insert(40));

        assertEquals(5, tree.size());
        assertEquals(30, tree.search(30));
        assertNull(tree.search(100));
    }

    @Test
    void testDuplicateInsert() {
        BinarySearchTree<Integer> tree = createTree();

        assertTrue(tree.insert(50));
        assertFalse(tree.insert(50));

        assertEquals(1, tree.size());
    }

    @Test
    void testInorderSorted() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);

        assertEquals(20, tree.inorder().get(0));
        assertEquals(30, tree.inorder().get(1));
        assertEquals(40, tree.inorder().get(2));
        assertEquals(50, tree.inorder().get(3));
        assertEquals(70, tree.inorder().get(4));
    }

    @Test
    void testDeleteLeafNode() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);

        assertTrue(tree.delete(30));
        assertNull(tree.search(30));
        assertEquals(2, tree.size());
    }

    @Test
    void testDeleteNodeWithOneChild() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(20);

        assertTrue(tree.delete(30));
        assertNull(tree.search(30));
        assertEquals(2, tree.size());
    }

    @Test
    void testDeleteNodeWithTwoChildren() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);

        assertTrue(tree.delete(30));
        assertNull(tree.search(30));
        assertEquals(4, tree.size());

        assertEquals(20, tree.inorder().get(0));
        assertEquals(40, tree.inorder().get(1));
        assertEquals(50, tree.inorder().get(2));
        assertEquals(70, tree.inorder().get(3));
    }

    @Test
    void testDeleteRoot() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);

        assertTrue(tree.delete(50));
        assertNull(tree.search(50));
        assertEquals(2, tree.size());

        assertEquals(30, tree.inorder().get(0));
        assertEquals(70, tree.inorder().get(1));
    }

    @Test
    void testDeleteNonExistingNode() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);

        assertFalse(tree.delete(100));
        assertEquals(1, tree.size());
    }

    @Test
    void testComparisonCounter() {
        BinarySearchTree<Integer> tree = createTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);

        tree.resetComparisons();
        tree.search(30);

        assertTrue(tree.getComparisons() > 0);
    }
}
