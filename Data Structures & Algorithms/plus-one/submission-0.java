class Solution {
    public int[] plusOne(int[] digits) {
        int digiL = digits.length;
        for(int i=digiL-1;i>=0;i--){
            if(digits[i]<9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digiL+1];
        result[0] = 1;
        return result;
    }
}
