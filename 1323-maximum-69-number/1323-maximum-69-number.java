class Solution {
    public int maximum69Number (int num) {
        int maxi = num;
        String a = String.valueOf(num);
        for(int i=0;i<a.length();i++)
        {
            if(a.charAt(i)=='6')
            {
                StringBuilder sb = new StringBuilder(a);
                sb.setCharAt(i,'9');
                int copy = Integer.parseInt(sb.toString());
                maxi = Math.max(copy,maxi);
            }
        }
        return maxi;
        
        
    }
}