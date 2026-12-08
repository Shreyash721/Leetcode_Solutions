
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0,l=0;
        long min=Long.MAX_VALUE;
        int ans=0,n=nums.length;

        for(int x:nums) sum+=x;

        for(int i=0;i<n;i++){
            l+=nums[i];

            long la=l/(i+1);
            long ra=(i==n-1)?0:(sum-l)/(n-i-1);

            long diff=Math.abs(la-ra);

            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}
