class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       int n=nums.length;
       HashMap<Integer,Integer> m=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        m.put(nums[i],m.getOrDefault(nums[i],0)+1);
       }
       int a[]=new int[k];
       List<Set<Integer>> l=new ArrayList<>();
       for(int i=0;i<=n;i++){
        l.add(new HashSet<>());
       }
       for(int i=0;i<nums.length;i++){
          l.get(m.get(nums[i])).add(nums[i]);
       }
       List<Integer> z=new ArrayList<>();
      while(k!=0 &&n!=0){
        Set<Integer> s=l.get(n);
        for(int q:s){
            if(k==0){
                return z.stream().mapToInt(Integer::intValue).toArray();
            }
            z.add(q);
            k--;
        }
        n--;
       }
      return z.stream().mapToInt(Integer::intValue).toArray();
    }
}
