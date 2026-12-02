class Solution {
    public int firstMissingPositive(int[] nums) {
        if(minfn(nums)!=1)return 1;
        int n=nums.length;
        int j=0;
        while(j<n){
            int c=nums[j]-1;
            if(nums[j] >= 1 && nums[j] <= n && nums[j]!=nums[c]){
                int t=nums[j];
                nums[j]=nums[c];
                nums[c]=t;
            }
            else{
                j++;
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]!=i+1){
                return i+1;
            }
        }
        return n+1;
    }
    int minfn(int[] nums){
        int min=Integer.MAX_VALUE,max=1;
        for(int n:nums){
            if(n>0){
                min=Math.min(min,n);
            }
        }
        return min;
    }
}