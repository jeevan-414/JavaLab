import java.util.Scanner;

class Stack {
    private final int MAX = 10;
    private int[] stack = new int[MAX];
    private int top = -1;

    void push(int value) {
        if (top == MAX - 1) System.out.println("Stack Overflow");
        else stack[++top] = value;
    }
    void pop() {
        if (top == -1) System.out.println("Stack Underflow");
        else System.out.println("Popped: " + stack[top--]);
    }
    void peek() {
        if (top == -1) System.out.println("Stack is empty");
        else System.out.println("Top: " + stack[top]);
    }
    void display() {
        if (top == -1) System.out.println("Stack is empty");
        for (int i = top; i >= 0; i--)
            System.out.println(stack[i]);
    }
}

public class StackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack s = new Stack();
        while (true) {
            System.out.println("1.Push 2.Pop 3.Peek 4.Display 5.Exit");
            switch (sc.nextInt()) {
                case 1:
                    System.out.print("Value: ");
                    s.push(sc.nextInt());
                    break;
                case 2: s.pop(); break;
                case 3: s.peek(); break;
                case 4: s.display(); break;
                case 5: return;
                default: System.out.println("Invalid choice");
            }
        }
    }
}
