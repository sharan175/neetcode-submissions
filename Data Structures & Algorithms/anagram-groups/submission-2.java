class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> m=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String a=strs[i];
            char[] c=a.toCharArray();
            Arrays.sort(c);
            String b=new String(c);
            if(m.containsKey(b)){
                m.get(b).add(a);
            }
            else{
                m.put(b,new ArrayList<>());
                m.get(b).add(a);
            }
        }
        List<List<String>> s=new ArrayList<>();
        for(List<String> k:m.values()){
           s.add(k);
        }
        return s;
    }
}
