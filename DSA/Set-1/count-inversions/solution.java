class Solution {
    public long numberOfInversions(int[] nums) {
        return mergeSort(nums, 0,nums.length-1);
    }
    static long mergeSort(int[] nums, int l, int r){
        long ans = 0;
        if(l>=r) return 0;
        int m =l +(r-l)/2;
        ans+= mergeSort(nums,l,m);
        ans+= mergeSort(nums, m+1,r);
        ans+= merge(nums,l,m,r);
        return ans;
    }
    static long merge(int[] nums, int l, int m, int r){
        int[] temp = new int[r-l+1];
        int i=l,j=m+1,k=0;
        long ans=0;
        while(i<=m && j<=r){
            if(nums[i]<=nums[j]){
                temp[k++] = nums[i++];
            } else{
                temp[k++] = nums[j++];
                ans += (m-i+1);
            }
        }
        while(i<=m){
            temp[k++]=nums[i++];
        }
        while(j<=r){
            temp[k++]= nums[j++];
        }
        for(int p =0; p<temp.length;p++){
            nums[l+p] = temp[p];
        }
        return ans;
    }
}