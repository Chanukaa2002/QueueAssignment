package DoublyLinkedLists;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insert(10);
        dll.insert(20);
        dll.insert(30);
        dll.display();

        dll.insertAtFront(5);
        dll.display();

        dll.insertAtGivenIndex(2, 15);
        dll.display();

        dll.remove();
        dll.display();

        dll.removeAtFront();
        dll.display();

        dll.removeAtGivenIndex(1);
        dll.display();
    }
}