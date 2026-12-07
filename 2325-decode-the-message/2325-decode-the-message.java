class Solution {
    public String decodeMessage(String key, String message) {
        key=key.replace(" ","");
        Set<Character> set=new LinkedHashSet<>();
        StringBuilder sb=new StringBuilder();
        for(char ch:key.toCharArray()){
            if(!set.contains(ch)){
                set.add(ch);
                sb.append(ch);
            }
        }

        String res="";
        String coded="abcdefghijklmnopqrstuvwxyz";
        for(char ch:message.toCharArray()){
            if(ch==' '){
                res+=" ";
                continue;
            }
            int i=sb.toString().indexOf(ch);
            res+=coded.charAt(i);
        }
        return res; 
    }
}