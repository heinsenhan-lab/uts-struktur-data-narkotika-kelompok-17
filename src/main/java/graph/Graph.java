
package graph;

import datastructure.DynamicArray;

import java.util.function.Function;

public class Graph<T> {

    private final DynamicArray<Vertex<T>> vertices;
    private final Function<T, String> keyExtractor;
    private int edgeCount;

    private static class Vertex<T> {
        T data;
        DynamicArray<Vertex<T>> neighbors;

        Vertex(T data) {
            this.data = data;
            this.neighbors = new DynamicArray<>();
        }
    }

    public Graph(Function<T, String> keyExtractor) {
        if (keyExtractor == null) {
            throw new IllegalArgumentException(
                    "Key extractor tidak boleh null"
            );
        }

        this.vertices = new DynamicArray<>();
        this.keyExtractor = keyExtractor;
        this.edgeCount = 0;
    }

    // Menambahkan vertex
    public boolean addVertex(T data) {
        if (data == null) {
            return false;
        }

        String key = keyExtractor.apply(data);

        if (key == null || key.isBlank() || findVertex(key) != null) {
            return false;
        }

        vertices.add(new Vertex<>(data));
        return true;
    }

    // Menambahkan edge dua arah
    public boolean addEdge(String key1, String key2) {
        if (key1 == null || key2 == null || key1.equals(key2)) {
            return false;
        }

        Vertex<T> vertex1 = findVertex(key1);
        Vertex<T> vertex2 = findVertex(key2);

        if (vertex1 == null || vertex2 == null) {
            return false;
        }

        if (hasNeighbor(vertex1, vertex2)) {
            return false;
        }

        vertex1.neighbors.add(vertex2);
        vertex2.neighbors.add(vertex1);
        edgeCount++;

        return true;
    }

    // Menghapus edge dua arah
    public boolean removeEdge(String key1, String key2) {
        Vertex<T> vertex1 = findVertex(key1);
        Vertex<T> vertex2 = findVertex(key2);

        if (vertex1 == null || vertex2 == null) {
            return false;
        }

        int index1 = findNeighborIndex(vertex1, vertex2);
        int index2 = findNeighborIndex(vertex2, vertex1);

        if (index1 == -1 || index2 == -1) {
            return false;
        }

        vertex1.neighbors.remove(index1);
        vertex2.neighbors.remove(index2);
        edgeCount--;

        return true;
    }

    // Menghapus vertex beserta seluruh edge terkait
    public boolean removeVertex(String key) {
        int vertexIndex = findVertexIndex(key);

        if (vertexIndex == -1) {
            return false;
        }

        Vertex<T> target = vertices.get(vertexIndex);

        while (!target.neighbors.isEmpty()) {
            Vertex<T> neighbor = target.neighbors.get(0);

            int neighborIndex = findNeighborIndex(neighbor, target);

            if (neighborIndex != -1) {
                neighbor.neighbors.remove(neighborIndex);
            }

            target.neighbors.remove(0);
            edgeCount--;
        }

        vertices.remove(vertexIndex);

        return true;
    }

    // Mencari vertex berdasarkan key
    public T search(String key) {
        Vertex<T> vertex = findVertex(key);

        return vertex == null ? null : vertex.data;
    }

    // Mengambil daftar tetangga vertex
    public DynamicArray<T> getNeighbors(String key) {
        DynamicArray<T> result = new DynamicArray<>();

        Vertex<T> vertex = findVertex(key);

        if (vertex == null) {
            return result;
        }

        for (int i = 0; i < vertex.neighbors.size(); i++) {
            result.add(vertex.neighbors.get(i).data);
        }

        return result;
    }

    // Mengambil seluruh vertex
    public DynamicArray<T> getVertices() {
        DynamicArray<T> result = new DynamicArray<>();

        for (int i = 0; i < vertices.size(); i++) {
            result.add(vertices.get(i).data);
        }

        return result;
    }

    private Vertex<T> findVertex(String key) {
        if (key == null) {
            return null;
        }

        for (int i = 0; i < vertices.size(); i++) {
            Vertex<T> vertex = vertices.get(i);

            if (key.equals(keyExtractor.apply(vertex.data))) {
                return vertex;
            }
        }

        return null;
    }

    private int findVertexIndex(String key) {
        if (key == null) {
            return -1;
        }

        for (int i = 0; i < vertices.size(); i++) {
            if (key.equals(keyExtractor.apply(vertices.get(i).data))) {
                return i;
            }
        }

        return -1;
    }

    private boolean hasNeighbor(
            Vertex<T> vertex,
            Vertex<T> target
    ) {
        return findNeighborIndex(vertex, target) != -1;
    }

    private int findNeighborIndex(
            Vertex<T> vertex,
            Vertex<T> target
    ) {
        for (int i = 0; i < vertex.neighbors.size(); i++) {
            if (vertex.neighbors.get(i) == target) {
                return i;
            }
        }

        return -1;
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        return edgeCount;
    }

    public boolean isEmpty() {
        return vertices.isEmpty();
    }

    public String getKey(T data) {
        if (data == null) {
            return null;
        }

        return keyExtractor.apply(data);
    }
}
