class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;

        // return Arrays.stream(nums).distinct().count() != nums.length;

        // return Arrays.stream(nums).anyMatch(n -> !seen.add(n));
    }
}