import java.util.ArrayList;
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
    int pop(){
        int LastIndex=this.al.size()-1;
        int t=(Integer)(this.al.get(LastIndex));
        this.al.remove(LastIndex);
        return t;
    }
}
public class Main {
    public static void main(String[] args) {
        Stackimp st = new Stackimp();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st.pop());
    }
}