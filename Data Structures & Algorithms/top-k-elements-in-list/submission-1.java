class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Hashtable<Integer,Integer> ht = new Hashtable<>();
        for(int i:nums)
        {
            ht.put(i,ht.getOrDefault(i,0)+1);
        }
        ArrayList<Integer> c = new ArrayList<>(ht.keySet());
        c.sort((x, y) -> ht.get(y) - ht.get(x));
        int arr[] = new int[k];
        for(int i=0;i<k;i++)
        {
            arr[i] = c.get(i);
        }
        return arr;
    }
}
