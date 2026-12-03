class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        HashMap<Integer, Integer> lastIndex = new HashMap<>();
        int[] ps = new int[nums.length + 1];
        int left = 0;
        int maxSum = 0;

        for (int right = 0; right < nums.length; right++) {
            ps[right + 1] = ps[right] + nums[right];

            if (lastIndex.containsKey(nums[right])) {
                left = Math.max(left, lastIndex.get(nums[right]) + 1);
            }

            lastIndex.put(nums[right], right);
            int currentSum = ps[right + 1] - ps[left];
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}