class Solution {
    public boolean isPerfectSquare(int num) {
        long left = 1;
        long right = num;

        while(left<=right){
            long mid = left + (right - left)/2;
            long result = mid * mid;

            if(result>num){
                right = mid - 1;
            }else if(result<num){
                left = mid + 1;
            }else{
                return true; // result == num
            }
            //return false;
        }return false;
    }
}