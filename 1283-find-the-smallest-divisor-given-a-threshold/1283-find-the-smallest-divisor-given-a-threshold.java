class Solution {
    int sum(int[] nums,int div){
        int s=0;
        for(int i=0;i<nums.length;i++){
            s=s+(int)Math.ceil((double)nums[i]/(double)div);
        }
        return s;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int l=1,h=nums[0];
        for(int el : nums) h = Math.max(h, el);
        while(l<=h){
            int mid=(l+h)/2;
            if(sum(nums,mid)<=threshold){
                h=mid-1;
            }
            else
            l=mid+1;
        }
        return l;
    }
}