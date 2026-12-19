class Solution {
    public int characterReplacement(String s, int k) {
        int a[]=new int[126];
        int i=0;
        int size=1;
        a[s.charAt(i)]++;
        for(int j=1;j<s.length();j++){
            a[s.charAt(j)]++;
            while(((j-i+1)-max(a))>k){
                a[s.charAt(i)]--;
                i++;
            }
            size=Math.max(size,(j-i)+1);
        }
        return size;
    }
    public int max(int[] a){
        int m=0;
        for(int i=0;i<a.length;i++){
            m=Math.max(a[i],m);
        }
        return m;
    }
}
