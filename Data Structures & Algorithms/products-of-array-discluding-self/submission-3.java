class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] p=new int[nums.length];
        int pre=1;
        for(int i=0;i<nums.length;i++){
            p[i]=pre;
            pre=pre*nums[i];
        }
        int suf=1;
        for(int i=nums.length-1;i>=0;i--){
            p[i]=p[i]*suf;
            suf=suf*nums[i];
        }
        return p;
    }
}  
