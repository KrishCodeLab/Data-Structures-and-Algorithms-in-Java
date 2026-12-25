package Linked_List;

class Node {
  Node next;
  int data;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

public class InsertAtStart {

  public static void main(String[] args) {
    Node first = new Node(100);
    Node second = new Node(200);
    Node third = new Node(300);
    Node fourth = new Node(400);
    Node fifth = new Node(500);
    Node sixth = new Node(600);

    // set Reference

    first.next = second;
    second.next = third;
    third.next = fourth;
    fourth.next = fifth;
    fifth.next = sixth;

    Node head = first;

    Node newNode = new Node(1000);
    newNode.next = head;
    head = newNode;

    // Traverse
    Node temp = head;

    while (temp.next != null) {
      System.out.print(temp.data + "-->");
      temp = temp.next;
    }
    System.out.print("NULL");
  }

}
