class Solution {
    
    public Map<Character, Integer> freq(String s) {
        Map<Character, Integer> mp = new HashMap<>();
        for (char ch : s.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }
        return mp;
    }

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        Map<Character, Integer> mp_1 = freq(s);
        Map<Character, Integer> mp_2 = freq(t);

        return mp_1.equals(mp_2);
        // int[] count = new int[26];

        // for (int i = 0; i < s.length(); i++) {
        //     count[s.charAt(i) - 'a']++;
        //     count[t.charAt(i) - 'a']--;
        // }

        // for (int c : count)
        //     if (c != 0)
        //         return false;

        // return true;
    }
}
