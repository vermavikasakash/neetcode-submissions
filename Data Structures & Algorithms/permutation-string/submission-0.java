class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;
        int n = s1.length();
        int[] arr1 = new int[26];
        for (char ch : s1.toCharArray()) {
            arr1[ch - 'a']++;
        }

        int[] arr2 = new int[26];

        int l = 0;
        int j = 0;

        for (char ch : s2.toCharArray()) {
            arr2[ch - 'a']++;
            j++;
            if (j < n) continue;
            boolean match = true;

            for (int i = 0; i < 26; i++) {
                if (arr1[i] != arr2[i]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
            
            arr2[s2.charAt(l++) - 'a']--;
        }
        return false;
    }

}