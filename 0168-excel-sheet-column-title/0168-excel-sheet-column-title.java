class Solution {
    public String convertToTitle(int columnNumber) {
        // String ans = "";
        // while(columnNumber>0){
        //     columnNumber--;
        //     char ch = (char)('A'+columnNumber%26);
        //     ans=ch+ans;
        //     columnNumber = columnNumber/26;
        // }return ans;
        StringBuilder sb = new StringBuilder();
        while(columnNumber > 0){
            columnNumber--;
            int rem = columnNumber%26;
            sb.append((char)('A' + rem));
            columnNumber/=26;
        }
        return sb.reverse().toString();
    }
}