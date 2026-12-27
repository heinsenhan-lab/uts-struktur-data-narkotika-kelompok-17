
package mst;

public class DisjointSet {

    private int[] parent;
    private int[] rank;

    public DisjointSet(int size) {
        if (size < 0) {
            throw new IllegalArgumentException(
                    "Ukuran tidak boleh negatif"
            );
        }

        parent = new int[size];
        rank = new int[size];

        for (int i = 0; i < size; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int element) {
        if (element < 0 || element >= parent.length) {
            throw new IndexOutOfBoundsException(
                    "Indeks tidak valid"
            );
        }

        if (parent[element] != element) {
            parent[element] = find(parent[element]);
        }

        return parent[element];
    }

    public boolean union(int first, int second) {
        int rootFirst = find(first);
        int rootSecond = find(second);

        if (rootFirst == rootSecond) {
            return false;
        }

        if (rank[rootFirst] < rank[rootSecond]) {
            parent[rootFirst] = rootSecond;
        } else if (rank[rootFirst] > rank[rootSecond]) {
            parent[rootSecond] = rootFirst;
        } else {
            parent[rootSecond] = rootFirst;
            rank[rootFirst]++;
        }

        return true;
    }

    public boolean connected(int first, int second) {
        return find(first) == find(second);
    }

    public int size() {
        return parent.length;
    }
}
