class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0; i<nums.length-1; i++){
            for(int j = i+1; j<nums.length; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
        // Arrays.sort(nums);
        // int left = 0;
        // int right = nums.length-1;
        // while(left<right){
        //     int current = nums[left] + nums[right];
        //     if(current == target){
        //         return new int[] {left, right};
        //     }else if(current<target){
        //         left++;
        //     }else{
        //         right--;
        //     }
        // }
        // return new int[]{};
    }
}