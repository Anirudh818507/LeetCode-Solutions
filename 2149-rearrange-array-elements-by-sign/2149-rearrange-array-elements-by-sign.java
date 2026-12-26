class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int a = 0;
        int b = 1;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>0)
            {
                result[a] = nums[i];
                a+=2;
            }
            else if(nums[i]<0)
            {
                result[b] = nums[i];
                b+=2;
            }
        }
        return result;
    }
}