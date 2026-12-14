class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> s=new HashSet<Integer>();
        for(int i=0;i<nums.length;i++){
            s.add(nums[i]);
        }
        int len=0;
        for(int n:s){
           int max=1;
           if(!s.contains(n-1)){
            while(s.contains(n+1)){
                max++;
                n=n+1;
            }
           }
           len=Math.max(len,max);
        }
        return len;
    }
}
