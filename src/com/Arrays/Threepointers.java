package com.Arrays;

public class Threepointers {
    static void main(String[] args) {
        int a1[]={1,2,3,4,5,6};
        int a2[]={2,4,6,8};
        int a3[]={2,3,6,9};
        int x=0,y=0,z=0;
        while(x<a1.length&&y<a2.length&&z<a3.length)
        {
            if(a1[x]==a2[y]&&a2[y]==a3[z])
            {
                System.out.println(a1[x]+" ");
                x++;
                y++;
                z++;
            }
            else if(a1[x]<a2[y])
            {
                x++;
            }
            else if(a2[y]<a3[z])
            {
                y++;
            }
            else
            {
                z++;
            }
        }
    }
}