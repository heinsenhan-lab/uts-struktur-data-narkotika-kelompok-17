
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
            this.data.add(salinPutusan(initialData.get(i)));
        }

        this.graphService = new PutusanGraphService();
        this.kruskalMST = new KruskalMST();

        rebuildStructures();
    }

    // Membuat salinan objek Putusan.
    private Putusan salinPutusan(Putusan p) {
        if (p == null) {
            throw new IllegalArgumentException("Putusan tidak boleh null");
        }

        return new Putusan(
                p.getCaseId(),
                p.getNomorPerkara(),
                p.getPengadilan(),
                p.getTanggalPutusan(),
                p.getTerdakwaKode(),
                p.getJenisNarkotika(),
                p.getBeratBarangBuktiGram(),
                p.getPasalDakwaan(),
                p.getPasalTerbukti(),
                p.getTuntutanBulan(),
                p.getVonisBulan(),
                p.getDendaRupiah(),
                p.getBarangBukti(),
                p.getKeadaanMemberatkan(),
                p.getKeadaanMeringankan(),
                p.getSourcePages()
        );
    }

    // Menyalin seluruh data.
    private DynamicArray<Putusan> salinSemuaData() {
        DynamicArray<Putusan> copy = new DynamicArray<>();

        for (int i = 0; i < data.size(); i++) {
            copy.add(salinPutusan(data.get(i)));
        }

        return copy;
    }

    // Membangun seluruh struktur data internal.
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

    // Mengembalikan salinan data.
    public DynamicArray<Putusan> getData() {
        return salinSemuaData();
    }

    // Mengembalikan Binary Tree baru dengan objek salinan.
    public BinaryTree<Putusan> getBinaryTree() {
        BinaryTree<Putusan> copy = new BinaryTree<>();

        for (int i = 0; i < data.size(); i++) {
            copy.insert(salinPutusan(data.get(i)));
        }

        return copy;
    }

    // Mengembalikan BST baru dengan objek salinan.
    public PutusanBST getBst() {
        PutusanBST copy = new PutusanBST();

        for (int i = 0; i < data.size(); i++) {
            copy.insert(salinPutusan(data.get(i)));
        }

        return copy;
    }

    // Mengembalikan AVL Tree baru dengan objek salinan.
    public AVLTree<Putusan> getAvlTree() {
        AVLTree<Putusan> copy = new AVLTree<>(
                (a, b) -> a.getCaseId()
                        .compareToIgnoreCase(b.getCaseId())
        );

        for (int i = 0; i < data.size(); i++) {
            copy.insert(salinPutusan(data.get(i)));
        }

        return copy;
    }

    // Mengembalikan Graph baru dengan objek salinan.
    public Graph<Putusan> getGraph() {
        return graphService.buildGraph(salinSemuaData());
    }

    // Mengembalikan hasil MST dari Graph salinan.
    public KruskalResult<Putusan> getMstResult() {
        Graph<Putusan> graphCopy =
                graphService.buildGraph(salinSemuaData());

        return kruskalMST.findMST(graphCopy);
    }

    // BFS menghasilkan objek Putusan salinan.
    public DynamicArray<Putusan> bfs(String startKey) {
        DynamicArray<Putusan> hasil =
                traversal.bfs(graph, startKey);

        DynamicArray<Putusan> copy = new DynamicArray<>();

        for (int i = 0; i < hasil.size(); i++) {
            copy.add(salinPutusan(hasil.get(i)));
        }

        return copy;
    }

    // DFS menghasilkan objek Putusan salinan.
    public DynamicArray<Putusan> dfs(String startKey) {
        DynamicArray<Putusan> hasil =
                traversal.dfs(graph, startKey);

        DynamicArray<Putusan> copy = new DynamicArray<>();

        for (int i = 0; i < hasil.size(); i++) {
            copy.add(salinPutusan(hasil.get(i)));
        }

        return copy;
    }

    public int size() {
        return data.size();
    }
}
