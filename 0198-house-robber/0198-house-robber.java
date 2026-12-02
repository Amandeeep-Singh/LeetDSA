class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int ans=maxfn(nums,n);
        return ans;
    }
    int maxfn(int[] nums,int n){
        int p1=nums[0],p2=0;
        int t=0,nt=0;
        for(int i=1;i<n;i++){
            t=nums[i];
            if(i>1)t+=p2;
            nt=p1;
            int c=Math.max(t,nt);
            p2=p1;p1=c;
        }
        return p1;
    }
}