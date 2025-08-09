public class MyListTest {

    public static void main(String[] args) {
    // Test our ArrayList implementation
    MyList<String> arrayList = new MyArrayList<>();
    runTests(arrayList);
    MyList<String> linkedList = new MyLinkedList<>();
    runTests(linkedList);
    }

    /**
     * Runs a standardized suite of tests on any object that implements the MyList interface.
     * @param list The list to be tested (e.g., MyArrayList or MyLinkedList).
     */
    public static void runTests(MyList<String> list) {
        System.out.println("--- Testing: " + list.getClass().getSimpleName() + " ---");

        // Test add, get, and remove
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.print("After adding: ");
        list.printList(); 
        System.out.println("Element at index 1: " + list.get(1)); 
        list.remove(1);
        System.out.print("After removing index 1: ");
        list.printList();

        // Test find
        System.out.println("Index of 'Cherry': " + list.find("Cherry"));
        System.out.println("Index of 'Banana': " + list.find("Banana")); 

        // Test clear
        list.clear();
        System.out.print("After clearing: ");
        list.printList();
        System.out.println("Size after clear: " + list.size());

        // Test reverse
        list.add("One");
        list.add("Two");
        list.add("Three");
        System.out.print("Before reversing: ");
        list.printList();
        list.reverse();
        System.out.print("After reversing: ");
        list.printList();
        
        System.out.println("--- Test complete for " + list.getClass().getSimpleName() + " ---\n");
    }
}
