package Stack;

public class StaticStackMain {
    public static void main(String[] args) {
        Stack s1 = new Stack(4);
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        int popVal = s1.pop();
        if(popVal==-1){
            System.out.println("Stack is underflow");
        }
        System.out.println("Poped value is, "+popVal);

        int peekVal = s1.peek();
        if(peekVal==-1){
            System.out.println("Stack is underflow");
        }
        System.out.println("Peek value is, "+peekVal);
    }
}