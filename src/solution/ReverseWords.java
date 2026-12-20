package solution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseWords {

    public static String reserveWordsSolution(String s) {
        List<String> arr = new ArrayList<>(Arrays.asList(s.split(" ")));

        arr.stream().map(e -> e.trim());

        Collections.reverse(arr);

        return String.join(" ", arr);
    }

}
