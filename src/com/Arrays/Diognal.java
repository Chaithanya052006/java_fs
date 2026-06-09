package com.Arrays;
import java.util.*;
public class Diognal {

    static void main(String[] args) {
//        int arr[][] = {{1, 2, 3},
//                {4, 5, 6},
//                {7, 9, 8}
//        };
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                //
//                // if(i==0&&j==0||i==2&&j==0||i==0&&j==2||i==1&&j==1||i==2&&j==2)
//                if (i == j || i + j == arr.length - 1) {
//                    {
//                        System.out.print(arr[i][j] + " ");
//                    }
//                }
//            }
//
//
//        }



        //jagged array
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int[3][3];
        arr[0]=new int[3];
        arr[1] =new int[2];
        arr[2]=new int[1];
        System.out.println("entr the values");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j]=sc.nextInt();


            }
            System.out.println(Arrays.deepToString(arr));

        }

    }
}

