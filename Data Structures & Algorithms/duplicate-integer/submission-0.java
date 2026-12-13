class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> ht = new HashSet<>();
        for(int i:nums)
        {
            if(ht.contains(i))
            {
                return true;
            }
            ht.add(i);
        }
        return false;
    }
}