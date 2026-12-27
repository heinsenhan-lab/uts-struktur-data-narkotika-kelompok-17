
package tree;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    @Test
    void testInsertAndSize() {
        BinaryTree<Integer> tree = new BinaryTree<>();

        assertTrue(tree.insert(10));
        assertTrue(tree.insert(20));
        assertTrue(tree.insert(30));

        assertEquals(3, tree.size());
        assertFalse(tree.isEmpty());
    }

    @Test
    void testTraversal() {
        BinaryTree<Integer> tree = new BinaryTree<>();

        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);

        assertEquals(1, tree.preorder().get(0));
        assertEquals(1, tree.levelOrder().get(0));

        assertEquals(5, tree.size());
    }

    @Test
    void testHeight() {
        BinaryTree<Integer> tree = new BinaryTree<>();

        assertEquals(0, tree.height());

        tree.insert(10);
        assertEquals(1, tree.height());

        tree.insert(20);
        tree.insert(30);

        assertEquals(2, tree.height());
    }

    @Test
    void testClear() {
        BinaryTree<Integer> tree = new BinaryTree<>();

        tree.insert(10);
        tree.insert(20);

        tree.clear();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
    }

    @Test
    void testInsertNull() {
        BinaryTree<Integer> tree = new BinaryTree<>();

        assertThrows(
                IllegalArgumentException.class,
                () -> tree.insert(null)
        );
    }
}
