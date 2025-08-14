package QueueDataStructure;

public class QueueLinkedList
{
    class Node
    {
        int data;
        Node next;

        Node(int val)
        {
            data = val;
            next = null;
        }
    }

    Node front, rear;

    QueueLinkedList()
    {
        front = null;
        rear = null;
    }

    void enqueue(int val)
    {
        Node newnode = new Node(val);
        if (front == null)
        {
            front = newnode;
            rear = newnode;
        } else
        {
            rear.next = newnode;
            rear = newnode;
        }
    }

    public int dequeue()
    {
        if (front == null)
        {
            throw new IndexOutOfBoundsException("Queue is empty");
        }
        int temp = front.data;
        front = front.next;
        if (front == null)
        {
            rear = null;
        }
        return temp;
    }
    public boolean isEmpty()
    {
        return front==null;
    }

    public int elementAtFront()
    {
        if (front == null)
            throw new IndexOutOfBoundsException("Queue is Empty");
        return front.data;
    }

    public static void main(String[] args)
    {
        QueueLinkedList ql = new QueueLinkedList();
        ql.enqueue(23);
        ql.enqueue(33);
        ql.enqueue(56);

        System.out.println(ql.dequeue());
        System.out.println(ql.dequeue());
        System.out.println(ql.dequeue());
    }
}
