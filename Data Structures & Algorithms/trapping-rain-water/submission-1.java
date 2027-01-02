class Solution {
    public int trap(int[] height) {
        int l = 0 ;
        int r = height.length - 1;

        int lm = 0;
        int rm = 0;
        int w = 0 ;

        while (l <= r){
            if(lm <= rm){
                lm = Math.max(lm, height[l]);
                w += lm - height[l];
                l++;
            }
            else{
                rm = Math.max(rm, height[r]);
                w += rm - height[r];
                r--;
            }
        }
        return w;
    }
}
