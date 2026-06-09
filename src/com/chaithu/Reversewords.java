package com.chaithu;

public class Reversewords {
    static void main(String[] args) {
        String s = "hello chaithu welcome ";
        String words[] = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);

            if (i != 0) {
                sb.append(" ");
            }
        }
            System.out.println(sb);



    }
}
