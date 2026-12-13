class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       int n=nums.length;
       HashMap<Integer,Integer> m=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        m.put(nums[i],m.getOrDefault(nums[i],0)+1);
       }
       List<Set<Integer>> l=new ArrayList<>();
       for(int i=0;i<=n;i++){
        l.add(new HashSet<>());
       }
       for(int i=0;i<nums.length;i++){
          l.get(m.get(nums[i])).add(nums[i]);
       }
       List<Integer> z=new ArrayList<>();
      for(int i = nums.length; i >= 1 && k > 0; i--){
    for(int q : l.get(i)){
        z.add(q);
        k--;

        if(k == 0) break;
    }
}
      return z.stream().mapToInt(Integer::intValue).toArray();
    }
}
