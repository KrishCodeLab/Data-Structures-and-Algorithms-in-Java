package Linked_List;

public class Linkedlist {

  public static class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }

  Node head;

  public void insert(int data) {
    Node newNode = new Node(data);
    if (head == null) {
      head = newNode;
    } else {
      Node temp;
      temp = head;

      while (temp.next != null) {
        temp = temp.next;
      }
      temp.next = newNode;
    }

  }

  public void display() {
    Node temp;
    temp = head;

    if (temp == null) {
      System.out.println("The Linkedlist is empty...");
    } else {
      while (temp != null) {
        System.out.print(temp.data + "-->");
        temp = temp.next;
      }
      System.out.print("Null");
    }
  }

  public void Remove_First() {
    Node temp = head;
    if (temp == null) {
      System.out.println("The Linkedlist is empty..");
    } else {
      // Remove First Node
      head = head.next;

    }
  }

  public void Remove_Last() {
    Node temp = head;
    if (temp == null) {
      System.out.println("The Linkedlist is empty...");
    } else {
      while (temp.next.next != null) {
        temp = temp.next;
      }
      temp.next = null;
    }
  }

  public static void main(String[] args) {

    Linkedlist list = new Linkedlist();
    list.insert(1);
    list.insert(2);
    list.insert(3);
    list.insert(4);
    list.insert(5);
    System.out.println("Original Linked List :");
    list.display();

    list.Remove_First();

    System.out.println("\nFirst Node Removed : ");
    list.display();

    list.Remove_Last();
    System.out.println("\nLast Node Removed");
    list.display();

  }
}