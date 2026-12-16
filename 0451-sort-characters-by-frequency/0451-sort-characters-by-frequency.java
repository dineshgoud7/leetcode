class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        StringBuilder sb=new StringBuilder();
        while(!map.isEmpty()){
            int max=Collections.max(map.values());
            char ch='-';
            for(Map.Entry<Character,Integer> entry:map.entrySet()){
                if(entry.getValue()==max){
                    ch=entry.getKey();
                    while(max!=0){
                        sb.append(ch);
                        max--;
                    }
                }
            }
            map.remove(ch);
        }
        return sb.toString();
    }
}