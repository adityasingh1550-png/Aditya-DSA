class Solution {
     int m=(int)Math.pow(10,9)+7;
    public int countGoodNumbers(long n) {
        return (int)((long)findpower(5,(n+1)/2)*findpower(4,n/2)%m);
        
    }
    int findpower(long a,long b)
    {
        if(b==0)
        return 1;
        long half=findpower(a,b/2);
        long result=(half*half)%m;
        if(b%2==1)
        result=(result*a)%m;
        return (int)result;
    }

}