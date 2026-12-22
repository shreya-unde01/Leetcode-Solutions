class Solution {
    public int missingNumber(int[] nums) 
    {   int n=nums.length;
        int expectedSum=n*(n+1)/2;
        int resultSum=0;

        for(int i=0;i<n;i++)
        {
            resultSum+=nums[i];
        }
        return expectedSum-resultSum;
        
    }
}