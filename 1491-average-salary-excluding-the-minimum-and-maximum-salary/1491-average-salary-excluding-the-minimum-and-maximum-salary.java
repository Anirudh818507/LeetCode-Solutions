class Solution {
    public double average(int[] salary) {
        double result = 0.0;
        double sum = 0.0;
        int n = salary.length;
        double maxi = salary[0];
        double mini = salary[0]; 
        for(int i=0;i<n;i++)
        {
            if((double)salary[i]>maxi)
            {
                maxi = (double)salary[i];
            }
            if((double)salary[i]<mini)
            {
                mini = (double)salary[i];
            }
            sum+=salary[i];
        }
        double ans = (double) maxi+mini;
        result = (sum-ans)/(n-2);
        return result;
    }
}