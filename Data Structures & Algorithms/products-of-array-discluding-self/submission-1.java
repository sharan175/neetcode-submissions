class Solution {
    public int[] productExceptSelf(int[] nums) {
        int t=1;
        int z=0;
        int pos=1;
        int[] p=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
             z++;
             pos=i;
            }
            else{
              t=t*nums[i];  
            }
        }
        if(z>1){
            return p;
        }
        if(z==1){
            p[pos]=t;
            return p;
        }
        for(int i=0;i<nums.length;i++){
            p[i]=t/nums[i];
        }
        return p;
    }
}  
