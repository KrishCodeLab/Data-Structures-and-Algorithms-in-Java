package Linked_List;

class Node {
  Node next;
  int data;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

public class InsertInMiddle {
  public static void main(String[] args) {

    Node first = new Node(1000);
    Node second = new Node(2000);
    Node third = new Node(3000);
    Node fourth = new Node(4000);
    Node fifth = new Node(5000);

    first.next = second;
    second.next = third;
    third.next = fourth;
    fourth.next = fifth;

    // Insert node after given node

    Node head = first;

    Node temp = head;

    // find position
    while (temp.data != 3000) {
      temp = temp.next;
    }

    Node newNode = new Node(9000);

    // 9000.next--->3000.next=4000
    newNode.next = temp.next;
    // 3000.next-->9000
    temp.next = newNode;

    temp = head;

    while (temp.next != null) {
      System.out.print(temp.data + "--->");
      temp = temp.next;
    }
    System.out.print("NULL");
    System.out.println();

    // Insert Node before given Node
    Node newNode1 = new Node(1111);
    temp = head;

    while (temp.next.data != 3000) {
      temp = temp.next;
    }

    newNode1.next = temp.next;
    temp.next = newNode1;

    temp = head;

    while (temp.next != null) {
      System.out.print(temp.data + "--->");
      temp = temp.next;
    }
    System.out.print("NULL");
  }
}
