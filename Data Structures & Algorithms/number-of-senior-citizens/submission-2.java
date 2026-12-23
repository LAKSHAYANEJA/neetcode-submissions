class Solution {
    public int countSeniors(String[] details) {
        int count = 0;
        for(int i=0;i<details.length;i++){
        String ageS = details[i].substring(11,13);

        int ageN = Integer.valueOf(ageS);

        if(ageN > 60){count++;}
        }
        return count;
    }
}