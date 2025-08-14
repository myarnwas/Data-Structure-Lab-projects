class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class ex_3_SingleLinkedList {
    Node head;

    // 1. Add item at end
    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Display all items
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Remove first occurrence of a value
    public void remove(int value) {
        if (head == null) return;

        if (head.data == value) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    // Sum of all items
    public int sum() {
        int total = 0;
        Node temp = head;
        while (temp != null) {
            total += temp.data;
            temp = temp.next;
        }
        return total;
    }

    // 2. Delete entire list
    public void deleteList() {
        head = null; // Java GC will clean up
    }

    // 3. Count occurrences of an item
    public int countOccurrences(int value) {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            if (temp.data == value) {
                count++;
            }
            temp = temp.next;
        }
        return count;
    }

    // 4. Check if two lists are identical
    public static boolean areIdentical(ex_3_SingleLinkedList list1, ex_3_SingleLinkedList list2) {
        Node a = list1.head;
        Node b = list2.head;

        while (a != null && b != null) {
            if (a.data != b.data) {
                return false;
            }
            a = a.next;
            b = b.next;
        }
        // Both must reach null at the same time
        return (a == null && b == null);
    }

    // 5. Remove duplicates
    public void removeDuplicates() {
        Node current = head;
        while (current != null) {
            Node runner = current;
            while (runner.next != null) {
                if (runner.next.data == current.data) {
                    runner.next = runner.next.next;
                } else {
                    runner = runner.next;
                }
            }
            current = current.next;
        }
    }
    public static void main(String[] args) {
        ex_3_SingleLinkedList list = new ex_3_SingleLinkedList();

        // Add at least 4 items
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20); // duplicate for testing

        System.out.println("Initial list:");
        list.display();

        // Remove one item
        list.remove(30);
        System.out.println("After removing 30:");
        list.display();

        // Display sum
        System.out.println("Sum of items: " + list.sum());

        // Count occurrences of 20
        System.out.println("Occurrences of 20: " + list.countOccurrences(20));

        // Remove duplicates
        list.removeDuplicates();
        System.out.println("After removing duplicates:");
        list.display();

        // Check identical lists
        ex_3_SingleLinkedList list2 = new ex_3_SingleLinkedList();
        list2.add(10);
        list2.add(20);
        System.out.println("Are list and list2 identical? " + ex_3_SingleLinkedList.areIdentical(list, list2));

        // Delete list
        list.deleteList();
        System.out.println("List after deletion:");
        list.display();
    }
}