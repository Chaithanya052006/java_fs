package com.learingThreads.threads.Basics;
import com.learingThreads.threads.Basics.MyThreads;
public class Main {
    static void main(String[] args) throws InterruptedException {
      System.out.println("creating threads");
        MyThreads t=new MyThreads();
//        System.out.println(t.getState());
//        t.start();
//        System.out.println(t.getState());


        t.start();
        {
            for (int i = 0; i <=2; i++) {
                t.join();
                System.out.println(i);

            }
        }






    }

}
