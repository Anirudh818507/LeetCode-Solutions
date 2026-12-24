class Solution {
    public int numWaterBottles(int n, int numExchange) {
        int result = n;
        while(n>=numExchange)
        {
            int a = n/numExchange;
            int b = n%numExchange;
            result += a;
            n = a+b;

        }
        return result;

    }
}