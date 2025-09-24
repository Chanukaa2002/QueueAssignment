package Queue;

public class Queue {
    int[] array;
    int front;
    int rear;
    int itemCount;

    public Queue(int size) {
        this.array = new int[size];
        this.front = 0;
        this.rear = 0;
        this.itemCount = 0;
    }

    public boolean isFull() {
        return this.itemCount == array.length;
    }

    public boolean isEmpty() {
        return this.itemCount == 0;
    }

    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        array[rear] = value;
        rear = (rear + 1) % array.length;
        itemCount++;
        System.out.println(value + " enqueued");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -999;
        }
        int value = array[front];
        front = (front + 1) % array.length;
        itemCount--;
        System.out.println(value + " dequeued");
        return value;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = 0; i < itemCount; i++) {
            System.out.print(array[(front + i) % array.length] + " ");
        }
        System.out.println();
    }

}
