package com.chaithu;

public class Buy {
    static void main(String[] args) {

        System.out.println(profit(new int[]{100,180,200,260,310,40,535,650}));



    }
    public static int profit(int arr[])
    {
        int buy=arr[0];
        int p=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<buy)
            {
                p+=arr[i-1]-buy;
                if(i!=arr.length-1)
                {
                    buy=arr[i];
                }
            }
            if(i==arr.length-1)
            {
                p+=arr[i]-buy;
            }
        }
        return p;

    }

}
