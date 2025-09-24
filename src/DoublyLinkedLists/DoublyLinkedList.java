package DoublyLinkedLists;

public class DoublyLinkedList {
    Node head;

    public DoublyLinkedList() {
        this.head = null;
    }

    public void insert(int val){
        Node newNode = new Node(val);
        if(head==null){
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
    }
    public void remove(){
        if (head == null){
            System.out.println("List is empty");
            return;
        }
        if(head.next == null){
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next != null){
            temp = temp.next;
        }
        temp.prev.next = null;
    }
    public void insertAtFront(int val){
        Node newNode = new Node(val);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public void removeAtFront(){
        if (head == null){
            System.out.println("List is empty");
            return;
        }
        if (head.next == null){
            head = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }
    public void insertAtGivenIndex(int index,int val){
        if(index == 0){
            insertAtFront(val);
            return;
        }
        Node newNode = new Node(val);
        Node temp = head;
        for(int i = 0; i < index -1 && temp !=null; i++){
            temp = temp.next;
        }
        if(temp == null){
            System.out.println("Index out of bounds");
            return;
        }
        newNode.next = temp.next;
        newNode.prev = temp;
        if(temp.next != null){
            temp.next.prev = newNode;
        }
        temp.next = newNode;
    }
    public void removeAtGivenIndex(int index) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (index == 0) {
            removeAtFront();
            return;
        }
        Node temp = head;
        for (int i = 0; i < index && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Index out of bounds!");
            return;
        }
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
