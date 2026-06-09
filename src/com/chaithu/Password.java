package com.chaithu;
import java.util.*;
public class Password {


        public static int checkPassword(char str[], int n)
        {
            boolean hasDigit = false;
            boolean hasUpper = false;
            if(n < 4)
            {
                return 0;
            }
            if(!Character.isLetter(str[0]))
            {
                return 0;
            }

            for(int i = 0; i < n; i++)
            {
                char ch = str[i];
                if(ch == ' ' || ch == '/')
                {
                    return 0;
                }

                if(Character.isDigit(ch))
                {
                    hasDigit = true;
                }

                if(Character.isUpperCase(ch))
                {
                    hasUpper = true;
                }
            }

            if(hasDigit && hasUpper)
            {
                return 1;
            }

            return 0;
        }

        public static void main(String[] args)
        {
            String password = "Abc1";

            char str[] = password.toCharArray();

            int result = checkPassword(str, str.length);

            System.out.println(result);
        }
    }
