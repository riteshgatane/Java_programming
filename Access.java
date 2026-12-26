class Demo 
{
    public int i;
    private int j;
    protected int k;

    public Demo()
    {
        i=0;
        j=0;
        k=0;
    }

    public void Display()
    {
        System.out.println("Value of i:"+i);    //ALLOWED
        System.out.println("Value of j:"+j);    //ALLOWED
        System.out.println("Value of k:"+k);    //ALLOWED
    }
}
class Access
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();

        dobj.Display();
        System.out.println("Value of i:"+dobj.i);    //ALLOWED
        System.out.println("Value of j:"+dobj.j);    //ALLOWED
        System.out.println("Value of k:"+dobj.k);    //???????
        
    }
}