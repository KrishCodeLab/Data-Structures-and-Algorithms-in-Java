package Linked_List;

public class FindNthNode_Remove {
  public static class Node {
    Node next;
    int data;

    Node(int data) {
      this.data = data;
      this.next = null;

    }
  }

  public static Node head;

  public static void Find_and_Remove(Node head, int n) {
    int count = 1;
    Node temp = head;

    while (temp != null && count != n - 1) {
      temp = temp.next;
      count = count + 1;
    }

    // temp is reached before nth node
    temp.next = temp.next.next;
  }

  public static void display() {
    Node temp = head;

    while (temp != null) {
      System.out.print(temp.data + "-->");
      temp = temp.next;
    }
    System.out.print("Null");
  }

  public static void main(String[] args) {
    Node first = new Node(100);
    Node second = new Node(200);
    Node third = new Node(300);
    Node fourth = new Node(400);
    Node fifth = new Node(500);
    Node sixth = new Node(600);
    Node seventh = new Node(700);
    Node eight = new Node(800);

    first.next = second;
    second.next = third;
    third.next = fourth;
    fourth.next = fifth;
    fifth.next = sixth;
    sixth.next = seventh;
    seventh.next = eight;

    head = first;
    int n = 4;
    Find_and_Remove(head, n);
    display();
  }
}
