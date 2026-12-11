class Solution {
    public int maxArea(int[] height) {
        int max=0,a=0,left=0,right=height.length-1;
      while(left<right){
            a=Math.min(height[left],height[right])*(right-left);
                   max=Math.max(max,a);
       if(height[left]<height[right])
        left++;
        else
        right--;
        }
        return max;
    }
}