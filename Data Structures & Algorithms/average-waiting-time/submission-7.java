class Solution {
    public double averageWaitingTime(int[][] customers) {
        long totalWaitingTime = 0;
        long finishTime = 0;

        for(int i=0;i<customers.length;i++){
            int arrivalTime = customers[i][0];
            int prepTime = customers[i][1];

            finishTime = Math.max(finishTime, arrivalTime) + prepTime;

            long waitingTime = finishTime - arrivalTime;

            totalWaitingTime += waitingTime;
        }        
        return (double) totalWaitingTime/customers.length;
    }
}