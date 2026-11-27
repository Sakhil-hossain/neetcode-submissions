class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;

        int totalgas =0;
        int totalcost =0;
        int currentTank =0;
        int start =0;


        for(int i =0 ;i<n;i++){
            
            totalgas += gas[i];
            totalcost += cost[i];
            
            currentTank += gas[i] - cost[i];
            
            if(currentTank < 0){
                start =i+1;
                currentTank =0;

            }   
            
         }

         if(totalgas <totalcost){
            return -1;
         }

         return start;
        
    }
}
