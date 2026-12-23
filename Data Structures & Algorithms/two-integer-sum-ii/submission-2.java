class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int a=0;
        int b=0;
        int l=0, r= numbers.length-1;
        while(l<r)
        {
            int sum = numbers[l] + numbers[r];
            if(sum>target)
            {
                r--;
            }else if(sum<target)
            {
                l++;
            }else{
                a=l+1;
                b=r+1;
                break;
            }
        }
        return new int[]{a,b};
    }
}
