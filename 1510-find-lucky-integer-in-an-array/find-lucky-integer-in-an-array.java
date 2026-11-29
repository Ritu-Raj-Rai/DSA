class Solution {
    public int findLucky(int[] arr) {
     HashMap<Integer,Integer>map=new HashMap<>();
     int max=Integer.MIN_VALUE;
     for(int i =0;i<arr.length;i++){
        map.put(arr[i],map.getOrDefault(arr[i],0)+1);
     }   
for(int i =0;i<arr.length;i++){
    if(arr[i]==map.get(arr[i])){
        max=Math.max(arr[i],max);
    }
}
if(max==Integer.MIN_VALUE)
return -1;
return max;
    }
}