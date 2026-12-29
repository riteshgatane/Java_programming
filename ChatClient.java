import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;


class ChatClient
{
    public static void main(String A[] ) throws  Exception
    {
        System.out.println("Client application is running ");

        Socket sobj = new Socket("localhost",2100);  //given the parameter as url and port no
        
        System.out.println("Connectiion is succesful with the server ");

        PrintStream pobj = new PrintStream(sobj.getOutputStream());  /// B ,A ,Li
        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("-------------------------------------");
        System.out.println("--------Marvellous chat client-------");
        System.out.println("-------------------------------------");

        String str1 = null ; String str2 = null ;

        System.out.println("enter message for server");

        while(!(str1 = bobj2.readLine()).equals("end"))
        {
            pobj.println(str1);
            str2 = bobj1.readLine();
            System.out.println("Server Says : "+str2);
            System.out.println("Enter the message for server");


        }

        sobj.close();




    }
    
}