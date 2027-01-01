class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> seen = new HashSet<>();
        return Arrays.stream(nums).distinct().count() != nums.length;
        // anyMatch(n -> !seen.add(n));
    }
}