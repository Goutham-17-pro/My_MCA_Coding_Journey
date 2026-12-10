public class Stack {

    int stack[] = new int[10];
    int tos;

    // Constructor
    Stack() {
        tos = -1;
    }

    // Push operation
    void push(int item) {
        if (tos == 9) {
            System.out.println("Stack is full");
        } else {
            stack[++tos] = item;
        }
    }

    // Pop operation
    int pop() {
        if (tos < 0) {
            System.out.println("Stack is empty");
            return 0;
        } else {
            return stack[tos--];
        }
    }
}