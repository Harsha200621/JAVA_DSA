package DAY2;

import java.util.*;

public class SlidingWindowString {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int left = 0, maxlen = 0;
        Set<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            maxlen = Math.max(maxlen, right - left + 1);
        }
        System.out.println("maxlength is :" + maxlen);

    }
}
