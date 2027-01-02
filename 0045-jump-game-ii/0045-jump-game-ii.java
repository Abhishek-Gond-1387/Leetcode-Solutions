class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        if(n<=1){
            return 0;
        }
        int jumps=0;
        int currentEnd=0;
        int distance = 0;
        for(int i = 0; i<n-1; i++){
            distance = Math.max(distance, i+nums[i]);
            if(i==currentEnd){
                jumps++;
                currentEnd = distance;
                if(currentEnd >= n-1){
                    break;
                }
            }
        }return jumps;
    }
}