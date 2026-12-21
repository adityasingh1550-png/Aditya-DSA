class Solution {
    public double myPow(double x, int n) {
        double ans=helper(x,(long)n);
        return ans;
        
    }
    double helper(double x,long n)
    {
        if(n==0)
        return 1;
        if(n<0)
        return 1.0/helper(x,(-1)*n);
        if(n%2==0)
        return helper(x*x,n/2);
        return x*helper(x*x,(n-1)/2);
    }
}