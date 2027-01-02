class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            char ch = s.charAt(i);
            if(Character.isDigit(ch))
            {
                int a = ch-'0';
                list.add(a);
            }
        }
        if (list.size() < 2) {
    return -1;
}
        int maxi = list.get(0);
        int smax = Integer.MIN_VALUE;
        int b = list.size();
        for(int i=1;i<b;i++)
        {
            if(list.get(i)>maxi)
            {
                smax = maxi;
                maxi = list.get(i);
            }
            else if(list.get(i)>smax && list.get(i)<maxi)
            {
                smax = list.get(i);
            }
        }
        return (smax==Integer.MIN_VALUE)?-1:smax;

    }
}