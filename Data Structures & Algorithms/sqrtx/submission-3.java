class Solution {
   
     public static  int mySqrt(int x) {

        if(x<2) return x;

        int st = 0;
        int end = x;
        int ans = 0;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if ((long) mid * mid <= x) {
                ans = mid;
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[]args){

       int x= 16;
       int res= mySqrt(x);
       System.out.println(res);
         

    }
}