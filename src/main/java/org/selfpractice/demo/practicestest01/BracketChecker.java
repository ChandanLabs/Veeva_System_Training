package org.selfpractice.demo.practicestest01;

import java.util.Stack;

public class BracketChecker {
    static int count = 0;
    static void main() {
//        String str1 = "{[()}]";
        String str2 = "{{}]";
        boolean ans = BracketValidInvalid(str2);
        System.out.println(ans);
        if (ans) {
            depthOfBracket(str2);
        }
    }
    //Task-1 >> print valid or invalid
    static boolean BracketValidInvalid(String str) {
        Stack<Character> st = new Stack<>();

        for (char c : str.toCharArray()) {
            if (c == '(' ||
                c == '{' ||
                c == '[' ) {
                st.push(c);
                count++;
            }

            else if ( st.isEmpty() ||
                c == ')' && st.peek() != '(' ||
                c == '}' && st.peek() != '{' ||
                c == ']' && st.peek() != '[') {
                return  false;
            }
            else{
                st.pop();
            }
        }
        return st.isEmpty();
    }

    // Task-2 >>
    static void depthOfBracket(String str) {
        boolean result = BracketValidInvalid(str);
        System.out.println(result);
        System.out.println(count);
    }

    // Task-3 >> 0 - Based index of the first error


}
