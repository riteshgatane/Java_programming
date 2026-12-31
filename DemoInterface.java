interface Circle
{
    ///CHARACTERISTICS 
    Float PI =3.14f ;   // public sstatic final 
}


class DemoInterface
{
    public static void main (String A[])
    {
        System.out.println(Circle.PI);
        Circle.PI =7.12f;    //ERROR DUE TO FINAL 
    }
}