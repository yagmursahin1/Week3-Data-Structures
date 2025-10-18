import java.util.Arrays;

public class MinHeap<T extends Comparable<? super T>> implements MinHeapInterface<T> {
    private T[] heap;           
    private int lastIndex;      
    private boolean initialized;
    private static final int DEFAULT_CAPACITY = 25;

    public MinHeap() {
        this(DEFAULT_CAPACITY);
    }

    public MinHeap(int initialCapacity) {
        T[] tempHeap = (T[]) new Comparable[initialCapacity + 1];
        heap = tempHeap;
        lastIndex = 0;
        initialized = true;
    }

    @Override
    public void add(T newEntry) {
        checkInitialization();
        int newIndex = lastIndex + 1;
        int parentIndex = newIndex / 2;
        while (parentIndex > 0 && newEntry.compareTo(heap[parentIndex]) < 0) {
            heap[newIndex] = heap[parentIndex];
            newIndex = parentIndex;
            parentIndex = newIndex / 2;
        }
        heap[newIndex] = newEntry;
        lastIndex++;
        ensureCapacity();
    }

    @Override
    public T removeMin() {
        checkInitialization();
        if (isEmpty())
            return null;
        else {
            T root = heap[1];
            heap[1] = heap[lastIndex];
            lastIndex--;
            reheap(1);
            return root;
        }
    }

    private void reheap(int rootIndex) {
        boolean done = false;
        T orphan = heap[rootIndex];
        int leftChildIndex = 2 * rootIndex;

        while (!done && (leftChildIndex <= lastIndex)) {
            int smallerChildIndex = leftChildIndex;
            int rightChildIndex = leftChildIndex + 1;
            if (rightChildIndex <= lastIndex &&
                heap[rightChildIndex].compareTo(heap[leftChildIndex]) < 0)
                smallerChildIndex = rightChildIndex;

            if (orphan.compareTo(heap[smallerChildIndex]) > 0) {
                heap[rootIndex] = heap[smallerChildIndex];
                rootIndex = smallerChildIndex;
                leftChildIndex = 2 * rootIndex;
            } else
                done = true;
        }
        heap[rootIndex] = orphan;
    }

    @Override
    public T getMin() {
        checkInitialization();
        if (isEmpty())
            return null;
        else
            return heap[1];
    }

    @Override
    public boolean isEmpty() {
        return lastIndex < 1;
    }

    @Override
    public int getSize() {
        return lastIndex;
    }

    @Override
    public void clear() {
        while (lastIndex > -1) {
            heap[lastIndex] = null;
            lastIndex--;
        }
        lastIndex = 0;
    }

    private void ensureCapacity() {
        if (lastIndex >= heap.length - 1)
            heap = Arrays.copyOf(heap, 2 * heap.length);
    }

    private void checkInitialization() {
        if (!initialized)
            throw new SecurityException("Heap object is not initialized properly.");
    }
}
