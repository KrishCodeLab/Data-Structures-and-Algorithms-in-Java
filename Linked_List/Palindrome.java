package Linked_List;

public class Palindrome {
  public static class Node {
    Node next;
    int data;

    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }

  public static Node head;

  public static Node findMid(Node head) {
    Node slow = head;
    Node fast = head;

    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow;
  }

  public static boolean isPalindrome(Node head) {
    // check empty or single node condition
    if (head == null || head.next == null) {
      return true;
    }
    // find mid
    Node midNode = findMid(head);

    // Reverse 2nd hald
    Node prev = null;
    Node curr = midNode;
    Node next;
    while (curr != null) {
      next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    Node right = prev;
    Node left = head;

    // check left and right half
    while (right != null) {
      if (right.data != left.data) {
        return false;
      }
      left = left.next;
      right = right.next;
    }
    return true;
  }

  public static void main(String[] args) {
    Node first = new Node(100);
    Node second = new Node(200);
    Node third = new Node(300);
    Node fourth = new Node(200);
    Node fifth = new Node(100);

    first.next = second;
    second.next = third;
    third.next = fourth;
    fourth.next = fifth;

    head = first;

    if (isPalindrome(head)) {
      System.out.println("The linked list is palindrome");
    } else {
      System.out.println("The linked list is not  palindrome");

    }

  }
}
