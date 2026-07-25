class queue
{
    int[] arr;
    int front;
    int rear;
    int size;
    int capacity;

    queue(int capacity)
    {
        this.capacity=capacity;
        this.arr=new int[capacity];
        this.front =0;
        this.rear=-1;
        this.size=0;
    }
    void enqueue(int element)
    {
        if(rear == capacity - 1)
        {
            System.out.println("Queue is full");
        }
        else
        {
            rear++;
            arr[rear] = element;
            size++;
        }
    }
    int dequeue()
    {
        if(front >rear)
        {
            return -1;
        }
        else
        {
            int element=arr[front];
            front++;
            return element;
        }
    }
}
class queue1{
    public static void main(String[]args)
    {
        queue qu=new queue(3);
        qu.enqueue(10);
        System.out.println(qu.dequeue());
    }
}