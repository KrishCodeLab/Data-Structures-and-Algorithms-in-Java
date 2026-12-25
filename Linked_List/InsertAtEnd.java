package Linked_List;

class Node {
  Node next;
  int data;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

public class InsertAtEnd {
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

    Node head = first;

    Node temp = head;

    Node newNode = new Node(600);

    while (temp.next != null) {
      temp = temp.next;
    }

    temp.next = newNode;

    temp = head;

    while (temp != null) {
      System.out.print(temp.data + "-->");
      temp = temp.next;
    }
    System.out.print("NULL");
  }
}
