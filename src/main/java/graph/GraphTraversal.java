
package graph;

import datastructure.AuditStack;
import datastructure.DynamicArray;
import datastructure.Queue;

public class GraphTraversal<T> {

    // Breadth First Search
    public DynamicArray<T> bfs(Graph<T> graph, String startKey) {
        DynamicArray<T> result = new DynamicArray<>();
        DynamicArray<String> visited = new DynamicArray<>();
        Queue<T> queue = new Queue<>();

        T start = graph.search(startKey);

        if (start == null) {
            return result;
        }

        queue.enqueue(start);
        visited.add(startKey);

        while (!queue.isEmpty()) {
            T current = queue.dequeue();
            result.add(current);

            String currentKey = getKey(graph, current);

            DynamicArray<T> neighbors =
                    graph.getNeighbors(currentKey);

            for (int i = 0; i < neighbors.size(); i++) {
                T neighbor = neighbors.get(i);
                String neighborKey = getKey(graph, neighbor);

                if (!contains(visited, neighborKey)) {
                    visited.add(neighborKey);
                    queue.enqueue(neighbor);
                }
            }
        }

        return result;
    }

    // Depth First Search
    public DynamicArray<T> dfs(Graph<T> graph, String startKey) {
        DynamicArray<T> result = new DynamicArray<>();
        DynamicArray<String> visited = new DynamicArray<>();
        AuditStack<T> stack = new AuditStack<>();

        T start = graph.search(startKey);

        if (start == null) {
            return result;
        }

        stack.push(start);

        while (!stack.isEmpty()) {
            T current = stack.pop();
            String currentKey = getKey(graph, current);

            if (contains(visited, currentKey)) {
                continue;
            }

            visited.add(currentKey);
            result.add(current);

            DynamicArray<T> neighbors =
                    graph.getNeighbors(currentKey);

            // Dibalik agar urutan kunjungan konsisten
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                T neighbor = neighbors.get(i);
                String neighborKey = getKey(graph, neighbor);

                if (!contains(visited, neighborKey)) {
                    stack.push(neighbor);
                }
            }
        }

        return result;
    }

    private boolean contains(
            DynamicArray<String> data,
            String key
    ) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).equals(key)) {
                return true;
            }
        }

        return false;
    }

    private String getKey(Graph<T> graph, T data) {
        // Mengambil key melalui pencarian seluruh vertex
        for (int i = 0; i < graph.getVertexCount(); i++) {
            T vertex = graph.getVertices().get(i);

            if (vertex == data) {
                // Identitas objek digunakan untuk menemukan key.
                // Implementasi key akan disediakan oleh Graph.
                return graph.getKey(data);
            }
        }

        return null;
    }
}
