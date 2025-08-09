

public class Test_arrayList {
    public static void main(String[] args) {
        MyList<String> ArrayList = new MyArrayList<>(10);
        ArrayList.add("A");
        ArrayList.printList(); 
        ArrayList.size();
        
        ArrayList.add("B");
        ArrayList.printList();
        ArrayList.add("C");
        ArrayList.printList();
        ArrayList.add("D");
        ArrayList.printList();
        ArrayList.add("E");
        ArrayList.printList();
        ArrayList.add("F");
        ArrayList.printList();
        ArrayList.clear();
        ArrayList.printList();
    }
}
