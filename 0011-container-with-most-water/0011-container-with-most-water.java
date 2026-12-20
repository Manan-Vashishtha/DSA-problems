class Solution {
    public int maxArea(int[] height) {
        int l = 0;
        int r = height.length-1;
        int maxH = 0;
        while(l<r){
            if(height[l]<height[r]){
                maxH = Math.max(maxH, (r-l)*height[l]);
                l++;
            }else{
                maxH = Math.max(maxH, (r-l)*height[r]);
                r--;
            }
        }
        return maxH;
    }
}