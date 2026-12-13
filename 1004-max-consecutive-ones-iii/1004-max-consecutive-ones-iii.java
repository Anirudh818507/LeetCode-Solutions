class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int left = 0;
        int right = 0;
        int zeros = 0;
        int maxi = 0;
        while(right<n)
        {
            int a = nums[right];
            if(a==0)
            {
                zeros++;
            }
            while(zeros>k)
            {
                int c = nums[left];
                if(c==0)
                {
                    zeros--;
                }
                left++;
            }
            if(zeros<=k)
            {
                int len = right-left+1;
                maxi = Math.max(len,maxi);
            }
            right++;
        }
        return maxi;
    }
}