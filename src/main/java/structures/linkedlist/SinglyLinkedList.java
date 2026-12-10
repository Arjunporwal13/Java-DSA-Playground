package structures.linkedlist;

public class SinglyLinkedList {
    private Node head;

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.setNext(head);
        head = newNode;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(newNode);
    }

    public void insertAtPosition(int index, int data) {
        int size = getSize();

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        if (index == 0) {
            insertAtBeginning(data);
            return;
        }

        if (index == size) {
            insertAtEnd(data);
            return;
        }

        int count = 0;
        Node current = head;

        while (count != index - 1) {
            current = current.getNext();
            count++;
        }

        Node newNode = new Node(data);
        newNode.setNext(current.getNext());
        current.setNext(newNode);
    }

    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        head = head.getNext();
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        if (head.getNext() == null) {
            head = null;
            return;
        }

        Node current = head;

        while (current.getNext().getNext() != null) {
            current = current.getNext();
        }

        current.setNext(null);
    }

    public void deleteAtPosition(int index) {
        int size = getSize();

        if (size == 0 || index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        if (index == 0) {
            deleteFromBeginning();
            return;
        }

        int count = 0;
        Node current = head;

        while (count != index - 1) {
            current = current.getNext();
            count++;
        }

        current.setNext(current.getNext().getNext());
    }

    public boolean search(int data) {

        Node current = head;

        while (current != null) {
            if (current.getData() == data) return true;
            current = current.getNext();
        }

        return false;
    }

    public int getSize() {
        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.getNext();
        }

        return count;
    }

    public void printList() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }

        System.out.print("null");
    }

    public void clear() {
        head = null;
    }

    public int get(int index) {
        int size = getSize();

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        int count = 0;
        Node current = head;

        while (count != index) {
            current = current.getNext();
            count ++;
        }

        return current.getData();
    }
}