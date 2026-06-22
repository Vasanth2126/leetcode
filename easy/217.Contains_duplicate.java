class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> l=new HashSet<>();
        for(int n:nums)
        {
            if(l.contains(n))
            {
                return true;
            }
            l.add(n);
        } 
        return false;
    }
}