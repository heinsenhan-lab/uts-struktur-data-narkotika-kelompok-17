package mst;

import model.Putusan;
import datastructure.DynamicArray;
import graph.Graph;

public class KruskalMST {

    public <T> KruskalResult<T> findMST(Graph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph tidak boleh null");
        }

        DynamicArray<T> vertices = graph.getVertices();
        DynamicArray<WeightedEdge<T>> edges = new DynamicArray<>();

        // Mengambil setiap edge satu kali.
        for (int i = 0; i < vertices.size(); i++) {
            T source = vertices.get(i);
            String sourceKey = graph.getKey(source);

            DynamicArray<T> neighbors = graph.getNeighbors(sourceKey);

            for (int j = 0; j < neighbors.size(); j++) {
                T destination = neighbors.get(j);

                int destinationIndex = findVertexIndex(
                        graph, vertices, destination
                );

                if (destinationIndex > i) {
                    int weight = calculateWeight(source, destination);
                    edges.add(new WeightedEdge<>(source, destination, weight));
                }
            }
        }

        // Mengurutkan edge berdasarkan bobot terkecil.
        sortEdges(edges);

        DynamicArray<WeightedEdge<T>> selected = new DynamicArray<>();
        DynamicArray<WeightedEdge<T>> rejected = new DynamicArray<>();

        DisjointSet disjointSet = new DisjointSet(vertices.size());
        int totalWeight = 0;

        // Memilih edge yang tidak membentuk siklus.
        for (int i = 0; i < edges.size(); i++) {
            WeightedEdge<T> edge = edges.get(i);

            int sourceIndex = findVertexIndex(
                    graph, vertices, edge.getSource()
            );

            int destinationIndex = findVertexIndex(
                    graph, vertices, edge.getDestination()
            );

            if (disjointSet.union(sourceIndex, destinationIndex)) {
                selected.add(edge);
                totalWeight += edge.getWeight();
            } else {
                rejected.add(edge);
            }
        }

        // Menghitung jumlah komponen yang tersisa.
        int componentCount = 0;

        for (int i = 0; i < vertices.size(); i++) {
            if (disjointSet.find(i) == i) {
                componentCount++;
            }
        }

        return new KruskalResult<>(
                selected, rejected, totalWeight, componentCount
        );
    }

    private <T> int findVertexIndex(
            Graph<T> graph,
            DynamicArray<T> vertices,
            T target) {

        String targetKey = graph.getKey(target);

        for (int i = 0; i < vertices.size(); i++) {
            if (graph.getKey(vertices.get(i)).equals(targetKey)) {
                return i;
            }
        }

        throw new IllegalArgumentException("Vertex tidak ditemukan");
    }

    private <T> int calculateWeight(T source, T destination) {
        if (!(source instanceof Putusan) ||
                !(destination instanceof Putusan)) {
            throw new IllegalArgumentException(
                    "Kruskal hanya mendukung data Putusan"
            );
        }

        Putusan putusanA = (Putusan) source;
        Putusan putusanB = (Putusan) destination;

        return Math.abs(
                putusanA.getVonisBulan() - putusanB.getVonisBulan()
        );
    }

    private <T> void sortEdges(DynamicArray<WeightedEdge<T>> edges) {
        for (int i = 1; i < edges.size(); i++) {
            WeightedEdge<T> current = edges.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    edges.get(j).getWeight() > current.getWeight()) {
                edges.set(j + 1, edges.get(j));
                j--;
            }

            edges.set(j + 1, current);
        }
    }
}