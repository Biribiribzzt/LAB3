
public class MyArrayList<E> implements MyList<E> {
    private E[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        @SuppressWarnings("unchecked")
        E[] newElements = (E[]) new Object[DEFAULT_CAPACITY];
        this.elements = newElements;
        this.size = 0;
    }
    public MyArrayList(int initialCapacity) {
        @SuppressWarnings("unchecked")
        E[] newElements = (E[]) new Object[initialCapacity];
        this.elements = newElements;
        this.size = 0;
    }

    private void Resize (int newCapacity) {
        try {
            @SuppressWarnings("unchecked")
            E[] newElements = (E[]) new Object[newCapacity];
            System.arraycopy(elements, 0, newElements, 0, size);
            this.elements = newElements;
        } catch (ClassCastException e) {
            throw new RuntimeException("Type mismatch during resize", e);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new RuntimeException("Array index out of bounds during resize", e);
        }
    }

    @Override public void add(E element) { 
        // Resize if necessary 2x current size
        if (size == elements.length) {
            Resize(elements.length * 2);
        }
        elements[size++] = element;

    }
    @Override public int size() {return size;} // C = 1 then O(1)

    @Override public void printList() { // C = n then O(n)
        for (int i = 0; i < size; i++) {
            System.out.print(elements[i] + " ");
        }
        System.out.println();
    }

    @Override public int find(E target) { // 
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(target)) {
                return i;
            }
        }
        return -1; 
     }
    @Override public void clear() { // O(1)
        @SuppressWarnings("unchecked")
        E[] newElements = (E[]) new Object[elements.length];
        this.elements = newElements;
        this.size = 0;
    }
    @Override public void reverse() { // O(n)
        @SuppressWarnings("unchecked")
        E[] newElements = (E[]) new Object[elements.length];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[size - 1 - i];
        }
        this.elements = newElements;
    }
    @Override public E get(int index) {  //O(1)
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return elements[index];
     }
    @Override public E remove(int index) { 
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }       
        E removedElement = elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null; 
        if (size < elements.length / 4) { 
            Resize(elements.length / 2); 
        }
        return removedElement;
    }
}