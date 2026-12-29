import java.io.*;
import java.net.*;   ///server socket


class ChatServer
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Server application is running ");

        ServerSocket ssobj = new ServerSocket(2100);  ///shutter open 
        System.out.println("Server is waiting for port at 2100");

        Socket sobj = ssobj.accept();   ///request accept 
        System.out.println("Client request get accepted succesfully");
            /////
        PrintStream pobj = new PrintStream(sobj.getOutputStream());  ///sobj madhi socket
        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));   //kaan
        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));  ///keyboard

        System.out.println("-------------------------------------");
        System.out.println("--------Marvellous chat server-------");
        System.out.println("-------------------------------------");

        String str1 = null ;
        String str2 = null ;

        while((str1 = bobj1.readLine()) != null)
        {
            System.out.println("Client says:" +str1);
            System.out.println("Enter mesage for client:");
            str2 = bobj2.readLine(); ///keyboard

            pobj.println(str2);

           
        }
    sobj.close();
    ssobj.close();


    }
    

}