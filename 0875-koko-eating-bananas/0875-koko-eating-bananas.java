class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min=1,max=0;
        for(int pile:piles){
            max=Math.max(pile,max);
        }
        while(min<max){
            int mid=min+(max-min)/2;
            if(can(piles,h,mid))
            max=mid;
            else
            min=mid+1;
        }
        return min;
    }
    private boolean can(int[] piles,int h,int speed){
        int hours=0;
        for(int pile:piles){
            hours+=(int)Math.ceil((double)pile/speed);
        }
        return hours<=h;
    }
}