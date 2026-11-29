package org.nikhil.examples.string_problems;

import java.util.StringTokenizer;

/**
 * https://leetcode.com/problems/reverse-words-in-a-string/description/
 * Given an input string s, reverse the order of the words.
 * A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.
 * Return a string of the words in reverse order concatenated by a single space.
 * Note that s may contain leading or trailing spaces or multiple spaces between two words. The returned string
 * should only have a single space separating the words. Do not include any extra spaces.
 * Example 1: Input:
 * String s = "the sky is blue";
 * Output: "blue is sky the"
 * Example 2: Input:
 * String s = "  hello world  ";
 * Output: "world hello"
 * Explanation: Your reversed string should not contain leading or trailing spaces.
 * Example 3: Input:
 * String s = "a good   example";
 * Output: "example good a"
 * Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.
 */
public class ReverseWordsInString {

    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i != 0) {
                reversed.append(" ");
            }
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        String input = "  hello world  ";
        String output = reverseWords(input);
        System.out.println("Reversed words: \"" + output + "\"");
    }

    //reverse words in a string using two pointers
    public static String reverseWordsTwoPointers(String s) {
        StringBuilder result = new StringBuilder();
        int end = s.length() - 1;

        while (end >= 0) {
            while (end >= 0 && s.charAt(end) == ' ') {
                end--;
            }
            if (end < 0) break;

            int start = end;
            while (start >= 0 && s.charAt(start) != ' ') {
                start--;
            }

            result.append(s, start + 1, end + 1).append(" ");
            end = start - 1;
        }

        return result.toString().trim();
    }

    //Reverse words using string tokenizer
    public static String reverseWordsStringTokenizer(String s) {
        StringTokenizer tokenizer = new StringTokenizer(s);
        StringBuilder reversed = new StringBuilder();
        while (tokenizer.hasMoreTokens()) {
            reversed.insert(0, tokenizer.nextToken() + " ");
        }
        return reversed.toString().trim();
    }
}
