
package service;

import datastructure.DynamicArray;
import graph.Graph;
import graph.GraphTraversal;
import model.Putusan;
import mst.KruskalMST;
import mst.KruskalResult;
import tree.AVLTree;
import tree.BinaryTree;
import tree.PutusanBST;

public class PutusanDataManager {

    private DynamicArray<Putusan> data;
    private BinaryTree<Putusan> binaryTree;
    private PutusanBST bst;
    private AVLTree<Putusan> avlTree;
    private Graph<Putusan> graph;
    private GraphTraversal<Putusan> traversal;
    private KruskalResult<Putusan> mstResult;

    private final PutusanGraphService graphService;
    private final KruskalMST kruskalMST;

    public PutusanDataManager(DynamicArray<Putusan> initialData) {
        if (initialData == null) {
            throw new IllegalArgumentException("Data tidak boleh null");
        }

        this.data = new DynamicArray<>();

        for (int i = 0; i < initialData.size(); i++) {
            this.data.add(initialData.get(i));
        }

        this.graphService = new PutusanGraphService();
        this.kruskalMST = new KruskalMST();

        rebuildStructures();
    }

    private void rebuildStructures() {
        binaryTree = new BinaryTree<>();
        bst = new PutusanBST();

        avlTree = new AVLTree<>(
                (a, b) -> a.getCaseId()
                        .compareToIgnoreCase(b.getCaseId())
        );

        for (int i = 0; i < data.size(); i++) {
            Putusan putusan = data.get(i);

            binaryTree.insert(putusan);
            bst.insert(putusan);
            avlTree.insert(putusan);
        }

        graph = graphService.buildGraph(data);
        traversal = new GraphTraversal<>();

        mstResult = kruskalMST.findMST(graph);
    }

    public DynamicArray<Putusan> getData() {
        DynamicArray<Putusan> copy = new DynamicArray<>();

        for (int i = 0; i < data.size(); i++) {
            copy.add(data.get(i));
        }

        return copy;
    }

    public BinaryTree<Putusan> getBinaryTree() {
        return binaryTree;
    }

    public PutusanBST getBst() {
        return bst;
    }

    public AVLTree<Putusan> getAvlTree() {
        return avlTree;
    }

    public Graph<Putusan> getGraph() {
        return graph;
    }

    public KruskalResult<Putusan> getMstResult() {
        return mstResult;
    }

    public DynamicArray<Putusan> bfs(String startKey) {
        return traversal.bfs(graph, startKey);
    }

    public DynamicArray<Putusan> dfs(String startKey) {
        return traversal.dfs(graph, startKey);
    }

    public int size() {
        return data.size();
    }
}
