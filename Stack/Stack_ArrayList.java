package Stack;

import java.util.ArrayList;

public class Stack_ArrayList {
  static ArrayList<Integer> list = new ArrayList<>();

  public static boolean isEmpty() {
    if (list.size() == 0) {
      return true;
    }
    return false;
  }

  public void push(int value) {
    list.add(value);
  }

  public int pop() {
    if (isEmpty()) {
      System.out.println("Stack Underflow");
      return -1;
    }
    int element_removed = list.get(list.size() - 1);
    list.remove(list.size() - 1);
    return element_removed;
  }

  public int peek() {
    if (isEmpty()) {
      System.out.println("The Stack is empty");
      return -1;
    }
    int peek = list.get(list.size() - 1);
    return peek;
  }

  public void display() {
    for (int i = list.size() - 1; i >= 0; i--) {
      System.out.println(list.get(i));
    }
  }

  public static void main(String[] args) {

    Stack_ArrayList s = new Stack_ArrayList();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);
    s.display();
    System.out.println("==================================================");
    System.out.println(s.pop() + " Removed from list");
    System.out.println(s.pop() + " Removed from list");
    System.out.println("==================================================");

    s.display();
    System.out.println("==================================================");

    System.out.println(s.peek());

  }
}
