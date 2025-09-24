package Queue;

public class StaticQueueMain {
    public static void main(String[] args) {
        Queue q = new Queue(4);
        q.enqueue(1);
        q.display();
        q.enqueue(2);
        q.display();
        q.enqueue(3);
        q.display();
        q.enqueue(4);
        q.display();
        q.dequeue();
        q.display();
        q.enqueue(10);
        q.display();
    }
}
