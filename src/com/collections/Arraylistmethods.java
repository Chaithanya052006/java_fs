package com.collections;

import java.util.ArrayList;
import java.util.Arrays;

public class Arraylistmethods {
    static void main(String[] args) {
        ArrayList <String> list=new ArrayList<>();
        list.add("Godavari");
        list.add("nuvvu naku nachhav");
        list.add("aanand");
        list.add("Anaganaga");
        list.add("love today");
        System.out.println(list);



        list.remove(2);
        System.out.println(list);
        System.out.println(list.set(2,"hello"));
        System.out.println(list);
        System.out.println(list.contains("love today"));


        for(String s:list)
        {
            System.out.println(s);
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));

        }
        String[] arr = list.toArray(new String[0]);
        System.out.println(Arrays.toString(arr));





    }
}
