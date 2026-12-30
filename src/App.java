import java.util.Stack;

import solution.ReverseWords;

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println(ReverseWords.reserveWordsSolution("the   sky is  blue"));

    }

    // https://leetcode.com/problems/longest-common-prefix/
    public String longestCommonPrefix(String[] strs) {
        // ["flower","flow","flight"] - fl
        // find common prefix
        if (strs == null || strs.length < 1)
            return "";
        String first = strs[0];

        // run through each char
        for (int i = 0; i < first.length(); i++) {
            // char c = flower[i]
            char c = first.charAt(i);
            // compare char at i index of every string
            for (int j = 1; j < strs.length; j++) {
                String curr = strs[j];
                // char is different or i == max length of str we return sub from 0 to i
                if (i == curr.length() || c != curr.charAt(i))
                    return first.substring(0, i);
            }

        }

        return first;
    }

    // https://leetcode.com/problems/valid-parentheses/
    public boolean isValidParenthese(String s) {
        char[] arr = s.toCharArray();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            char c = arr[i];
            // if char is open, we push into stack
            // char belong to "([{"
            System.out.println(c);
            if ("([{".contains(Character.toString(c))) {
                stack.push(c);
            } else {
                if (stack.isEmpty())
                    return false;
                char same = stack.pop();

                if (c == ')' && same != '(') {
                    return false;
                }

                if (c == '}' && same != '{') {
                    return false;
                }

                if (c == ']' && same != '[') {
                    return false;
                }
            }
            System.out.println(stack.toString());
        }

        return stack.isEmpty();
    }

}
