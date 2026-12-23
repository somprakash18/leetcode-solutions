class Solution {
    public int[] singleNumber(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            ans=ans^nums[i];
        }
       int bit=ans &(-ans);
       int n1=0;
       int n2=0;
       for(int n:nums){
        if((n&bit)==0){
            n1=n1^n;

        }
        else{
            n2=n2^n;
        }
       }
       return new int[]{n1,n2};
    }
}