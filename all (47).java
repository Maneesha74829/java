import java.util.ArrayList;
class Node{
     int data;
     Node next;
     public Node(int data){
         this.data = data;
         this.next=null;
     }
}
class Stack
{
    Node top;
    public Stack()
    {
        this.top=null;
    }
    public void push(int element)
    {
        Node temp =new Node(element);
        temp.next=top;
        top=temp;
    }
    public int pop() throws StackunderFlowException
    {
        if(top == null)
        {
            throw new StackunderFlowException();
        }
    int ele =top.data;
    top=top.next;
    return ele;
    }
}
class StackunderFlowException extends Exception{
    public StackunderFlowException(){
        super("no element");
    }
}
class Stackimp{
    ArrayList<Integer>al;
    int top;
    public Stackimp()
    {
        this.al=new  ArrayList<Integer>();
        this.top=-1;
    }
    void push(int element)
    {
        this.al.add(element);
    }
    int pop() throws StackunderFlowException{
        
        if(this.al.size()==0){
            throw new StackunderFlowException();
        }
        
        int LastIndex=this.al.size()-1;
        int t=(Integer)(this.al.get(LastIndex));
        this.al.remove(LastIndex);
        return t;
    }
}
class linkedstack  {
    public static void main(String[] args) throws StackunderFlowException {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        System.out.println(st.pop());
        
    }
}

