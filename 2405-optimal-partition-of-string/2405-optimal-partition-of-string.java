class Solution {
    public int partitionString(String s) {
        Set<Character> set=new HashSet<>();

        int left=0;
        int count=0;
        for(int i=0;i<s.length();i++){
            if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
            }else{
                set.clear();
                i--;
                count++;
            }
        }
        return count+1;
    }
}