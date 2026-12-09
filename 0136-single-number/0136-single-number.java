class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        if(nums.length<=1){
            return nums[0];
        }
        int p=0;
        for(int i:nums){
            if(set.contains(i)){
                set.remove(i);
            }
            else{
                set.add(i);
            }
        }


        for(int i:set){
            return i;
        }

        return -1;
        
    }
}