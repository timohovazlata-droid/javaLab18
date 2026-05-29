public class MyArrayList {

    private Object[] buffer;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        buffer = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    public MyArrayList(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Початкова ємність має бути більше нуля, отримано: " + initialCapacity);
        }
        buffer = new Object[initialCapacity];
        size = 0;
    }

    public void add(Object element) {
        ensureCapacity();
        buffer[size++] = element;
    }

    public void add(int index, Object element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Індекс " + index + " виходить за межі [0, " + size + "]");
        }
        ensureCapacity();
        System.arraycopy(buffer, index, buffer, index + 1, size - index);
        buffer[index] = element;
        size++;
    }

    public void remove(int index) {
        checkIndex(index);
        int moved = size - index - 1;
        if (moved > 0) {
            System.arraycopy(buffer, index + 1, buffer, index, moved);
        }
        buffer[--size] = null;
    }

    public Object get(int index) {
        checkIndex(index);
        return buffer[index];
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return buffer.length;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Індекс " + index + " виходить за межі. Поточний розмір: " + size
            );
        }
    }

    private void ensureCapacity() {
        if (size == buffer.length) {
            int newCapacity = buffer.length * 2;
            Object[] newBuffer = new Object[newCapacity];
            System.arraycopy(buffer, 0, newBuffer, 0, size);
            buffer = newBuffer;
        }
    }

    @Override
    public String toString() {
        if (size == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(buffer[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}