class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start =1 ; 
        int end = max(piles);

        while(start <= end){
            int mid = (start + end) /2;
            long mhr = hourTOeat(piles , piles.length , mid);
            if(mhr > h){
                start = mid +1;
            }
            else{
                end = mid -1;
            }
        }
        return start ;
        
    }

    public long hourTOeat(int[] piles , int n , int k){
        long t=0;
        for(int i =0 ; i< n ; i++){
            t = t + piles[i]/k;
            if(piles[i] % k !=0){
                t=t+1;
            }
        }
        return t;
    }

    public int max(int[] piles){
        int max =0 ;
        for(int i=0 ; i< piles.length ; i++){
            if(piles[i] > max){
                max = piles[i];
            }
        }
        return max;
    }
}
