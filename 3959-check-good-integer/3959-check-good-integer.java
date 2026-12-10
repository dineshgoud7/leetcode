class Solution {
    public boolean checkGoodInteger(int n) {
        int sqsum=0;
        int sum=0;
        while(n!=0){
            int digit=n%10;
            sum+=digit;
            sqsum+=digit*digit;
            n/=10;
        }
        int res=sqsum-sum;
        if(res>=50) return true;
        return false;
    }
}