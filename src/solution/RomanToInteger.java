package solution;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {

    public int romanToIntegerSolution(String s) {
        // largest -> small, but if small before large, we subtraction

        // convert s to int by roman numeral
        // adding value of each string together
        // find value of each string or it combination
        // use 2 pointers, and get value from map
        // MCMXCIV
        int sum = 0;

        Map<String, Integer> map = Map.ofEntries(
                Map.entry("M", 1000),
                Map.entry("CM", 900),
                Map.entry("D", 500),
                Map.entry("CD", 400),
                Map.entry("C", 100),
                Map.entry("XC", 90),
                Map.entry("L", 50),
                Map.entry("XL", 40),
                Map.entry("X", 10),
                Map.entry("IX", 9),
                Map.entry("V", 5),
                Map.entry("IV", 4),
                Map.entry("I", 1));

        for (int i = 0; i < s.length(); i++) {
            if (i < s.length() - 2) {
                String subString = s.substring(i, i + 2);

                if (map.containsKey(subString)) {
                    sum += map.get(subString);
                    i++;
                } else {
                    sum += map.get(s.substring(i, i + 1));
                }
                System.out.println(sum);
                continue;
            }

            sum += map.get(s.substring(i, i + 1));

        }

        return sum;
    }

}
