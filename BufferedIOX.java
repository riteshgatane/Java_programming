import java.io.* ;    ///incomplete

class BufferedIOX
{
    public static void main (String A[]) throws IOException
    {
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter your name");
        String name = bobj.readLine();     //checked Exception 

        System.out.println("Hello Bro  "+name);

    }

}