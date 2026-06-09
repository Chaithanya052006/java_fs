package com.learingThreads.threads.Basics;

public class MyThreads  extends  Thread {
//    @Override
//    public void run()
//    {
//        System.out.println("my threads");
//    }

    public void run() {
        for (int i = 0; i <= 3; i++) {
            try {
                Thread.sleep(2000);
                System.out.println(i + "  i am thread");
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());

            }
        }

    }
}
