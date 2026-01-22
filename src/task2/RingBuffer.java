package task2;

public class RingBuffer<T> {

    private final Object[] storage;
    private int readPos = 0;
    private int writePos = 0;
    private int elementCount = 0;

    public RingBuffer(int capacity) {
        storage = new Object[capacity];
    }

    public synchronized void add(T value) throws InterruptedException {
        while (elementCount == storage.length)
            wait();

        storage[writePos] = value;
        writePos = (writePos + 1) % storage.length;
        elementCount++;

        notifyAll();
    }

    @SuppressWarnings("unchecked")
    public synchronized T get() throws InterruptedException {
        while (elementCount == 0)
            wait();

        T value = (T) storage[readPos];
        readPos = (readPos + 1) % storage.length;
        elementCount--;

        notifyAll();
        return value;
    }
}
