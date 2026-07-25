import java.util.*;

class StackunderFlowException extends Exception{
    public StackunderFlowException(){
        super("no element");
    }
}
class CStack {

    char[] arr;
    int top;
    int size;

    CStack() {
        arr = new char[100];
        top = -1;
        size = 0;
    }

    void push(char ch) {
        top = top + 1;
        arr[top] = ch;
        size = size + 1;
    }

    char pop() throws StackunderFlowException {

        if (size == 0) {
            throw new StackunderFlowException();
        }

        char value = arr[top];
        top = top - 1;
        size = size - 1;

        return value;
    }

    char peek() throws StackunderFlowException {

        if (size == 0) {
            throw new StackunderFlowException();
        }

        return arr[top];
    }

    int getSize() {
        return size;
    }

    boolean isEmpty() {
        return size == 0;
    }
}


class infixstack {

    private  static String convert(String s) throws StackunderFlowException
    {
        CStack stack= new CStack();
        String res="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(Character.isLetter(ch))
            {
                res=res+ch;
            }
            else if(ch=='(')
            {

                stack.push(ch);
            }else if(ch==')')
            {
                while(stack.size >0 && stack.peek() !='(')
                {
                    char temp=stack.pop();
                    res=res+temp;
                }
                stack.pop();
            }
            else
            {
                if(stack.size > 0 && prec(ch) > prec(stack.peek()))
                {
                    stack.push(ch);
                }
                else{

                    while(stack.size > 0 && prec(ch) <= prec(stack.peek()))
                    {
                        char temp=stack.pop();
                        res=res+temp;
                    }
                    stack.push(ch);

                }
            }

        }
        while(stack.size>0)
        {
            char temp=stack.pop();
            res=res+temp;
        }
        return res;
    }


    private static int prec(char ch)
    {
        if(ch=='^')
        {
            return 3;
        }
        else if(ch == '*'|| ch=='/')
        {
            return 2;
        }
        else if(ch == '+'|| ch=='-')
        {
            return 1;
        }
        return 0;
    }
    public static void main(String[] args) throws StackunderFlowException {
        Scanner scan = new Scanner(System.in);
        String s=scan.nextLine();
        String postfix=convert(s);
        System.out.println(postfix);
    }
    
}