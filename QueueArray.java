
package QueueDataStructure;

public class QueueArray
{
    static  final int MAX_SIZE=30;
    int arr[];
    int front, rear;
    QueueArray()
    {
        arr=new int [MAX_SIZE];
        front=-1;
        rear=-1;
    }
    void enqueue(int val)
    {
        if (rear==MAX_SIZE-1)
        {
            throw new IndexOutOfBoundsException("Queue is full");
        }
        if (front==-1)
        {
            front++;
        }
        arr[++rear]=val;

    }
    public   int dequeue()
    {
        if (front==-1|| front>rear)
        {
            throw new IndexOutOfBoundsException("Queue is empty");
        }
        return arr[front++];
    }

    public static void main(String[] args)
    {
      QueueArray q=new QueueArray();
        q.enqueue(5);
        q.enqueue(8);
        q.enqueue(9);

        System.out.println("dequed= "+q.dequeue());
        System.out.println("dequed= "+q.dequeue());
        System.out.println("dequed= "+q.dequeue());
        System.out.println("dequed= "+q.dequeue());


    }
}
