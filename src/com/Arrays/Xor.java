package com.Arrays;

public class Xor {
        public static void main(String[] args) {
            String str="1c0c1c1A0B1";
            int res=op(str);
            System.out.print(res);
        }
        public static  int op(String str)
        {

            int res=str.charAt(0)-'0';
            for(int i=1;i<str.length();i+=2)
            {
                int value=str.charAt(i+1)-'0';
                char ch=str.charAt(i);
                if(ch== 'A')
                {
                    res=res&value;
                }
                if(ch=='B')
                {
                    res=res|value;
                }
                if(ch=='c')
                {
                    res=res^value;
                }
            }
            return res;

        }
    }

