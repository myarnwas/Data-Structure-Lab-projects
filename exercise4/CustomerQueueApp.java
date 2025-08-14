import java.util.Scanner;

class Node {
    int customerId;
    String customerName;
    Node next;

    public Node(int id, String name) {
        this.customerId = id;
        this.customerName = name;
        this.next = null;
    }
}

class Queue {
    private Node front, rear;

    public Queue() {
        front = rear = null;
    }

    // Insert (Push) into queue
    public void enqueue(int id, String name) {
        Node newNode = new Node(id, name);
        if (rear == null) {
            front = rear = newNode;
            System.out.println("Customer added to the queue.");
            return;
        }
        rear.next = newNode;
        rear = newNode;
        System.out.println("Customer added to the queue.");
    }

    // Remove (Pop) from queue
    public void dequeue() {
        if (front == null) {
            System.out.println("Queue is empty. Nothing to remove.");
            return;
        }
        System.out.println("Removed Customer: ID = " + front.customerId +
                           ", Name = " + front.customerName);
        front = front.next;
        if (front == null) {
            rear = null;
        }
    }

    // Peek front element
    public void peek() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Front Customer: ID = " + front.customerId +
                           ", Name = " + front.customerName);
    }

    // Display all customers
    public void display() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = front;
        System.out.println("Customers in Queue:");
        while (temp != null) {
            System.out.println("ID: " + temp.customerId + ", Name: " + temp.customerName);
            temp = temp.next;
        }
    }
}

public class CustomerQueueApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue queue = new Queue();
        int choice;

        while (true) {
            System.out.println("\nMENU OPTIONS");
            System.out.println("1. Pop/Remove");
            System.out.println("2. Push/Insert");
            System.out.println("3. Peek");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    queue.dequeue();
                    queue.display();
                    break;
                case 2:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    queue.enqueue(id, name);
                    queue.display();
                    break;
                case 3:
                    queue.peek();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
