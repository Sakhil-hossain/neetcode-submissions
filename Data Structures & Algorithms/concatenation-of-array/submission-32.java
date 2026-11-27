
class Solution {
    public static int[] getConcatenation(int[] arr) {
        int n = arr.length;

        int [] ans = new int [2*n];

        for(int i =0 ;i<n; i++){
            ans [i] = arr [i];
            ans[n+i] = arr [i];
        }
        return ans;
        
        }

    public static void main(String []args){
        int[]arr={1,4,1,2};
        System.out.println(Arrays.toString(getConcatenation(arr)));
    }
}