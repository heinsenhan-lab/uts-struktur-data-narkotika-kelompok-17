package mst;

import datastructure.DynamicArray;

public class KruskalResult<T> {
    private final DynamicArray<WeightedEdge<T>> selectedEdges;
    private final DynamicArray<WeightedEdge<T>> rejectedEdges;
    private final int totalWeight;
    private final int componentCount;

    public KruskalResult(
            DynamicArray<WeightedEdge<T>> selectedEdges,
            DynamicArray<WeightedEdge<T>> rejectedEdges,
            int totalWeight,
            int componentCount) {

        this.selectedEdges = selectedEdges;
        this.rejectedEdges = rejectedEdges;
        this.totalWeight = totalWeight;
        this.componentCount = componentCount;
    }

    public DynamicArray<WeightedEdge<T>> getSelectedEdges() {
        return selectedEdges;
    }

    public DynamicArray<WeightedEdge<T>> getRejectedEdges() {
        return rejectedEdges;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public int getComponentCount() {
        return componentCount;
    }
}