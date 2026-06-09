package com.Arrays;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;

public class Thief {
    static void main(String[] args) {
        ArrayList<Integer> l=new ArrayList<>();
        int a[]={5,4,3,8,5,1,0,2,8};
        for(int i=0;i<a.length;i++)
        {
            l.add(a[i]);

        }

        for(int i=0;i<a.length;i++) {
            if (i % 2 != 0) {
               l.add(a[i]);
            }
        }
        for(int i=0;i<a.length;i++)
        {
            if(i%2==0)
            {
               l.add(a[i]);
            }
        }
        System.out.println(l);
    }
}
