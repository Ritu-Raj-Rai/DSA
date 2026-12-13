class Solution {
    public long maxProduct(int[] nums) {
       int first = Integer.MIN_VALUE;
int second = Integer.MIN_VALUE;
for (int i=0;i<nums.length;i++) {
    int absVal = Math.abs(nums[i]);
    if (absVal > first) {
        second = first;
        first = absVal;
    } 
    else if (absVal > second) {
        second = absVal;
    }
}
return (long) first*second*100000L;
    }
}