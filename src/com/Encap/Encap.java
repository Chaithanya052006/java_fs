package com.Encap;



public class Encap {
    static void main(String[] args) {
        Acss1 a=new Acss1();
        a.printl();

    }
}
class Accss
{
    public  int a=10;
    private int b=20;
    protected int c=40;
    int d=60;

    public int getB()
    {
        return  b;

    }
    public void setB(int b)
    {
        this.b=b;
    }

}
class Acss1 extends  Accss
{
    void printl()
    {
        System.out.println(a);
        System.out.println(getB());
        System.out.println(c);
        System.out.println(d);

    }
}
