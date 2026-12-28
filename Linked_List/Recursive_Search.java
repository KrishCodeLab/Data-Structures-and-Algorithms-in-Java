package Linked_List;

public class Recursive_Search {
  public static class Node {
    Node next;
    int data;

    Node(int data) {
      this.data = data;
      this.next = null;
    }

  }

  public static Node head;

  public static boolean Recursive_Serach(Node head, int key) {
    if (head == null) {
      return false;
    }
    if (head.data == key) {
      return true;
    }
    return Recursive_Serach(head.next, key);
  }

  public static void main(String[] args) {
    Node first = new Node(100);
    Node second = new Node(200);
    Node third = new Node(300);
    Node fourth = new Node(400);
    Node fifth = new Node(500);

    first.next = second;
    second.next = third;
    third.next = fourth;
    fourth.next = fifth;

    head = first;
    int key = 200;

    boolean result = Recursive_Serach(head, key);
    if (result) {
      System.out.println("Node found in linked list");
    } else {
      System.out.println("Node not found in linked list");
    }
  }
}
