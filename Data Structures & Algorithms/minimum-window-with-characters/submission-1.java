class Solution {
    public String minWindow(String s, String t) {

          if (s.length() < t.length()) {
            return "";
        }

        int[] freq = new int[128];

        // Store the frequency of characters in t
        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0;
        int required = t.length();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            // If this character is required
            if (freq[current] > 0) {
                required--;
            }

            freq[current]--;

            // All required characters are found
            while (required == 0) {

                // Update minimum window
                int windowLength = right - left + 1;

                if (windowLength < minLength) {
                    minLength = windowLength;
                    start = left;
                }

                // Remove left character
                char leftChar = s.charAt(left);

                freq[leftChar]++;

                // If frequency becomes positive,
                // we are missing a required character
                if (freq[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
        
    }
}
