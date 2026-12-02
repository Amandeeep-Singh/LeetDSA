class Solution {
    public int maximizeSum(int[] nums, int k) {
        int max=nums[0];
        for(int n:nums){
            max=Math.max(max,n);
        }
        int sum=(k*(2*max+(k-1)*1))/2;
        return sum;
    }
}