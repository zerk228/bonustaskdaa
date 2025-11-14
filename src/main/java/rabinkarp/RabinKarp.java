package rabinkarp;

import java.util.*;

public class RabinKarp {

    public static List<Integer> search(String text, String pattern) {
        List<Integer> result = new ArrayList<>();

        int n = text.length();
        int m = pattern.length();

        if (m > n) return result;

        int base = 257;
        int mod = 1_000_000_007;

        long patternHash = 0;
        long windowHash = 0;
        long power = 1;

        for (int i = 0; i < m - 1; i++) {
            power = (power * base) % mod;
        }

        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * base + pattern.charAt(i)) % mod;
            windowHash = (windowHash * base + text.charAt(i)) % mod;
        }

        for (int i = 0; i <= n - m; i++) {

            if (patternHash == windowHash) {
                if (text.substring(i, i + m).equals(pattern)) {
                    result.add(i);
                }
            }

            if (i < n - m) {
                windowHash = (windowHash - text.charAt(i) * power) % mod;
                if (windowHash < 0) windowHash += mod;
                windowHash = (windowHash * base + text.charAt(i + m)) % mod;
            }
        }

        return result;
    }

    public static void testExamples() {
        String shortText = "ababc";
        String shortPattern = "ab";
        System.out.println("Short: " + search(shortText, shortPattern));

        String mediumText = "aaaaabaaaabaaaaabaa";
        String mediumPattern = "aaab";
        System.out.println("Medium: " + search(mediumText, mediumPattern));

        String longText = "abcxabcdabxabcdabcdabcyabcdabcyabcdabcxabcd";
        String longPattern = "abcd";
        System.out.println("Long: " + search(longText, longPattern));
    }
}
