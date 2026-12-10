import structures.linkedlist.SinglyLinkedList;

public class Main {

    public static void main(String[] args) {

        // Test 1: Empty list
        System.out.println("TEST 1: Empty List");
        SinglyLinkedList list1 = new SinglyLinkedList();

        try {
            list1.deleteAtPosition(0);
            System.out.println("FAILED: Exception was expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }

        // Test 2: Delete from beginning
        System.out.println("\nTEST 2: Delete Beginning");
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insertAtEnd(10);
        list2.insertAtEnd(20);
        list2.insertAtEnd(30);

        list2.deleteAtPosition(0);
        list2.printList();
        System.out.println("\nExpected: 20 -> 30 -> null");
        System.out.println("Size: " + list2.getSize());

        // Test 3: Delete from middle
        System.out.println("\nTEST 3: Delete Middle");
        SinglyLinkedList list3 = new SinglyLinkedList();
        list3.insertAtEnd(10);
        list3.insertAtEnd(20);
        list3.insertAtEnd(30);

        list3.deleteAtPosition(1);
        list3.printList();
        System.out.println("\nExpected: 10 -> 30 -> null");

        // Test 4: Delete from end
        System.out.println("\nTEST 4: Delete End");
        SinglyLinkedList list4 = new SinglyLinkedList();
        list4.insertAtEnd(10);
        list4.insertAtEnd(20);
        list4.insertAtEnd(30);

        list4.deleteAtPosition(2);
        list4.printList();
        System.out.println("\nExpected: 10 -> 20 -> null");

        // Test 5: Single node
        System.out.println("\nTEST 5: Single Node");
        SinglyLinkedList list5 = new SinglyLinkedList();
        list5.insertAtEnd(10);

        list5.deleteAtPosition(0);
        list5.printList();
        System.out.println("\nExpected: List is empty.");
        System.out.println("Size: " + list5.getSize());

        // Test 6: Negative index
        System.out.println("\nTEST 6: Negative Index");
        SinglyLinkedList list6 = new SinglyLinkedList();
        list6.insertAtEnd(10);
        list6.insertAtEnd(20);

        try {
            list6.deleteAtPosition(-1);
            System.out.println("FAILED: Exception was expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }

        // Test 7: Out of range
        System.out.println("\nTEST 7: Out of Range");
        SinglyLinkedList list7 = new SinglyLinkedList();
        list7.insertAtEnd(10);
        list7.insertAtEnd(20);

        try {
            list7.deleteAtPosition(2);
            System.out.println("FAILED: Exception was expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }


        System.out.println("\nTEST 8: Insert Negative Index");

        SinglyLinkedList list8 = new SinglyLinkedList();
        list8.insertAtEnd(10);
        list8.insertAtEnd(20);

        try {
            list8.insertAtPosition(-1, 15);
            System.out.println("FAILED: Exception expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }

        list8.printList();
        System.out.println("\nExpected: 10 -> 20 -> null");


        System.out.println("\nTEST 9: Insert Out of Range");

        SinglyLinkedList list9 = new SinglyLinkedList();
        list9.insertAtEnd(10);
        list9.insertAtEnd(20);

        try {
            list9.insertAtPosition(3, 30);
            System.out.println("FAILED: Exception expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }

        list9.printList();
        System.out.println("\nExpected: 10 -> 20 -> null");


        // TEST 10: Get elements by index
        System.out.println("\nTEST 10: Get Elements");

        SinglyLinkedList list10 = new SinglyLinkedList();

        list10.insertAtEnd(10);
        list10.insertAtEnd(20);
        list10.insertAtEnd(30);

        System.out.println("Index 0: " + list10.get(0)); // Expected: 10
        System.out.println("Index 1: " + list10.get(1)); // Expected: 20
        System.out.println("Index 2: " + list10.get(2)); // Expected: 30


        // TEST 11: Get negative index
        System.out.println("\nTEST 11: Get Negative Index");

        try {
            list10.get(-1);
            System.out.println("FAILED: Exception expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }


        // TEST 12: Get out of range
        System.out.println("\nTEST 12: Get Out of Range");

        try {
            list10.get(3);
            System.out.println("FAILED: Exception expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }


        // TEST 13: Get from empty list
        System.out.println("\nTEST 13: Get From Empty List");

        SinglyLinkedList list11 = new SinglyLinkedList();

        try {
            list11.get(0);
            System.out.println("FAILED: Exception expected.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("PASSED: Exception caught.");
        }


        // TEST 14: Clear the list
        System.out.println("\nTEST 14: Clear List");

        SinglyLinkedList list12 = new SinglyLinkedList();

        list12.insertAtEnd(10);
        list12.insertAtEnd(20);
        list12.insertAtEnd(30);

        list12.clear();

        list12.printList();
        System.out.println("\nSize: " + list12.getSize());
        System.out.println("Expected size: 0");

    }
}
