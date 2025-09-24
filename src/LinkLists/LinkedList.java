package LinkLists;

public class LinkedList {
    public Node head;

    public LinkedList() {
        Node head = null;
    }

    public void printList() {
        Node current = this.head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("\n");
    }

    public void append(int data){
        Node newNode = new Node(data);

        if(head == null){
            this.head = newNode;
        }
        else {
            Node current = this.head;
            while ( current.next !=null){
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public void appendFront(int data){
        Node newNode = new Node(data);
        if( this.head == null){
            this.head = newNode;
        }
        else{
            newNode.next = this.head;
            this.head = newNode;
        }
    }

    public void removeFirst(){
        if(this.head == null){
            System.out.println("List is empty");
            return;
        }
        this.head = this.head.next;
    }

    public void removeLast(){
        if(this.head == null){
            System.out.println("List is empty");
            return;
        }
        if(this.head.next ==null){
            this.head = null;
            return;
        }
        Node current = this.head;
        while(current.next.next !=null){
            current = current.next;
        }
        current.next = null;
    }

}
