class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==1){
            return strs[0];
        }
        char base='-';
        if(!strs[0].isEmpty()){
            base=strs[0].charAt(0);
        }else{
            return "";
        }
        for(int i=1;i<strs.length;i++){
            if(strs[i].isEmpty()){
                return "";
            }
            char temp=strs[i].charAt(0);
            if(temp!=base){
                return "";
            }
        }
        String s="";
        for(int i=1;i<strs.length;i++){
            String s1=strs[i-1];
            String s2=strs[i];
            int min=Math.min(s1.length(),s2.length());
            String temp="";
            for(int j=0;j<min;j++){
                if(s1.charAt(j)==s2.charAt(j)){
                    temp+=s1.charAt(j);
                }else{
                    break;
                }
            }
            if(temp.length()<s.length() || s.isEmpty()){
                s=temp;
            }
        }
        return s;
    }
}