class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> result = new ArrayList<>();
        long answer = 1;
        result.add((int)answer);
        for(int i=1;i<=rowIndex;i++)
        {
            answer = answer*(rowIndex-i+1);
            answer = answer/(i);
            result.add((int)answer);

        }
        return result;
    }
}