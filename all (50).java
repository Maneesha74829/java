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
        if(size == capacity)
        {
            System.out.println("circular Queue is full");
        }
        else
        {
            rear=(rear+1)%capacity;
            arr[rear] = element;
            size++;
        }
    }
    int dequeue()
    {
        if(front == rear)
        {
            return -1;
        }
        else
        {
            int element=arr[front];
            front=(front+1)%capacity;
            size--;
            return element;
        }
    }
  int getfront()
    {
        if(size > 0)
        {
            return arr[front];
        }
        else{
            System.out.println("queue is empty");
            return -1;
        }
    }

    int getrear()
    {
        if(size > 0)
        {
            return arr[rear];
        }
        else{
            System.out.println("queue is empty");
            return -1;
        }
    }
}

class circular {
    public static void main(String[] args) {

        queue qu=new queue(6);
        qu.enqueue(10);
        qu.enqueue(20);
        qu.enqueue(30);
        qu.enqueue(40);
        qu.enqueue(50);
        qu.enqueue(60);
        qu.dequeue();
        qu.dequeue();
        qu.enqueue(70);

        System.out.println(qu.getrear());
        System.out.println(qu.getfront());
       
        
    }
    
}