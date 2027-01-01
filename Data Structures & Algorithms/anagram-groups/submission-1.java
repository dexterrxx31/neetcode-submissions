class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (char ch : s.toCharArray()) count[ch - 'a']++;

            String key = Arrays.toString(count);
            mp.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(mp.values());
    }
}
