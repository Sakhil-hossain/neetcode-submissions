class Solution {
    public int minEatingSpeed(int[] piles, int h) { 

        int i=1;
        int j =0;

        for(int pile : piles){
            j = Math.max(j , pile);
        }

        while(i<=j){

           int mid = i+(j-i)/2;
           int hours =0;

           for(int pile :piles){
            hours += Math.ceil((double)pile /mid);
           }


           if(hours<=h){
            j = mid-1;

           }
           else{
            i = mid +1;

           }



        }

        return i;


    }
}
