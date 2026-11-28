class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>>l=new HashSet<>();
        Arrays.sort(nums);
        for(int i =0;i<nums.length-2;i++){
            int left=i+1;
            int right=nums.length-1;
            while(left<right){
                  List<Integer>l2=new ArrayList<>();
                int sum=nums[left]+nums[right]+nums[i];
              if(sum==0){
             l2.add(nums[left]);
             l2.add(nums[right]);
             l2.add(nums[i]);
left++;
right--;         
l.add(l2);       }
              else if(sum>0){
            right--;
              }
              else{
                left++;
              }
            }
        }
    return new ArrayList<>(l);
    }
}