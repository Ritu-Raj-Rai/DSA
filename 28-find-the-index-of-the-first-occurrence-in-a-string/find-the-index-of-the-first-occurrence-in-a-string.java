class Solution {
    public int strStr(String haystack, String needle) {
    boolean ans = haystack.contains(needle);
    if(ans==false){
        return -1;
    }
    return haystack.indexOf(needle);
    }
}