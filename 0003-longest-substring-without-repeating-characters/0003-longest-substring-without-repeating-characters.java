class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set=new HashSet<>();
        int index=0;
        int max=0;
        for(int i=0;i<s.length();i++){
           
           while(set.contains(s.charAt(i))){
            set.remove(s.charAt(index));
            index++;
           }
           set.add(s.charAt(i));
           max=Math.max(max,i-index+1);
        }
        return max;
    }
}