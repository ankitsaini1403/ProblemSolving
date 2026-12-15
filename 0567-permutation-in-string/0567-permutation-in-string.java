class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int freq[] = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        int count = s1.length();
        int start = 0;

        for (int end = 0; end < s2.length(); end++) {

            if (freq[s2.charAt(end) - 'a'] > 0) {
                count--;
            }

            freq[s2.charAt(end) - 'a']--;

            while (end - start + 1 > s1.length()) {

                if (freq[s2.charAt(start) - 'a'] >= 0) {
                    count++;
                }

                freq[s2.charAt(start) - 'a']++;
                start++;
            }

            if (count == 0) {
                return true;
            }
        }

        return false;
    }
}