#include<iostream>
using namespace std;
class Demo
{
    public:
     int i;
    private:
     int j;
    protected:
     int k;

    public: Demo()
    {
        i=0;
        j=0;
        k=0;
    }

    void Display()
    {
        cout<<"Value of i:"<<i<<"\n";    //ALLOWED
        cout<<"Value of j:"<<j<<"\n";    //ALLOWED
        cout<<"Value of k:"<<k<<"\n";    //ALLOWED
    }
    

};
int main()
{
    Demo dobj;
    dobj.Display();

    cout<<"Value of i:"<<dobj.i<<"\n";  //ALLOWED
    cout<<"Value of j:"<<dobj.j<<"\n";  //NOT ALLOWED
    cout<<"Value of k:"<<dobj.k<<"\n";  //NOT ALLOWED
    
    return 0;
}