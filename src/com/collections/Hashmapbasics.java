package com.collections;

import java.util.HashMap;
import java.util.*;

public class Hashmapbasics {
    static void main(String[] args) {
        HashMap<String,Integer>map=new HashMap<>();

        map.put("h1",1);
        map.put("h2",2);
        map.put("h3",4);
        map.put("h4",1);

//        for(String key:map.keySet())
//        {
//            System.out.println(key + ":"+map.get(key));
//        }

        for(Map.Entry<String,Integer>entry:map.entrySet())
        {
            System.out.println(entry.getKey()+":"+entry.getValue());

        }
        System.out.println(map.putIfAbsent("h0",100));
        for(Map.Entry<String,Integer>entry:map.entrySet())
        {
            System.out.println(entry.getKey()+":"+entry.getValue());

        }
        System.out.println(map.putIfAbsent("h0",100));




    }
}
