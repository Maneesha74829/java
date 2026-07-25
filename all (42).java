class Node
{
    int data;
    Node next;
    
    Node(int data)
    {
        this.data=data;
        this.next =null;
    }
}
class LinkedList{
    Node head;
    void printLinkedList()
    {
        Node curr =head;
        while(curr!=null){
            System.out.print(curr.data + " ");
            curr =curr.next;
        }
    }
    void add(int e)
    {
        Node temp=new Node(e);
        if(head== null)
        {
            head=temp;
        }
        else
        {
            Node curr =head;
            while(curr.next !=null)
            {
                curr=curr.next;
            }
            curr.next=temp;
        }
    }
    void addfirst(int e)
    {
        Node temp =new Node(e);
        if(head==null)
        {
            head=temp;
        }
        else
        {
            temp.next = head;
            head =temp;
        }
    }
    void removeLast()
    {
       if(head==null)
       {
          
       }
       else if(head.next !=null)
       {
           Node curr=head;
           while(curr.next.next!=null)
           {
               curr=curr.next;
           }
           curr.next=null;
       }
    }
}

class InternalError{
    public static void main(String []args)
    {
        LinkedList ll= new LinkedList();
        ll.add(10);
        ll.add(20);
        ll.add(30);
        
       
        ll.removeLast();
        ll.printLinkedList();
    }
}