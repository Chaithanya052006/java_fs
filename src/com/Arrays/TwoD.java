package com.Arrays;

import java.sql.SQLOutput;
import java.util.*;
public class TwoD {
    static void main(String[] args) {
        int arr[][]= {{1, 2, 3},
                {4, 5, 6},
                {7, 9, 8}
        };
        System.out.println(arr[0][1]);
        System.out.println(Arrays.toString(arr[0]));
        System.out.println(Arrays.deepToString(arr));

        for(int i=0;i<arr.length;i++) {
            int sum = 0;
            if(i==0||i==arr.length-1)
            {
            for (int j = 0; j < arr[i].length; j++) {
               //sum += arr[i][j];
               // if(i==0||i==arr.length-1)
                //{
                   System.out.print(arr[i][j]+ " ");
                   //(Arrays.toString(arr[i]));
                }
                System.out.println(" ");
            }


           // System.out.println(sum);
        }


    }
}
