class Solution {
    public String reverseOnlyLetters(String s) {
        int left = 0;
        int right = s.length()-1;
        char arr[] = s.toCharArray();
        while(left<right){
            if(isEnglish(arr[left])){
                while(!isEnglish(arr[right])){
                    right--;
                }
                char temp = arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                right--;
            }left++;
        }return new String(arr);
    }
    public boolean isEnglish(char c ){
        return(c>=65 && c<=90 || c>=97 && c<=122);
    }
}