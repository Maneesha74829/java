class BankAccount
{
    private int bal;
    public void setData(int x)
    {
        if(x>=0)
        {
            bal=x;
        }
        else
        {
            System.out.println("Invalid input : ");
            
        }
    }
    public int getData()
    {
        return bal;
    }
}
class demo
{
    public static void main(String[] args)
    {
        BankAccount ba=new BankAccount();
        ba.setData(-100000);
        System.out.println(ba.getData());
    }
}