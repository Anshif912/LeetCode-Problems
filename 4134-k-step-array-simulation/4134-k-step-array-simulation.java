class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;

        while(k>0){
            int[] updated=new int[n];
            for(int i=0;i<n;i++){
                updated[i]=nums[i];
            }
            for(int i=0;i<n;i++){
                if(i>0 && nums[i] >nums[i-1]){
                    updated[i]+=1;
                }if(i<n-1 && nums[i]<=nums[i+1]){
                    updated[i]-=1;
                }

            }
            nums=updated;
            k--;
        }
        return nums;


        
    }
}