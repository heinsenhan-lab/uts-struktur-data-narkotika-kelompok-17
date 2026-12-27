
package tree;

import datastructure.DynamicArray;

import java.util.Comparator;

public class BinarySearchTree<T> extends BinaryTree<T> {

    private final Comparator<T> comparator;
    private int comparisons;

    public BinarySearchTree(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator tidak boleh null");
        }

        this.comparator = comparator;
        this.comparisons = 0;
    }

    @Override
    public boolean insert(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null");
        }

        if (root == null) {
            root = new Node<>(data);
            return true;
        }

        Node<T> current = root;

        while (true) {
            comparisons++;
            int result = comparator.compare(data, current.data);

            if (result == 0) {
                return false;
            }

            if (result < 0) {
                if (current.left == null) {
                    current.left = new Node<>(data);
                    return true;
                }

                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node<>(data);
                    return true;
                }

                current = current.right;
            }
        }
    }

    public T search(T key) {
        if (key == null) {
            return null;
        }

        Node<T> current = root;

        while (current != null) {
            comparisons++;
            int result = comparator.compare(key, current.data);

            if (result == 0) {
                return current.data;
            }

            if (result < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public boolean delete(T key) {
        if (key == null) {
            return false;
        }

        if (search(key) == null) {
            return false;
        }

        root = deleteRecursive(root, key);
        return true;
    }

    private Node<T> deleteRecursive(Node<T> node, T key) {
        if (node == null) {
            return null;
        }

        int result = comparator.compare(key, node.data);

        if (result < 0) {
            node.left = deleteRecursive(node.left, key);
        } else if (result > 0) {
            node.right = deleteRecursive(node.right, key);
        } else {
            // Kasus 1: tidak memiliki anak.
            if (node.left == null && node.right == null) {
                return null;
            }

            // Kasus 2: hanya memiliki anak kanan.
            if (node.left == null) {
                return node.right;
            }

            // Kasus 2: hanya memiliki anak kiri.
            if (node.right == null) {
                return node.left;
            }

            // Kasus 3: memiliki dua anak.
            Node<T> successor = findMinimum(node.right);
            node.data = successor.data;
            node.right = deleteRecursive(node.right, successor.data);
        }

        return node;
    }

    private Node<T> findMinimum(Node<T> node) {
        Node<T> current = node;

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    public int size() {
        return countNodes(root);
    }

    private int countNodes(Node<T> node) {
        if (node == null) {
            return 0;
        }

        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public int getComparisons() {
        return comparisons;
    }

    public void resetComparisons() {
        comparisons = 0;
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node<T> node) {
        if (node == null) {
            return 0;
        }

        return 1 + Math.max(
                heightRecursive(node.left),
                heightRecursive(node.right)
        );
    }

    public DynamicArray<T> inorder() {
        DynamicArray<T> result = new DynamicArray<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(Node<T> node, DynamicArray<T> result) {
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

    private void preorderRecursive(Node<T> node, DynamicArray<T> result) {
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

    private void postorderRecursive(Node<T> node, DynamicArray<T> result) {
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
        queue.add(root);

        int index = 0;

        while (index < queue.size()) {
            Node<T> current = queue.get(index);
            index++;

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
