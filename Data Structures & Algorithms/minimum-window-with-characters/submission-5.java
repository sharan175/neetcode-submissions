class Solution {
    public String minWindow(String s, String t) {
        int max=Integer.MAX_VALUE;
        int num=-9;
        int a[]=new int[126];
        int b[]=new int[126];
        for(int i=0;i<t.length();i++){
            a[t.charAt(i)]++;
        }
        int j=0;
        for(int i=0;i<s.length();i++){
            b[s.charAt(i)]++;
            if(sub(a,b)){
               while(sub(a,b)){
                b[s.charAt(j)]--;
                j++;
               }
               if(max>i-(j-1)+1){
                   num=j-1;
               max=Math.min(max,i-(j-1)+1);
               }
            }
        }
        if(num==-9) return "";
        return s.substring(num,num+max);
    }
    public boolean sub(int a[],int[] b){
        for(int i=0;i<126;i++){
            if(a[i]!=0){
                if(a[i]>b[i]){
                    return false;
                }
            }
        }
        return true;
    }
}
