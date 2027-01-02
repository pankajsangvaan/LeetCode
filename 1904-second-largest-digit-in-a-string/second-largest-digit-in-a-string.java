class Solution {
    public int secondHighest(String s) {
        int l = -1;
        int sl = -1;
        int n = s.length();

        for(int i=0;i<n;i++){
            int c = s.charAt(i)-'0';
            if(0<=c && c<=9 ){
                if(c>l){
                    sl=l;
                    l=c;
                }
                if(c>sl && c<l){
                    sl=c;
                }
            }
        }
        return sl;
        
    }
}