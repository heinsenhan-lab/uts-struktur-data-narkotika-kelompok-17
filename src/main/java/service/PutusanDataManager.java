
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

        // Salin setiap objek agar data internal tidak menggunakan
        // referensi objek yang sama dengan data dari luar.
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

    // Membangun ulang seluruh struktur data.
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

    // Mengembalikan salinan data, bukan referensi data internal.
    public DynamicArray<Putusan> getData() {
        DynamicArray<Putusan> copy = new DynamicArray<>();

        for (int i = 0; i < data.size(); i++) {
            copy.add(salinPutusan(data.get(i)));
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
