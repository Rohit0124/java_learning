package JavaPackage;

import java.util.ArrayList;

class Node
{
    int data;                           // Data part of the node
    Node next;                          // Pointer to the next node
    Node prev;                          // Pointer to the previous node

    public Node(int data)
    {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class DoublyLinkedList                  // DoublyLinkedList class to implement the doubly linked list
{
    Node head;                          // Head of the list (first node)

    public DoublyLinkedList() 
    {
        head = null;
    }
    
    public void insertEnd(int data)         // Method to insert a node at the end of the list
    {
        Node newNode = new Node(data);    
      
        if (head == null)                    // If the list is empty, make the new node the head
        {
            head = newNode;
            return;
        }

        // Traverse to the end of the list
        Node current = head;
        while (current.next != null) 
        {
            current = current.next;
        }

        // Make the last node's next pointer point to the new node
        current.next = newNode;
        newNode.prev = current;
    }

    // Method to delete a node by value
    public void deleteNode(int data) 
    {
        if (head == null) 
        {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        // Traverse the list to find the node to delete
        while (current != null && current.data != data) 
        {
            current = current.next;
        }

        // If the node wasn't found
        if (current == null) 
        {
            System.out.println("Node with value " + data + " not found");
            return;
        }

        // If the node to delete is the head
        if (current == head) 
        {
            head = current.next;
            if (head != null) 
            {
                head.prev = null;
            }
        } else
        {
            current.prev.next = current.next;
            if (current.next != null)
            {
                current.next.prev = current.prev;
            }
        }

        current = null;                   // Dereference the node for garbage collection
    }

    // Method to print the list from head to tail
    public void printList()
    {
        if (head == null)
        {
            System.out.println("List is empty");
            return;
        }	

        Node current = head;
        while (current != null)
        {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}

public class DoubleLinkedlist 
{
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        
        list.insertEnd(10);
        list.insertEnd(11);
        list.insertEnd(12);
        list.insertEnd(13);
        list.insertEnd(14);
        list.insertEnd(15);
        list.printList();
        list.deleteNode(12);
        list.printList();
        
        String str="Rohit";
        
        ArrayList<String> al=new ArrayList<>();
        al.contains(str);
        
    }
}
