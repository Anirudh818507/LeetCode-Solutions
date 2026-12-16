class Solution {
    public int characterReplacement(String s, int k) {
        int maxi = 0;
        int left = 0;
        int right = 0;
        int n = s.length();
        int maxf = 0;
        int[] hash = new int[26];
        Arrays.fill(hash,0);
        while(right<n)
        {
            hash[s.charAt(right)-'A']++;
            maxf = Math.max(maxf,hash[s.charAt(right)-'A']);
            if((right-left+1)-maxf>k)
            {
                hash[s.charAt(left)-'A']--;
                maxf = 0;
                left++;
            }
            if((right-left+1)-maxf<=k)
            {
                maxi = Math.max(maxi,right-left+1);
            }
            right++;
        }
        return maxi;

    }
}