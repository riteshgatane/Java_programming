interface Circle
{
    ///CHARACTERISTICS public sstatic final 
    float PI =3.14f ;   // public sstatic final 

    //Behaviours   (By default it is abstract static final)
    float Area(float radius);
    float Circumference(float radius);

}

class Marvellous implements Circle
{
    //ERROR due to missing body of Area and circumference
    public float Area(float radius)
    {
        return Circle.PI*radius*radius;
    }
    public float Circumference(float radius)
    { return 2*Circle.PI*radius;

    }

}



class DemoInterfaceMethodX
{
    public static void main (String A[])
    {
        ///Circle cobj = new Circle();   ----   NOT ALLOWED BECUSE IT IS INTERFACE ANS IT IS ABSTRACT
        Marvellous mobj = new Marvellous(); 
        float Ret= 0.0f ;
        Ret = mobj.Area(10.5f);
        System.out.println("Area is :"+Ret);

        Ret = mobj.Circumference(10.5f);
        System.out.println("Circumference is :"+Ret);

        
    }
}