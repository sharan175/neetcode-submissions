class Solution {

    public String encode(List<String> strs) {
           String t="";
           for(String s:strs){
            if(s==""){
                s="&&";
            }
            t=t+"@@"+s;
           }
           return t;
    }

    public List<String> decode(String str) {
          String s[]=str.split("@@");
          for(int i=0;i<s.length;i++){
            if(s[i].equals("&&")){
                s[i]="";
            }
          }
          List<String> l=new ArrayList<>();
          for(String st:s){
            l.add(st);
          }
          l.remove(0);
          return l;
    }
}
