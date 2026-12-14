class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] p=new int[nums.length];
        int pre=nums[0];
        for(int i=1;i<nums.length;i++){
            p[i]=pre;
            pre=pre*nums[i];
        }
        int suf=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--){
            if(i==0 && suf!=0){
                p[i]=suf;
                break;
            }
            p[i]=p[i]*suf;
            suf=suf*nums[i];
        }
        return p;
    }
}  
