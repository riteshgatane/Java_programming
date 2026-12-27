import  java.util.ArrayList ;

class ArrayListDemo
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> ();
        
        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);

        System.out.println(aobj);

        aobj.add(0,5);
        System.out.println(aobj);
        System.out.println(aobj.size());

        int index = aobj.indexOf(11);
        System.out.println("Index of 11 is:g"+index);


        aobj.clear();
        System.out.println(aobj);
        System.out.println(aobj.size());

    




    }

}