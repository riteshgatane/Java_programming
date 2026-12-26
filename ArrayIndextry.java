import  java.util.* ;      ////incomplete no op

class ArrayIndex
{
    public static void main(String A[] )
    {
        Scanner sobj = new Scanner(System.in) ;
        int Arr[] = {11,21,51,101,111} ;

        System.out.println("Enter the index of array:");
        int Index = sobj.nextInt();

        try
        {
            System.out.println("Indside the try ");
        }
        catch
        {

        }

        System.out.println("Enter at  that index value of array:"+Arr[Index]);
        
        System.out.println("End of application");
        

        
    }

}