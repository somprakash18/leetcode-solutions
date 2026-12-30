class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int ws=n-k;
        int total=0;
        for(int i=0;i<n;i++){
          total+=cardPoints[i];
        }
        if(ws==0){
            return total;
        }
        int w=0;
        for(int i=0;i<ws;i++){
            w+=cardPoints[i];
        }
        int ms=w;
        for(int i=ws;i<n;i++){
            w+=cardPoints[i];
            w-=cardPoints[i-ws];
            ms=Math.min(ms,w);
        }
        return total-ms;
    }
}