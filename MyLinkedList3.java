

public class MyLinkedList3<E> implements MyList<E> {
    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
        E getData() {
            return data;
        }
        Node<E> getNext() {
            return next;
        }
        void setNext(Node<E> next) {
            this.next = next;
        }
    }
    private Node<E> head;   
    private Node<E> tail;
    private int size;
    @Override public void add(E element) { 
        Node<E> newNode = new Node<>(element);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    @Override public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }
    @Override public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<E> current = head;
        Node<E> previous = null;
        for (int i = 0; i < index; i++) {
            previous = current;
            current = current.getNext();
        }
        if (previous == null) { // Removing the head
            head = current.getNext();
        } else {
            previous.setNext(current.getNext());
        }
        if (current == tail) { // Removing the tail
            tail = previous;
        }
        size--;
        return current.getData();
    }
    @Override public int size() {return size;}
    @Override public void printList() { 
        Node<E> current = head;
        while (current != null) {
            System.out.print(current.getData() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
    @Override public int find(E element) { 
        Node<E> current = head;
        int index = 0;
        while (current != null) {
            if (current.getData().equals(element)) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }
    @Override public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
    @Override public void reverse() {
        Node<E> previous = null;
        Node<E> current = head;
        tail = head; // New tail will be the old head
        while (current != null) {
            Node<E> nextNode = current.getNext();
            current.setNext(previous);
            previous = current;
            current = nextNode;
        }
        head = previous; // New head is the last processed node
    }
}