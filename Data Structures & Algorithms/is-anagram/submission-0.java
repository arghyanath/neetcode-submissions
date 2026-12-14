class Solution {
    public boolean isAnagram(String s, String t) {
        int[] letters = new int[128];
        int[] v = new int[128];
        for (int i = 0; i < s.length(); i++) {
            letters[s.charAt(i) - '0']++;
        }
        for (int i = 0; i < t.length(); i++) {
            if(letters[t.charAt(i) - '0'] > 0) {
                letters[t.charAt(i) - '0']--;
            }
            else {
                letters[t.charAt(i) - '0']++;
            }
        }
        for (int i = 0; i < letters.length; i++) {
            if(letters[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
