class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i < n;i++  ){
max = Math.max(max,piles[i]);
        }

        int left = 1;
        int right = max;

        while(left < right){
            int mid = left + (right - left)/2;
            if(calculatedTime(piles,mid,h)){
right = mid;
            }
            else{
                left = mid + 1;
            }
        }
        return left;
    }
    private boolean calculatedTime(int[] piles,int value,int target){
        int time = 0;
        for(int i = 0;i<piles.length;i++){
            if(value>0){
time =  time + (int)Math.ceil((piles[i]+value -1)/value);
if(time>target){
    return false;
}
            }
        }
          return true;
        
    }
}
