import  java.util.ArrayList ;
import java.util.Iterator;

class ArrayListDemoIterate
{
    public static void main(String A[])
    {
        ArrayList <Float> aobj = new ArrayList <Float> ();

        aobj.add(90.65f);
        aobj.add(89.50f);
        aobj.add(66.23f);
        aobj.add(90.75f);

        Iterator iobj = aobj.iterator();

        while(iobj.hasNext())
        {
            System.out.println(iobj.next());
        }

        System.out.println(aobj);

        

    }

}