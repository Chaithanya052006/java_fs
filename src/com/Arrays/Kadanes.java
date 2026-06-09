package com.Arrays;

public class Kadanes {
    static void main(String[] args) {
        int a[]={2,-5,1,7,-3,4,-6};
        int cs=0;
        int ms=0;
        for(int i=0;i<a.length;i++)
        {
           // cs=Math.max(a[i],a[i]+cs);
           // ms=Math.max(cs,ms);
            cs+=a[i];
            if(cs>ms)
            {
                ms=Math.max(cs,ms);
            }
            if(cs<0)
            {
                cs=0;
            }


        }
        System.out.println(ms);
    }
}
