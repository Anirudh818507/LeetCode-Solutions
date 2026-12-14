class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int right = 0;
        int maxi = 0;
        int k = 2;
        Map<Integer,Integer> map = new HashMap<>();
        int n = fruits.length;
        while(right<n)
        {
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            if(map.size()>k)
            {
                if(map.size()>k)
                {
                    map.put(fruits[left],map.get(fruits[left])-1);
                    if(map.get(fruits[left])==0)
                    {
                        map.remove(fruits[left]);
                    }
                    left++;
                }
            }
            if(map.size()<=k)
            {
                maxi = Math.max(right-left+1,maxi);
            }
            right++;
        }
        return maxi;
    }
}