class Solution {
    public int firstUniqChar(String s) {
        HashMap <Character,Integer> map=new HashMap<>();
    for(int i =0;i<s.length();i++){
        char a=s.charAt(i);
        map.put(a,map.getOrDefault(a,0)+1);
    }
    boolean t=false;
    char b=' ';
    for(int i =0;i<s.length();i++){
        char a=s.charAt(i);
        if(map.get(a)==1){
            b=a;
            break;
        }
    }
    for(int i =0;i<s.length();i++){
        if(s.charAt(i)==(b)){
return i;
        }
    }
return -1;
    }
}