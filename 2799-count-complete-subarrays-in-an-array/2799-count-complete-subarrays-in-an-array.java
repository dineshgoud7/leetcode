class Solution {
    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> set =new HashSet<>();
        for(int n:nums){
            set.add(n);
        }

        int count=0;
        int left=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            while(map.size()==set.size()){
                count+=nums.length-i;
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left])==0){
                    map.remove(nums[left]);
                }
                left++;
            }
        }
        return count;
    }
}