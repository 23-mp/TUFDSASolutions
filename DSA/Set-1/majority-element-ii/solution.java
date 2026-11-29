class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int n = nums.length;
        int threshold = n/3;
        int c1 =0, c2=0;
        int cnt1 = 0, cnt2 = 0;

        for(int num : nums){
            if(cnt1 == 0 && c2!= num){
                c1 = num;
                cnt1 = 1;
            }
            else if(cnt2 == 0 && c1!= num){
                c2 = num;
                cnt2 = 1;
            }
            else if(num == c1){
                cnt1++;
            }
            else if(num == c2){
                cnt2++;
            }
            else{
                cnt1--;
                cnt2--;
            }

        }

        cnt1=0;
        cnt2=0;
        for(int num : nums){
            if(num == c1){
                cnt1++;
            }
            else if(num == c2){
                cnt2++;
            }
        }

        List<Integer> result = new ArrayList<>();
        if(cnt1 > threshold){
            result.add(c1);
        }
        if(cnt2 > threshold){
            result.add(c2);
        }
        return result;
        }
}