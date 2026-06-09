package com.oops;

public class Basicdump {
    public int a;
    public int b;
    public Basicdump(int a,int b)
    {
        this.a=a;
        this.b=b;
    }
    public void  add()
    {
        System.out.println(this.a+this.b);
    }


static void main() {
        Basicdump b=new Basicdump(10,20);
        b.add();
}

}
