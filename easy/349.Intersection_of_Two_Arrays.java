class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[]n=new int[nums1.length+nums2.length];
        int k=0;
        for(int i=0;i<nums2.length;i++)
        {
            if(nums1.contains(nums2[i]))
            {
                if(!n.contains(nums2[i]))
                {
                    n[k++]=nums2[i];
                }
            }
        }
        return n;
    }
}