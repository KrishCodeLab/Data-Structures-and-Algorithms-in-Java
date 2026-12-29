package Stack;

import java.util.Scanner;

public class Stack_Array {
  int[] stack;
  int top;
  int size;

  Stack_Array(int size) {
    this.size = size;
    top = -1;
    stack = new int[size];
  }

  void push(int value) {
    if (top == size - 1) {
      System.out.println("The Stack in Overflow");
      return;
    }

    top++;
    stack[top] = value;

  }

  int pop() {
    if (top == -1) {
      System.out.println("The Stack is Underflow");
      return -1;
    }
    int removed = stack[top];
    top--;
    System.out.println(removed + " removed from stack");
    return removed;
  }

  int peek() {
    int peek = stack[top];
    return peek;
  }

  void display() {
    if (isEmpty()) {
      System.out.println("Stack is empty ! ");
      return;
    }

    for (int i = top; i >= 0; i--) {
      System.out.println(stack[i] + " ");
    }

  }

  boolean isEmpty() {
    if (top == -1) {
      return true;
    }
    return false;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Size of Stack : ");
    int size = sc.nextInt();

    Stack_Array s = new Stack_Array(size);
    s.push(10);
    s.push(20);
    s.push(30);

    s.push(40);
    s.display();
    s.pop();
    s.display();
    s.pop();
    s.display();

    System.out.println(s.peek());
  }
}
