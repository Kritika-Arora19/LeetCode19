class Solution {
    int canmake(int[] bloomDay,int mid,int k){
        int bc=0,cons=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                cons++;
            }
            else{
                cons=0;
            }
            if(cons==k){
                bc++;
                cons=0;
            }
        }
        return bc;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        int s=0,min=-1,e=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]>e)
            e=bloomDay[i];
        }
        while(s<=e){
            int mid=s+(e-s)/2;
            if(canmake(bloomDay,mid,k)>=m){
                min=mid;
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return min;
    }
}