class Solution {
    public int minimumRateToEatBananas(int[] nums, int h) {
   int low=1;
        int high=0; int ans=0;

    for(int num:nums)
        {
            high=Math.max(high,num);
        }
        while(low<=high)
            {
                int mid=low+(high-low)/2;
            
        int sum=0;
        for(int i=0; i<nums.length; i++)
            {
                sum+=nums[i]/mid;
                if(nums[i]%mid!=0)
                {
                    sum++;
                }
            }
                if(sum<=h)
                {
                    ans=mid;
                    high=mid-1;
                    
                }
                else 
                {
                    low=mid+1;
                }
            }
        return ans;
    }
}