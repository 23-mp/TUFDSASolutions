class Solution {
    public int subarraysWithXorK(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();
        int xor =0;
        int ans =0;
        m.put(0,1);
        for(int i =0; i< nums.length; i++){
            xor ^= nums[i];
            ans+= m.getOrDefault(xor^k,0);
            m.put(xor,m.getOrDefault(xor,0)+1);
            
        }
        return ans;
    }
}