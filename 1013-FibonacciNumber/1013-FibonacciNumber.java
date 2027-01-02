// Last updated: 1/2/2027, 8:24:38 PM
class Solution {
    public int fib(int n) {

        if(n == 0)
            return 0;
        if(n == 1)
            return 1;

            int ans1 = fib(n-1);
            int ans2 = fib(n-2);

            return ans1 + ans2;
         
    
        
    }
}