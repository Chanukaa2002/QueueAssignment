package Stack;

public class DynamicStackMain {
    public static void main(String[] args) {
        DynamicStack ds = new DynamicStack();
        ds.push(1);
        ds.push(2);
        ds.push(3);
        ds.push(4);
        System.out.println("------------------------------------------------------------");
        ds.pop();
        ds.pop();
        System.out.println("------------------------------------------------------------");
        System.out.println("Peek is: " + ds.peek());

    }
}
