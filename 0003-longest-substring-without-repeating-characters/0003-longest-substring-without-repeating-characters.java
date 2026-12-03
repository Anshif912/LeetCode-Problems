class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        char[] st=s.toCharArray();

        HashMap<Character,Integer> map=new HashMap<>();
        int right;
        int c=0;

        for(right=0;right<s.length();right++){
            if(map.containsKey(s.charAt(right))){
                int value=map.get(s.charAt(right));
                left=Math.max(left,value+1);   
            }
            map.put(s.charAt(right),right);
            c=Math.max(c,right-left+1);
        }

        return c;

        
    }
}