package Linked_List;

public class Reverse {
  public static class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
      this.next = null;
    }

  }

  public static Node head;

  public static void Reverse_Linkedlist(Node head) {
    Node curr; // curr stores current element
    Node next; // next stores the remaining list
    Node prev; // prev stores the node to point

    curr = head;
    prev = null;

    while (curr != null) {
      next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    Reverse.head = prev;
  }

  public static Node Reverse_Linkedlist_ReturnWithNode(Node head) {
    Node curr;
    Node next;
    Node prev;

    curr = head;
    prev = null;
    while (curr != null) {
      next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;

    }

    return prev;
  }

  public static void display_linkedlist() {
    Node temp;
    temp = head;
    while (temp != null) {
      System.out.print(temp.data + "-->");
      temp = temp.next;
    }
    System.out.print("NULL");
  }

  public static void main(String[] args) {
    // Check Palindrome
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

    Reverse_Linkedlist(head);
    display_linkedlist();

    head = Reverse_Linkedlist_ReturnWithNode(head);
    display_linkedlist();
  }
}
