class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int alice = 0;
        int bob = 0;
        for(int i = 0; i<aliceSizes.length; i++){
            alice+=aliceSizes[i];
        }
        for(int i = 0; i<bobSizes.length; i++){
            bob+=bobSizes[i];
        }
        //int diffrence = alice+(bob-alice)/2;
        int difference = (alice - bob) / 2;
        for(int i = 0; i<aliceSizes.length; i++){
            for(int j = 0; j<bobSizes.length; j++){
                if(aliceSizes[i]-bobSizes[j]==difference){
                    return new int[] {aliceSizes[i], bobSizes[j]};
                }
            }
        }
        return new int[]{};
    }
}