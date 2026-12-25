class Solution {
    public String sortSentence(String s) {
        StringBuilder sb=new StringBuilder();
        String[] arr=s.split(" ");
        String[] ans=s.split(" ");
        Arrays.sort(arr);
        int index=0;
        
        while(index<arr.length){
            int temp=Integer.parseInt(arr[index].charAt(arr[index].length()-1)+"");
            temp=temp-1;
            ans[temp]=arr[index];
            index++;
        }
        for(int i=0;i<ans.length;i++){
            sb.append(ans[i]);
            sb.deleteCharAt(sb.length()-1);
            if(i!=ans.length-1){
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}