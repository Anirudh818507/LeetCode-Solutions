class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] result = new int[101];
        for(int bulb:bulbs)
        {
            result[bulb]^=1;
        }
        List<Integer> answer  = new ArrayList<>();
        for(int i=1;i<=100;i++)
        {
            if(result[i]==1)
            {
                answer.add(i);
            }
        }
        return answer;

    }
}