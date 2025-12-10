public class Queue {
    Node first;
    Node last;
    int size;

    Queue() {
        first = null;
        last = null;
        size = 0;
    }

    //Adding
    public void add(int num) {
        Node newnode = new Node(num);
        if(last == null) {
            first = newnode;
            last  = newnode;
            size++;
        }
        else {
            last.next = newnode;
            last = newnode;
            size++;
        }
    }

    //Removing
    public int remove() {
        if(first == null) {
             throw new RuntimeException("Queue is empty");
        }
        else {
            int val = first.data;
            first = first.next;
            size--;
            return val;
        }
    }

    //Front of the queue
    public int peek() {
        if(first == null) {
             throw new RuntimeException("Queue is empty");
        }
        else {
            return first.data;
        }
    }

    //Empty
    public boolean isEmpty() {
        if(first == null) {
            return true;
        }
        return false;
    }

    //Size
    public int size() {
        return size;
    }

    //Searching
    public boolean contains(int num) {
        Node temp = first;

        while(temp != null) {
            if(temp.data == num) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
}
