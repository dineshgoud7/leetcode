class Solution {
    public int maxProduct(String[] words) {
        int max=0;
        for(int i=0;i<words.length;i++){
            HashSet<Character> set=new HashSet<>();

            int temp=0;
            for(char ch:words[i].toCharArray()){
                set.add(ch);
            }
            for(int j=i+1;j<words.length;j++){
                
                boolean flag=true;

                for(char ch:words[j].toCharArray()){
                    if(set.contains(ch)){
                        flag=false;
                        break;
                    }
                }

                if(flag){
                    temp=words[i].length()*words[j].length();
                    if(temp>max){
                        max=temp;
                    }
                }
            }
        }
        return max;
    }
}