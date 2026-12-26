class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list=new ArrayList<>();
        if(p.length()>s.length()) return list;
        char[] ans=p.toCharArray();
        Arrays.sort(ans);
        String ansstr=new String(ans);
        for(int i=0;i<=s.length()-p.length();i++){
            String str=s.substring(i,i+p.length());
            char[] temp=str.toCharArray();
            Arrays.sort(temp);
            String res=new String(temp);
            if(res.equals(ansstr)){
                list.add(i);
            }
        }
        return list;
    }
}