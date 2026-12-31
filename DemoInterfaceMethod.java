interface Circle
{
    ///CHARACTERISTICS public sstatic final 
    Float PI =3.14f ;   // public sstatic final 

    //Behaviours   (By default it is abstract static final)
    float Area(float radius);
    float Circumference(float radius);

}

class Marvellous implements Circle
{
    //ERROR due to missing body of Area and circumference

}



class DemoInterfaceMethod
{
    public static void main (String A[])
    {
        Marvellous mobj = new Marvellous(); 
        
    }
}