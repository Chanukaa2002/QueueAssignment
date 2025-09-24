package Stack;

public class DynamicStack {
    Node top;

    public DynamicStack() {
        this.top = null;
    }

    public boolean isEmpty() {
        return this.top == null;
    }

    public void push(int data){
        Node newNode = new Node(data);
        newNode.next = top;
        this.top = newNode;
        System.out.println(data + " pushed");
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        int data = this.top.data;
        this.top = this.top.next;
        System.out.println(data + " popped");
        return data;
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        return this.top.data;
    }
}
