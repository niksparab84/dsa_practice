package org.nikhil.examples.string_problems;

/**
 * https://leetcode.com/problems/odd-string-difference/description/
 */
public class OddStringDifference {

    public String oddString(String[] words) {
        String a = key(words[0]);
        String b = key(words[1]);

        if (!a.equals(b)) {
            // one of the first two is odd; the third word decides which
            return a.equals(key(words[2])) ? words[1] : words[0];
        }

        for (int i = 2; i < words.length; i++) {
            if (!key(words[i]).equals(a)) {
                return words[i];
            }
        }
        return "";   // unreachable for valid input
    }

    private String key(String word) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < word.length(); i++) {
            sb.append(word.charAt(i) - word.charAt(i - 1)).append(',');
        }
        return sb.toString();
    }
}
