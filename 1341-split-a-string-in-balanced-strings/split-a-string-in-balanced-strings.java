class Solution {
    public int balancedStringSplit(String s) {
        int n = s.length();
        int sum=0;
        int count = 0;
        for (int i=0;i<n;i++){
            if(s.charAt(i)=='R'){
                sum+=1;
            }
            else{
                sum-=1;
            }
            if(sum==0){
                count+=1;
            }
        }
        return count;
    }
}