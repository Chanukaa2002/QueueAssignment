package Stack;

public class Stack {

    int[] array;
    int top;
    int capacity;

    public Stack(int size){
       this.array = new int[size];
       this.top = -1;
       this.capacity = size;
    }

    private boolean isFull(){
        return this.top == this.capacity - 1;
    }

    private boolean isEmpty(){
        return this.top == -1;
    }

    public void push(int data){
        if(isFull()){
            System.out.println("Stack is full");
            return;
        }
        this.top++;
        this.array[top] = data;
        System.out.println(data + " pushed");
    }

    public int pop(){
        if(isEmpty()){
            return -1;
        }
        return array[top--];
    }

    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return array[top];
    }
}
