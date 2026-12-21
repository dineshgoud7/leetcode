class Solution {
    public String sortVowels(String s) {
        List<Character> list=new ArrayList<>();

        for(char ch:s.toCharArray()){
            if("aeiouAEIOU".contains(ch+"")){
                list.add(ch);
            }
        }
        int index=0;
        Collections.sort(list);
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<s.length();i++){
            if("aeiouAEIOU".contains(s.charAt(i)+"")){
                sb.setCharAt(i,list.get(index));
                index++;
            }
        }
        return sb.toString();
    }
}