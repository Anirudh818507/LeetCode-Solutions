class Solution {
    public int longestSubarray(int[] nums) {
        int count = 0;
        int left = 0;
        int right = 0;
        int maxi = 0;
        int n = nums.length;
        while(right<n)
        {
            int c = nums[right];
            if(c==0)
            {
                count++;
            }
            if(count>1)
            {
                if(nums[left]==0)
                {
                    count--;
                }
                left++;
            }
            if(count<=1)
            {
                maxi = Math.max(right-left+1,maxi);
            }
            right++;
        }
        return maxi-1;
    }
}