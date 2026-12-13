class Solution {
    public boolean isAnagram(String s, String t) {
        Hashtable<Character,Integer> ht = new Hashtable<>();
        for(char i: s.toCharArray())
        {
            ht.put(i,ht.getOrDefault(i,0)+1);
        }
        for(char i:t.toCharArray())
        {
            if(ht.containsKey(i))
            {
                ht.put(i,ht.get(i)-1);
            }else{
                return false;
            }
        }
        for(char i:ht.keySet())
        {
            if(ht.get(i)!=0)
            {
                return false;
            }
        }
        return true;
    }
}
