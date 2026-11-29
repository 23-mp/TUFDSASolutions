class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length ==0) return 0;

        Set<Integer> numSet = new HashSet<>();
        for( int num : nums)
            numSet.add(num);
        int longestStreak = 0;
        for( int num: nums){
            if(!numSet.contains(num-1)){
                int currNum = num;
                int currStreak = 1;
        
                while(numSet.contains(currNum+1)){
                    currNum++;
                    currStreak++;
                }
            
            longestStreak = Math.max(currStreak, longestStreak);
            }
        }
        return longestStreak;
    }
}