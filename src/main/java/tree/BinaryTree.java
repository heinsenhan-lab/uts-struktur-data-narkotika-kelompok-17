
package tree;

import datastructure.DynamicArray;

public class BinaryTree<T> {

    protected Node<T> root;
    private int size;

    protected static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    public BinaryTree() {
        root = null;
        size = 0;
    }

    // Menambahkan data berdasarkan urutan level (level-order).
    public boolean insert(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null");
        }

        Node<T> newNode = new Node<>(data);

        if (root == null) {
            root = newNode;
            size++;
            return true;
        }

        DynamicArray<Node<T>> queue = new DynamicArray<>();
        queue.add(root);

        int index = 0;

        while (index < queue.size()) {
            Node<T> current = queue.get(index);
            index++;

            if (current.left == null) {
                current.left = newNode;
                size++;
                return true;
            } else {
                queue.add(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                size++;
                return true;
            } else {
                queue.add(current.right);
            }
        }
        return false;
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

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node<T> node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }
}
