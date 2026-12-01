class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            max=Math.max(max,piles[i]);
        }
        int min=1;
        int res=-1;
        while(min<=max){
            int mid=(min+max)/2;
            int sum=0;
            for(int i=0;i<piles.length;i++){
                sum += Math.ceil((double) piles[i] / mid);

            }
            if(sum<=h){
                res=mid;
                max=mid-1;
            }
            if(sum>h){
                min=mid+1;
            }
            
        }
        return res;
    }
}