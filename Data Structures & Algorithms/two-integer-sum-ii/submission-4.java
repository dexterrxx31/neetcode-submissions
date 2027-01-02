class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = numbers.length - 1;
        while(i<j){
            int l = numbers[i];
            int r = numbers[j];
            if(l+r == target) return new int[]{i+1, j+1};
            if(l+r > target)j--;
            else i++;
        }
        return new int[]{};
    }
}
