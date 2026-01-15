package JavaPackage;
class SingleLinkedlist 
{
    Node head;                                   // head of list

    static class Node                            // Node class
    {
        int data;
        Node next;

        Node(int data)                           // Constructor to create a new node
        {
            this.data = data;
            this.next = null;
        }
    }

    public void create(int data)                  // Method to add a new node at the end
    {
        Node newNode = new Node(data);
        if (head == null) 
        {
            head = newNode;
            return;
        }

        Node last = head;
        while (last.next != null) 
        {
            last = last.next;
        }

        last.next = newNode;
    }

    public void printList()                       // Method to print the linked list
    {
        Node current = head;
        while (current != null) 
        {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) 
    {
    	SingleLinkedlist list = new SingleLinkedlist();
        list.create(2);
        list.create(4);
        list.create(6);
        list.create(8);
        list.create(10);
        list.printList();  
      
        // Add new node.
        list.create(12);
        list.printList();
        
    }

}
