class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // n-> 10^4
        long min = 1, max = 0;
        for(int pile : piles) max = Math.max(max, pile);

        long low = min, high = max, ans = 0;

        while(low <= high){
            long mid = low + (high-low)/2;
            long k = bs(mid, piles);

            // koko took more hours -> she should eat fast/more
            if(k > h){
                low = mid+1;
            }
            // koko finished early -> valid ans + she can try to eat even slowly
            else{
                high = mid-1;
                ans = mid;
            }
        }
        return (int)ans;
    }

    public long bs(long mid, int piles[]){
        long taken = 0;
        for(int pile : piles){
            long curr = pile;
            taken += (long)Math.ceil((double)curr / mid);
        }
        return taken;
    }
}