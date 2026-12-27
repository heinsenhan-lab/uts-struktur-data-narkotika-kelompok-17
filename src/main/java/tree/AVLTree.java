
package tree;

import datastructure.DynamicArray;
import java.util.Comparator;

public class AVLTree<T> {

    private Node<T> root;
    private final Comparator<T> comparator;
    private int comparisons;
    private int size;
    private int leftRotations;
    private int rightRotations;

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;
        int height;

        Node(T data) {
            this.data = data;
            this.height = 1;
        }
    }

    public AVLTree(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException(
                    "Comparator tidak boleh null"
            );
        }

        this.comparator = comparator;
    }

    public boolean insert(T data) {
        if (data == null) {
            return false;
        }

        boolean[] inserted = {false};
        root = insertRecursive(root, data, inserted);

        if (inserted[0]) {
            size++;
        }

        return inserted[0];
    }

    private Node<T> insertRecursive(
            Node<T> node,
            T data,
            boolean[] inserted
    ) {
        if (node == null) {
            inserted[0] = true;
            return new Node<>(data);
        }

        comparisons++;
        int result = comparator.compare(data, node.data);

        if (result < 0) {
            node.left = insertRecursive(node.left, data, inserted);
        } else if (result > 0) {
            node.right = insertRecursive(node.right, data, inserted);
        } else {
            return node;
        }

        return rebalance(node);
    }

    public T search(T key) {
        Node<T> current = root;

        while (current != null) {
            comparisons++;
            int result = comparator.compare(key, current.data);

            if (result == 0) {
                return current.data;
            } else if (result < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public boolean delete(T key) {
        boolean[] deleted = {false};
        root = deleteRecursive(root, key, deleted);

        if (deleted[0]) {
            size--;
        }

        return deleted[0];
    }

    private Node<T> deleteRecursive(
            Node<T> node,
            T key,
            boolean[] deleted
    ) {
        if (node == null) {
            return null;
        }

        comparisons++;
        int result = comparator.compare(key, node.data);

        if (result < 0) {
            node.left = deleteRecursive(node.left, key, deleted);
        } else if (result > 0) {
            node.right = deleteRecursive(node.right, key, deleted);
        } else {
            deleted[0] = true;

            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            Node<T> successor = minimum(node.right);
            node.data = successor.data;
            node.right = deleteMinimum(node.right);
        }

        return rebalance(node);
    }

    private Node<T> minimum(Node<T> node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    private Node<T> deleteMinimum(Node<T> node) {
        if (node.left == null) {
            return node.right;
        }

        node.left = deleteMinimum(node.left);
        return rebalance(node);
    }

    private int heightOf(Node<T> node) {
        return node == null ? 0 : node.height;
    }

    private int balanceFactor(Node<T> node) {
        return node == null ? 0 :
                heightOf(node.left) - heightOf(node.right);
    }

    private void updateHeight(Node<T> node) {
        node.height = 1 + Math.max(
                heightOf(node.left),
                heightOf(node.right)
        );
    }

    private Node<T> rebalance(Node<T> node) {
        updateHeight(node);

        int balance = balanceFactor(node);

        // Left Heavy
        if (balance > 1) {
            if (balanceFactor(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }

            return rotateRight(node);
        }

        // Right Heavy
        if (balance < -1) {
            if (balanceFactor(node.right) > 0) {
                node.right = rotateRight(node.right);
            }

            return rotateLeft(node);
        }

        return node;
    }

    private Node<T> rotateRight(Node<T> y) {
        rightRotations++;

        Node<T> x = y.left;
        Node<T> temp = x.right;

        x.right = y;
        y.left = temp;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private Node<T> rotateLeft(Node<T> x) {
        leftRotations++;

        Node<T> y = x.right;
        Node<T> temp = y.left;

        y.left = x;
        x.right = temp;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int height() {
        return heightOf(root);
    }

    public int getBalanceFactor(T key) {
        Node<T> current = root;

        while (current != null) {
            int result = comparator.compare(key, current.data);

            if (result == 0) {
                return balanceFactor(current);
            } else if (result < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return 0;
    }

    public int getComparisons() {
        return comparisons;
    }

    public void resetComparisons() {
        comparisons = 0;
    }

    public int getLeftRotations() {
        return leftRotations;
    }

    public int getRightRotations() {
        return rightRotations;
    }

    public int getTotalRotations() {
        return leftRotations + rightRotations;
    }

    public void resetRotations() {
        leftRotations = 0;
        rightRotations = 0;
    }

    public void clear() {
        root = null;
        size = 0;
        comparisons = 0;
        leftRotations = 0;
        rightRotations = 0;
    }

    public DynamicArray<T> inorder() {
        DynamicArray<T> result = new DynamicArray<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(
            Node<T> node,
            DynamicArray<T> result
    ) {
        if (node == null) {
            return;
        }

        inorderRecursive(node.left, result);
        result.add(node.data);
        inorderRecursive(node.right, result);
    }

    public DynamicArray<T> preorder() {
        DynamicArray<T> result = new DynamicArray<>();
        preorderRecursive(root, result);
        return result;
    }

    private void preorderRecursive(
            Node<T> node,
            DynamicArray<T> result
    ) {
        if (node == null) {
            return;
        }

        result.add(node.data);
        preorderRecursive(node.left, result);
        preorderRecursive(node.right, result);
    }

    public DynamicArray<T> postorder() {
        DynamicArray<T> result = new DynamicArray<>();
        postorderRecursive(root, result);
        return result;
    }

    private void postorderRecursive(
            Node<T> node,
            DynamicArray<T> result
    ) {
        if (node == null) {
            return;
        }

        postorderRecursive(node.left, result);
        postorderRecursive(node.right, result);
        result.add(node.data);
    }

    public DynamicArray<T> levelOrder() {
        DynamicArray<T> result = new DynamicArray<>();

        if (root == null) {
            return result;
        }

        DynamicArray<Node<T>> queue = new DynamicArray<>();
        int front = 0;

        queue.add(root);

        while (front < queue.size()) {
            Node<T> current = queue.get(front++);
            result.add(current.data);

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return result;
    }
}
