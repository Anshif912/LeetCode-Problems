class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int operations = 0;
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = nums[n - 1 - i];

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n / 2; i++) {
            int a = find(map, nums[i]); 
            int b = find(map, arr[i]);  

            if (a != b) {
                operations++;
                map.put(a, b); 
            }
        }
        return operations;
    }

    private int find(Map<Integer, Integer> map, int x) {
        if (!map.containsKey(x)) return x;
        int root = find(map, map.get(x));
        map.put(x, root);
        return root;
    }
}
