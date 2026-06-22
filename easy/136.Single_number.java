class Solution {
    public int singleNumber(int[] nums) {
        for(int i=0;i<nums.length;i++)
        {
            int c=0;
            for(int j=0;j<nums.length;j++)
            {
                if(i!=j && nums[i]!=nums[j])
                {
                  c++;
                }
            }
            if(c==nums.length-1)
            {
                return nums[i];
            }
        }
        return 0;
    }
}