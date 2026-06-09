package com.generics.learn;
import java.util.*;
public class Main {
    static void main(String[] args) {
        Content<Double> c=new Content<>();
        c.setName(8.06);
        System.out.println(c.getName());

        Content<Integer> c1=new Content<>();
        c1.setName(9);
        System.out.println(c1.getName());


        Items<String,Double,Boolean> i=new Items("Mango",50,"True");
        System.out.println(i.getName()+ " "+ i.getA()+ " "+ i.getB());
    }

}
