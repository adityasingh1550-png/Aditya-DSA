import java.util.*;
class Solution
{
    public int longestConsecutive(int[] nums)
    {
        int longest=0;
        int count=0;
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            set.add(nums[i]);
        }
        for(int num:set)
        {
            if(!set.contains(num-1))//checking starting point
            {
                count=1;
                int x=num;
                while(set.contains(x+1))
                {
                    count++;
                    x++;
                }
                longest=Math.max(longest,count);
            }
        }
        return longest;
    }
}