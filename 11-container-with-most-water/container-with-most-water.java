class Solution {
    public int maxArea(int[] height) {
        int max=0,a=0,left=0,right=height.length-1;
      while(left<right){
            int c=Math.min(height[left],height[right]);
            a=c*(right-left);
                   max=Math.max(max,a);
       if(height[left]<height[right])
        left++;
        else
        right--;
        }
        return max;
    }
}