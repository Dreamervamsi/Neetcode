class Solution {

    public String encode(List<String> strs) {
        StringBuilder s = new StringBuilder();
        for(String st: strs)
        {
            st+="₹";
            s.append(st);
        }
        return s.toString();
    }
    public List<String> decode(String str) {
        List<String> lt = new ArrayList<>();
        StringBuilder s=new StringBuilder();
        int r=0;
        while(r<str.length())
        {
            char ch = str.charAt(r);
            if(ch=='₹'){
                lt.add(s.toString());
                s.setLength(0);
            }else{
                s.append(ch);
            }
            r++;
        }
        return lt;
    }
}
