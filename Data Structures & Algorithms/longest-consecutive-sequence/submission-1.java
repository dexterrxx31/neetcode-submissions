class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        
        Set<Integer> st = new HashSet<>();
        
        for(int i: nums) st.add(i);

        int longest = 0;

        for(int num : st){

            if(!st.contains(num - 1)){
                int currentNum = num;
                int currentStreak = 1;

                while(st.contains(currentNum + 1)){
                    currentNum++;
                    currentStreak++;
                }

                longest = Math.max(longest, currentStreak);
            }
        }

        return longest;
    }
}
