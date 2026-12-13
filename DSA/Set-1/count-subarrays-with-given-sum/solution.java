class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();
        int s = 0, c=0;
        m.put(0,1);
        for(int x: nums){
            s+=x;
            c+=m.getOrDefault(s-k,0);
                m.put(s, m.getOrDefault(s,0)+1);
        }
        return c;
    }
}