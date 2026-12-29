
///user defined package

import PPA.Infosystems;
import PPA.LB.Pune;
import PPA.Marvellous;


class Client
{
    public static void main(String A[])
{
    Marvellous mobj = new Marvellous();
    Infosystems iobj = new Infosystems();
    Pune pobj = new Pune();

    System.out.println("inside the  client main");


    mobj.fun();
    iobj.gun();
    pobj.sun();
}


}