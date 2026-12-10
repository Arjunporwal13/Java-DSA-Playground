package structures.linkedlist;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinglyLinkedListTest {

    @Test
    void newListShouldBeEmpty() {

        SinglyLinkedList list = new SinglyLinkedList();

        assertEquals(0, list.getSize());
    }

    @Test
    void insertAtBeginningShouldInsertElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtBeginning(10);

        assertEquals(1, list.getSize());
        assertEquals(10, list.get(0));
    }

    @Test
    void insertAtEndShouldInsertElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        assertEquals(3, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void insertAtPositionShouldInsertElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(30);

        list.insertAtPosition(1, 20);

        assertEquals(3, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void deleteFromBeginningShouldRemoveFirstElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.deleteFromBeginning();

        assertEquals(2, list.getSize());
        assertEquals(20, list.get(0));
        assertEquals(30, list.get(1));
    }

    @Test
    void deleteFromEndShouldRemoveLastElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.deleteFromEnd();

        assertEquals(2, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
    }

    @Test
    void deleteAtPositionShouldRemoveElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.deleteAtPosition(1);

        assertEquals(2, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));
    }

    @Test
    void deleteSingleElementShouldMakeListEmpty() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtBeginning(10);

        list.deleteFromEnd();

        assertEquals(0, list.getSize());
    }

    @Test
    void searchShouldReturnTrueWhenElementExists() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        assertTrue(list.search(20));
    }

    @Test
    void searchShouldReturnFalseWhenElementDoesNotExist() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        assertFalse(list.search(40));
    }

    @Test
    void searchShouldReturnFalseForEmptyList() {

        SinglyLinkedList list = new SinglyLinkedList();

        assertFalse(list.search(10));
    }

    @Test
    void getShouldReturnElementAtValidIndex() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void getShouldThrowExceptionForNegativeIndex() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> list.get(-1)
        );
    }

    @Test
    void getShouldThrowExceptionForIndexEqualToSize() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> list.get(2)
        );
    }

    @Test
    void getShouldThrowExceptionForEmptyList() {

        SinglyLinkedList list = new SinglyLinkedList();

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> list.get(0)
        );
    }

    @Test
    void clearShouldRemoveAllElements() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.clear();

        assertEquals(0, list.getSize());   
        assertFalse(list.search(10));
    }

    @Test
    void clearShouldWorkOnEmptyList() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.clear();

        assertEquals(0, list.getSize());
        assertFalse(list.search(10));
    }

    @Test
    void insertShouldAllowDuplicateValues() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(10);

        assertEquals(3, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(10, list.get(2));
    }

    @Test
    void searchShouldFindDuplicateValues() {
        
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(10);

        assertTrue(list.search(10));
    }

    @Test
    void deleteShouldRemoveOnlyOneOccurrenceOfDuplicate() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(10);

        list.deleteAtPosition(0);

        assertEquals(2, list.getSize());
        assertEquals(20, list.get(0));
        assertEquals(10, list.get(1));
        assertTrue(list.search(10));
    }

    @Test
    void sizeShouldRemainConsistentAfterMultipleOperations() {

        SinglyLinkedList list = new SinglyLinkedList();

        assertEquals(0, list.getSize());

        list.insertAtBeginning(10);
        assertEquals(1, list.getSize());

        list.insertAtEnd(20);
        assertEquals(2, list.getSize());

        list.insertAtPosition(1, 30);
        assertEquals(3, list.getSize());

        list.deleteFromBeginning();
        assertEquals(2, list.getSize());

        list.deleteFromEnd();
        assertEquals(1, list.getSize());

        list.insertAtEnd(10);
        assertEquals(2, list.getSize());

        list.clear();
        assertEquals(0, list.getSize());
    }

    @Test
    void insertAtPositionShouldWorkAtBeginning() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtPosition(0, 10);

        assertEquals(3, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void insertAtPositionShouldWorkAtEnd() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtPosition(2, 30);

        assertEquals(3, list.getSize());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void insertAtPositionShouldThrowExceptionForNegativeIndex() {

        SinglyLinkedList list = new SinglyLinkedList();

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> list.insertAtPosition(-1, 10)
        );
    }

    @Test
    void insertAtPositionShouldThrowExceptionForIndexGreaterThanSize() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> list.insertAtPosition(2, 20)
        );
    }

    @Test
    void deleteFromBeginningShouldHandleEmptyList() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.deleteFromBeginning();
        assertEquals(0, list.getSize());
        assertFalse(list.search(10));
    }

    @Test
    void deleteFromEndShouldHandleEmptyList() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.deleteFromEnd();
        assertEquals(0, list.getSize());
        assertFalse(list.search(10));
    }

    @Test
    void deleteAtPositionShouldThrowExceptionForNegativeIndex() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtBeginning(10);
        list.insertAtBeginning(20);
        list.insertAtBeginning(30);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.deleteAtPosition(-1);
        });
    }

    @Test
    void deleteAtPositionShouldThrowExceptionForIndexEqualToSize() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        assertThrows(
            IndexOutOfBoundsException.class,
            () -> list.deleteAtPosition(3)
        );
    }

    @Test
    void deleteFromBeginningShouldHandleSingleElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtBeginning(10);
        list.deleteFromBeginning();

        assertEquals(0, list.getSize());
        assertFalse(list.search(10));
    }

    @Test
    void deleteFromEndShouldHandleSingleElement() {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtBeginning(10);
        list.deleteFromEnd();

        assertEquals(0, list.getSize());
        assertFalse(list.search(10));
    }

}