
package tree;

import model.Putusan;

public class PutusanBST {

    private final BinarySearchTree<Putusan> bst;

    public PutusanBST() {
        bst = new BinarySearchTree<>(
                (a, b) -> a.getCaseId().compareToIgnoreCase(b.getCaseId())
        );
    }

    public boolean insert(Putusan putusan) {
        if (putusan == null || putusan.getCaseId() == null) {
            throw new IllegalArgumentException(
                    "Putusan dan caseId tidak boleh null"
            );
        }

        return bst.insert(putusan);
    }

    public Putusan search(String caseId) {
        if (caseId == null || caseId.isBlank()) {
            return null;
        }

        Putusan key = bstKey(caseId);
        return bst.search(key);
    }

    private Putusan bstKey(String caseId) {
        return new Putusan(
                caseId,
                "KEY",
                "KEY",
                null,
                "KEY",
                "KEY",
                0,
                "KEY",
                "KEY",
                0,
                0,
                0,
                "KEY",
                "KEY",
                "KEY",
                "KEY"
        );
    }

    public boolean delete(String caseId) {
        if (caseId == null || caseId.isBlank()) {
            return false;
        }

        return bst.delete(bstKey(caseId));
    }

    public int size() {
        return bst.size();
    }

    public int height() {
        return bst.height();
    }

    public int getComparisons() {
        return bst.getComparisons();
    }

    public void resetComparisons() {
        bst.resetComparisons();
    }

    public BinarySearchTree<Putusan> getTree() {
        return bst;
    }
}
