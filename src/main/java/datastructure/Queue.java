
package datastructure;

public class Queue<T> {

    private Object[] data;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public Queue() {
        capacity = 10;
        data = new Object[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public void enqueue(T element) {
        if (size == capacity) {
            resize();
        }

        data[rear] = element;
        rear = (rear + 1) % capacity;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue kosong");
        }

        T removedElement = (T) data[front];

        data[front] = null;
        front = (front + 1) % capacity;
        size--;

        return removedElement;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue kosong");
        }

        return (T) data[front];
    }

    private void resize() {
        int newCapacity = capacity * 2;
        Object[] newData = new Object[newCapacity];

        for (int i = 0; i < size; i++) {
            newData[i] = data[(front + i) % capacity];
        }

        data = newData;
        capacity = newCapacity;
        front = 0;
        rear = size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
