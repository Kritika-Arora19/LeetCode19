class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min=0;
        int max=0;
        for(int w:weights){
            min=Math.max(min,w);
            max+=w;
        }

        while(min<max){
            int mid=min+(max-min)/2;
            int d=1;
            int sum=0;
            for(int w:weights){
                if(sum+w>mid){
                    d++;
                    sum=0;
                }
                sum+=w;
            }
            if(d>days)
            min=mid+1;
            else
            max=mid;
        }
        return min;
    }
}