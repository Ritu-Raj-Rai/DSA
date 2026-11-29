class Solution {
    public int mostFrequentEven(int[] nums) {
     int max=0;
     int ans=Integer.MAX_VALUE;
     HashMap<Integer,Integer>freq=new HashMap<>();
        for(int i =0;i<nums.length;i++){
       if(nums[i]%2==0){
        freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
       }
        }
        for(int i=0;i<nums.length;i++){
             if(nums[i]%2==0){ 
            max=Math.max(max,freq.get(nums[i]));
        }
        }
        for(int i =0;i<nums.length;i++){
            if((nums[i]%2==0)&&(freq.get(nums[i])==max)){
                ans=Math.min(ans,nums[i]);
            }
        }
        if(ans==Integer.MAX_VALUE) return -1;
    
    return ans;}
}