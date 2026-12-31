class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int a = edges[0][0];
        int b = edges[0][1];
        int flag =0;
        for (int i=0; i<n; i++){
            if(a!=edges[i][0] && a!=edges[i][1]){
                flag = 1;
            }
        }
        if (flag==0){
            return a;
        }
        else{
            return b;
        }
        
    }
}