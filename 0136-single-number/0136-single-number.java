class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> seen=new HashSet<>();
        if(nums.length<=1){
            return nums[0];
        }
        int p=0;
        for(int i:nums){
            p^=i;
        }

        return p;
        
    }
}