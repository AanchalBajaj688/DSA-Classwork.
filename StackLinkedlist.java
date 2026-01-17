public class StackLinkedlist {

    private Node top;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println(value + " pushed to stack");
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        int popped = top.data;
        top = top.next;
        return popped;
    }

    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void printStack() {
        Node current = top;
        System.out.print("Stack elements: ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public void printStack2() {
        while (!isEmpty()) {
            System.out.println(peek());
            pop();
        }
    }

    public static void main(String[] args) {
        StackLinkedlist stack = new StackLinkedlist();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.printStack();

        System.out.println("Top element: " + stack.peek());
        System.out.println("Popped element: " + stack.pop());

        stack.printStack();

        System.out.println("Printing using printStack2:");
        stack.printStack2();
    }
}
