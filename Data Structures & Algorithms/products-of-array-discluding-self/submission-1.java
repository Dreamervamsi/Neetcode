class Solution {
    public int[] productExceptSelf(int[] a) {
        int pre[] = new int[a.length];
        int suff[] = new int[a.length];
        pre[0] = 1;
        suff[a.length-1] = 1;
        for(int i=1;i<a.length;i++)
        {
            pre[i] = pre[i-1]*a[i-1];
        }

        for(int i=a.length-2;i>=0;i--)
        {
            suff[i] = suff[i+1]*a[i+1];
        }
        for(int i=0;i<a.length;i++)
        {
            a[i] = pre[i]*suff[i];
        }
        return a;
    }
}  
