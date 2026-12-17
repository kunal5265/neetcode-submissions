class Solution 
{
    public int removeDuplicates(int[] nums) 
    {
        int i,k=1;
        if(nums.length==0)
        return 0;
        for( i=1;i<nums.length;i++)
        {
            
            if(nums[i]==nums[i-1])
             continue;
             else
             {
             k++;
             nums[k-1]=nums[i];
            }
        }
        
        
        return k;
    }
   }