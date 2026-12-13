class Solution {
    public int maxArea(int[] height) {
     int max=0;
     int r=height.length-1;
     int l=0;
     int water=0;
     while (l<r){
        if(height[l]<=height[r]) {
            water=Math.min(height[l],height[r])*(r-l);
            l++;
        } else {
            water=Math.min(height[l],height[r])*(r-l);
            r--;
        }
        max=Math.max(max,water);
     }
     return max;   
    }
}