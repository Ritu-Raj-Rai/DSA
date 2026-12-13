class Solution {
    public long maxProduct(int[] nums) {
        int firstI=-1;
        int secondI=-1;
for (int i = 0;i<nums.length; i++) {
    int absVal = Math.abs(nums[i]);
    if (firstI==-1 ||absVal> Math.abs(nums[firstI])) {
        secondI = firstI;
        firstI = i;
    } else if (secondI==-1||absVal>Math.abs(nums[secondI])) {
        secondI = i;
    }
}
int a = Math.abs(nums[firstI]);
int b = Math.abs(nums[secondI]);
return (long) a*b*100000L;
    }
}